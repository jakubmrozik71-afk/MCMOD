package com.sculkplague.infection;

import com.sculkplague.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.*;

public class InfectionManager {
    private static final int SPREAD_RADIUS = 2;
    private static final long INFECTION_DELAY = 10;
    private static final long INFECTION_COOLDOWN = 20;

    private static final Map<Block, Block> INFECTION_MAP = new HashMap<>();

    static {
        INFECTION_MAP.put(Blocks.STONE, ModBlocks.SCULK_STONE);
        INFECTION_MAP.put(Blocks.DIRT, ModBlocks.SCULK_NYLIUM);
        INFECTION_MAP.put(Blocks.SAND, ModBlocks.SCULK_SAND);
        INFECTION_MAP.put(Blocks.OAK_LOG, ModBlocks.INFESTED_WOOD);
        INFECTION_MAP.put(Blocks.BIRCH_LOG, ModBlocks.INFESTED_WOOD);
        INFECTION_MAP.put(Blocks.SPRUCE_LOG, ModBlocks.INFESTED_WOOD);
        INFECTION_MAP.put(Blocks.JUNGLE_LOG, ModBlocks.INFESTED_WOOD);
        INFECTION_MAP.put(Blocks.ACACIA_LOG, ModBlocks.INFESTED_WOOD);
        INFECTION_MAP.put(Blocks.DARK_OAK_LOG, ModBlocks.INFESTED_WOOD);
        INFECTION_MAP.put(Blocks.GRASS_BLOCK, ModBlocks.SCULK_GRASS);
        INFECTION_MAP.put(Blocks.OAK_LEAVES, ModBlocks.SCULK_LEAVES);
        INFECTION_MAP.put(Blocks.BIRCH_LEAVES, ModBlocks.SCULK_LEAVES);
        INFECTION_MAP.put(Blocks.SPRUCE_LEAVES, ModBlocks.SCULK_LEAVES);
        INFECTION_MAP.put(Blocks.WATER, ModBlocks.INFESTED_WATER);
    }

    public static void scheduleInfection(ServerWorld world, BlockPos pos) {
        InfectionPersistentState state = InfectionPersistentState.get(world);
        state.getScheduledInfections().put(pos, world.getTime() + INFECTION_DELAY);
        state.markDirty();
    }

    public static void tick(World world) {
        if (!(world instanceof ServerWorld serverWorld)) return;

        InfectionPersistentState state = InfectionPersistentState.get(serverWorld);
        Map<BlockPos, Long> infections = state.getScheduledInfections();
        
        if (infections.isEmpty()) return;

        long currentTime = serverWorld.getTime();
        List<BlockPos> toRemove = new ArrayList<>();

        for (Map.Entry<BlockPos, Long> entry : infections.entrySet()) {
            if (currentTime >= entry.getValue()) {
                performInfection(serverWorld, entry.getKey());
                toRemove.add(entry.getKey());
            }
        }

        if (!toRemove.isEmpty()) {
            toRemove.forEach(infections::remove);
            state.markDirty();
        }
    }

    private static void performInfection(ServerWorld world, BlockPos center) {
        if (CleansingManager.isProtected(world, center)) {
            return;
        }

        InfectionPersistentState state = InfectionPersistentState.get(world);
        Map<BlockPos, Long> lastInfectionTime = state.getLastInfectionTime();
        
        Long lastInfection = lastInfectionTime.get(center);
        if (lastInfection != null && world.getTime() - lastInfection < INFECTION_COOLDOWN) {
            return;
        }

        for (int x = -SPREAD_RADIUS; x <= SPREAD_RADIUS; x++) {
            for (int y = -SPREAD_RADIUS; y <= SPREAD_RADIUS; y++) {
                for (int z = -SPREAD_RADIUS; z <= SPREAD_RADIUS; z++) {
                    BlockPos pos = center.add(x, y, z);
                    infectBlock(world, pos);
                }
            }
        }

        lastInfectionTime.put(center, world.getTime());
        state.markDirty();
    }

    private static void infectBlock(ServerWorld world, BlockPos pos) {
        if (CleansingManager.isProtected(world, pos)) {
            return;
        }

        Block currentBlock = world.getBlockState(pos).getBlock();
        
        if (isImmune(currentBlock)) {
            return;
        }

        Block infectedBlock = INFECTION_MAP.get(currentBlock);
        if (infectedBlock != null) {
            world.setBlockState(pos, infectedBlock.getDefaultState());
            
            world.spawnParticles(ParticleTypes.SCULK_SOUL, 
                pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 
                5, 0.3, 0.3, 0.3, 0.01);
            
            world.playSound(null, pos, SoundEvents.BLOCK_SCULK_SPREAD, 
                SoundCategory.BLOCKS, 0.5f, 0.8f);
        }
    }

    private static boolean isImmune(Block block) {
        return block == Blocks.OBSIDIAN ||
               block == Blocks.BEDROCK ||
               block == Blocks.CHEST ||
               block == Blocks.BARREL ||
               block == Blocks.FURNACE ||
               block == ModBlocks.PURIFICATION_STONE ||
               block == ModBlocks.HOLY_BEACON ||
               block == ModBlocks.CLEANSING_ALTAR;
    }

    public static boolean isInfectedBlock(Block block) {
        return block == ModBlocks.SCULK_STONE ||
               block == ModBlocks.SCULK_NYLIUM ||
               block == ModBlocks.SCULK_SAND ||
               block == ModBlocks.INFESTED_WOOD ||
               block == ModBlocks.SCULK_GRASS ||
               block == ModBlocks.SCULK_LEAVES ||
               block == ModBlocks.INFESTED_WATER;
    }
}

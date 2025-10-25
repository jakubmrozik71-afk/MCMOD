package com.sculkplague.infection;

import com.sculkplague.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;

import java.util.*;

public class CleansingManager {
    private static final Map<ServerWorld, Set<ProtectedArea>> protectedAreas = new HashMap<>();

    public static void scheduleCleansing(ServerWorld world, BlockPos pos, int range) {
        world.scheduleBlockTick(pos, world.getBlockState(pos).getBlock(), 1);
    }

    public static void performCleansing(ServerWorld world, BlockPos center, int range) {
        for (int x = -range; x <= range; x++) {
            for (int y = -range; y <= range; y++) {
                for (int z = -range; z <= range; z++) {
                    BlockPos pos = center.add(x, y, z);
                    cleanseBlock(world, pos);
                }
            }
        }
    }

    private static void cleanseBlock(ServerWorld world, BlockPos pos) {
        Block currentBlock = world.getBlockState(pos).getBlock();
        Block cleanBlock = getCleanVariant(currentBlock);
        
        if (cleanBlock != null) {
            world.setBlockState(pos, cleanBlock.getDefaultState());
            
            world.spawnParticles(ParticleTypes.END_ROD, 
                pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 
                3, 0.2, 0.2, 0.2, 0.02);
            
            if (world.random.nextInt(10) == 0) {
                world.playSound(null, pos, SoundEvents.BLOCK_BELL_USE, 
                    SoundCategory.BLOCKS, 0.3f, 1.5f);
            }
        }
    }

    private static Block getCleanVariant(Block block) {
        if (block == ModBlocks.SCULK_STONE) return Blocks.STONE;
        if (block == ModBlocks.SCULK_NYLIUM) return Blocks.DIRT;
        if (block == ModBlocks.SCULK_SAND) return Blocks.SAND;
        if (block == ModBlocks.INFESTED_WOOD) return Blocks.OAK_LOG;
        if (block == ModBlocks.SCULK_GRASS) return Blocks.GRASS_BLOCK;
        if (block == ModBlocks.SCULK_LEAVES) return Blocks.OAK_LEAVES;
        if (block == ModBlocks.INFESTED_WATER) return Blocks.WATER;
        return null;
    }

    public static void addProtectedArea(ServerWorld world, BlockPos center, int range, int duration) {
        protectedAreas.computeIfAbsent(world, k -> new HashSet<>())
            .add(new ProtectedArea(center, range, world.getTime() + duration));
    }

    public static boolean isProtected(ServerWorld world, BlockPos pos) {
        Set<ProtectedArea> areas = protectedAreas.get(world);
        if (areas == null) return false;

        long currentTime = world.getTime();
        areas.removeIf(area -> currentTime > area.expirationTime);

        return areas.stream().anyMatch(area -> area.contains(pos));
    }

    private static class ProtectedArea {
        final BlockPos center;
        final int range;
        final long expirationTime;

        ProtectedArea(BlockPos center, int range, long expirationTime) {
            this.center = center;
            this.range = range;
            this.expirationTime = expirationTime;
        }

        boolean contains(BlockPos pos) {
            return Math.abs(pos.getX() - center.getX()) <= range &&
                   Math.abs(pos.getY() - center.getY()) <= range &&
                   Math.abs(pos.getZ() - center.getZ()) <= range;
        }
    }
}

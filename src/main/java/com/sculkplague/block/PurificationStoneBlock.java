package com.sculkplague.block;

import com.sculkplague.infection.CleansingManager;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class PurificationStoneBlock extends Block {
    private static final int CLEANSING_RANGE = 10;

    public PurificationStoneBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        if (random.nextInt(3) == 0) {
            double x = pos.getX() + random.nextDouble();
            double y = pos.getY() + random.nextDouble();
            double z = pos.getZ() + random.nextDouble();
            
            world.addParticle(ParticleTypes.END_ROD, x, y, z, 0.0D, 0.03D, 0.0D);
        }
    }

    @Override
    public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        super.onBlockAdded(state, world, pos, oldState, notify);
        
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            CleansingManager.scheduleCleansing(serverWorld, pos, CLEANSING_RANGE);
        }
    }

    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        CleansingManager.performCleansing(world, pos, CLEANSING_RANGE);
        world.scheduleBlockTick(pos, this, 20);
    }
}

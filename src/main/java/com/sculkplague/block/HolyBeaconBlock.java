package com.sculkplague.block;

import com.sculkplague.infection.CleansingManager;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class HolyBeaconBlock extends Block {
    private static final int CLEANSING_RANGE = 10;

    public HolyBeaconBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        double x = pos.getX() + 0.5;
        double y = pos.getY() + 1.0;
        double z = pos.getZ() + 0.5;
        
        for (int i = 0; i < 3; i++) {
            double offsetX = (random.nextDouble() - 0.5) * 0.5;
            double offsetZ = (random.nextDouble() - 0.5) * 0.5;
            world.addParticle(ParticleTypes.END_ROD, x + offsetX, y, z + offsetZ, 0.0D, 0.1D, 0.0D);
        }
    }

    @Override
    public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        super.onBlockAdded(state, world, pos, oldState, notify);
        
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            CleansingManager.scheduleCleansing(serverWorld, pos, CLEANSING_RANGE);
        }
    }
}

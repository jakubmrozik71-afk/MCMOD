package com.sculkplague.block;

import com.sculkplague.infection.InfectionManager;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class SculkInfectedBlock extends Block {
    public SculkInfectedBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        if (random.nextInt(10) == 0) {
            double x = pos.getX() + random.nextDouble();
            double y = pos.getY() + random.nextDouble();
            double z = pos.getZ() + random.nextDouble();
            
            world.addParticle(ParticleTypes.SCULK_SOUL, x, y, z, 0.0D, 0.05D, 0.0D);
        }
    }

    @Override
    public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        super.onBlockAdded(state, world, pos, oldState, notify);
        
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            InfectionManager.scheduleInfection(serverWorld, pos);
        }
    }
}

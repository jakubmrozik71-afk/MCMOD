package com.sculkplague.item;

import com.sculkplague.infection.CleansingManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CleansingPotionItem extends Item {
    private static final int SPLASH_RANGE = 5;
    private static final int DURATION_TICKS = 1200;

    public CleansingPotionItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            BlockPos pos = user.getBlockPos();
            
            CleansingManager.performCleansing(serverWorld, pos, SPLASH_RANGE);
            CleansingManager.addProtectedArea(serverWorld, pos, SPLASH_RANGE, DURATION_TICKS);
            
            for (int i = 0; i < 20; i++) {
                double x = pos.getX() + world.random.nextGaussian() * SPLASH_RANGE;
                double y = pos.getY() + world.random.nextDouble() * 2;
                double z = pos.getZ() + world.random.nextGaussian() * SPLASH_RANGE;
                serverWorld.spawnParticles(ParticleTypes.END_ROD, x, y, z, 1, 0, 0, 0, 0.05);
            }
            
            world.playSound(null, pos, SoundEvents.BLOCK_BELL_USE, SoundCategory.PLAYERS, 1.0f, 1.0f);
            
            if (!user.getAbilities().creativeMode) {
                itemStack.decrement(1);
            }
        }
        
        return TypedActionResult.success(itemStack, world.isClient());
    }
}

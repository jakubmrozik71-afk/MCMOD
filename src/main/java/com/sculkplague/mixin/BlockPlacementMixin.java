package com.sculkplague.mixin;

import com.sculkplague.block.ModBlocks;
import com.sculkplague.infection.InfectionManager;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class BlockPlacementMixin {
    @Inject(method = "getPlacementState", at = @At("RETURN"))
    private void onPlayerBlockPlace(ItemPlacementContext context, CallbackInfoReturnable<BlockState> cir) {
        if (context.getPlayer() != null && context.getWorld() instanceof ServerWorld serverWorld) {
            BlockPos pos = context.getBlockPos();
            BlockState state = cir.getReturnValue();
            
            if (state != null) {
                Block block = state.getBlock();
                
                if (!InfectionManager.isInfectedBlock(block) && 
                    block != ModBlocks.PURIFICATION_STONE &&
                    block != ModBlocks.HOLY_BEACON &&
                    block != ModBlocks.CLEANSING_ALTAR) {
                    InfectionManager.scheduleInfection(serverWorld, pos);
                }
            }
        }
    }
}

package com.sculkplague.mixin;

import com.sculkplague.infection.InfectionManager;
import net.minecraft.block.BlockState;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public class BlockPlacementMixin {
    @Inject(method = "setBlockState(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;II)Z", 
            at = @At("RETURN"))
    private void onBlockPlaced(BlockPos pos, BlockState state, int flags, int maxUpdateDepth, 
                              CallbackInfoReturnable<Boolean> cir) {
        World world = (World) (Object) this;
        
        if (!world.isClient && cir.getReturnValue() && world instanceof ServerWorld serverWorld) {
            InfectionManager.scheduleInfection(serverWorld, pos);
        }
    }
}

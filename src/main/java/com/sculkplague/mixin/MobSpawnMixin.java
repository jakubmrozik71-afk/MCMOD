package com.sculkplague.mixin;

import com.sculkplague.entity.ModEntities;
import com.sculkplague.infection.InfectionManager;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityType.class)
public class MobSpawnMixin {
    @Inject(method = "spawn", at = @At("RETURN"))
    private void onMobSpawn(ServerWorld world, BlockPos pos, SpawnReason spawnReason, 
                           CallbackInfoReturnable cir) {
        if (cir.getReturnValue() != null && InfectionManager.isInfectedBlock(world.getBlockState(pos.down()).getBlock())) {
            Object entity = cir.getReturnValue();
            
            if (entity instanceof CowEntity) {
                ModEntities.INFESTED_COW.spawn(world, pos, spawnReason);
                ((CowEntity) entity).remove(net.minecraft.entity.Entity.RemovalReason.DISCARDED);
            } else if (entity instanceof SheepEntity) {
                ModEntities.RAGING_SHEEP.spawn(world, pos, spawnReason);
                ((SheepEntity) entity).remove(net.minecraft.entity.Entity.RemovalReason.DISCARDED);
            } else if (entity instanceof ChickenEntity) {
                ModEntities.SCREECHING_CHICKEN.spawn(world, pos, spawnReason);
                ((ChickenEntity) entity).remove(net.minecraft.entity.Entity.RemovalReason.DISCARDED);
            } else if (entity instanceof PigEntity) {
                ModEntities.CHARGING_BOAR.spawn(world, pos, spawnReason);
                ((PigEntity) entity).remove(net.minecraft.entity.Entity.RemovalReason.DISCARDED);
            }
        }
    }
}

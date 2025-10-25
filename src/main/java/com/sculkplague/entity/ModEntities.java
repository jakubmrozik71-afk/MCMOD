package com.sculkplague.entity;

import com.sculkplague.SculkPlagueMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final EntityType<InfestedCowEntity> INFESTED_COW = Registry.register(
        Registries.ENTITY_TYPE,
        new Identifier(SculkPlagueMod.MOD_ID, "infested_cow"),
        FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, InfestedCowEntity::new)
            .dimensions(EntityDimensions.fixed(0.9f, 1.4f))
            .build()
    );

    public static final EntityType<RagingSheepEntity> RAGING_SHEEP = Registry.register(
        Registries.ENTITY_TYPE,
        new Identifier(SculkPlagueMod.MOD_ID, "raging_sheep"),
        FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, RagingSheepEntity::new)
            .dimensions(EntityDimensions.fixed(0.9f, 1.3f))
            .build()
    );

    public static final EntityType<ScreechingChickenEntity> SCREECHING_CHICKEN = Registry.register(
        Registries.ENTITY_TYPE,
        new Identifier(SculkPlagueMod.MOD_ID, "screeching_chicken"),
        FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, ScreechingChickenEntity::new)
            .dimensions(EntityDimensions.fixed(0.4f, 0.7f))
            .build()
    );

    public static final EntityType<ChargingBoarEntity> CHARGING_BOAR = Registry.register(
        Registries.ENTITY_TYPE,
        new Identifier(SculkPlagueMod.MOD_ID, "charging_boar"),
        FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, ChargingBoarEntity::new)
            .dimensions(EntityDimensions.fixed(0.9f, 0.9f))
            .build()
    );

    public static void register() {
        FabricDefaultAttributeRegistry.register(INFESTED_COW, InfestedCowEntity.createMobAttributes());
        FabricDefaultAttributeRegistry.register(RAGING_SHEEP, RagingSheepEntity.createMobAttributes());
        FabricDefaultAttributeRegistry.register(SCREECHING_CHICKEN, ScreechingChickenEntity.createMobAttributes());
        FabricDefaultAttributeRegistry.register(CHARGING_BOAR, ChargingBoarEntity.createMobAttributes());
        
        SculkPlagueMod.LOGGER.info("Registering entities for " + SculkPlagueMod.MOD_ID);
    }
}

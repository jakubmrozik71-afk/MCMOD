package com.sculkplague;

import com.sculkplague.block.ModBlocks;
import com.sculkplague.item.ModItems;
import com.sculkplague.entity.ModEntities;
import com.sculkplague.infection.InfectionManager;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SculkPlagueMod implements ModInitializer {
    public static final String MOD_ID = "sculkplague";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Sculk Plague Mod");
        
        ModBlocks.register();
        ModItems.register();
        ModEntities.register();
        
        ServerTickEvents.END_WORLD_TICK.register(world -> {
            InfectionManager.tick(world);
        });
        
        LOGGER.info("Sculk Plague Mod initialized successfully");
    }
}

package com.sculkplague.item;

import com.sculkplague.SculkPlagueMod;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item CLEANSING_POTION = new CleansingPotionItem(new FabricItemSettings().maxCount(16));

    public static void register() {
        Registry.register(Registries.ITEM, new Identifier(SculkPlagueMod.MOD_ID, "cleansing_potion"), CLEANSING_POTION);
        
        SculkPlagueMod.LOGGER.info("Registering items for " + SculkPlagueMod.MOD_ID);
    }
}

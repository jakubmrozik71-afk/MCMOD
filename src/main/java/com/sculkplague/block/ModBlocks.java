package com.sculkplague.block;

import com.sculkplague.SculkPlagueMod;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block SCULK_STONE = new SculkInfectedBlock(FabricBlockSettings.copyOf(Blocks.STONE));
    public static final Block SCULK_NYLIUM = new SculkInfectedBlock(FabricBlockSettings.copyOf(Blocks.DIRT));
    public static final Block SCULK_SAND = new SculkInfectedBlock(FabricBlockSettings.copyOf(Blocks.SAND));
    public static final Block INFESTED_WOOD = new SculkInfectedBlock(FabricBlockSettings.copyOf(Blocks.OAK_LOG));
    public static final Block SCULK_GRASS = new SculkInfectedBlock(FabricBlockSettings.copyOf(Blocks.GRASS_BLOCK));
    public static final Block SCULK_LEAVES = new SculkInfectedBlock(FabricBlockSettings.copyOf(Blocks.OAK_LEAVES));
    public static final Block INFESTED_WATER = new InfestedWaterBlock(FabricBlockSettings.copyOf(Blocks.WATER).luminance(state -> 5));
    
    public static final Block PURIFICATION_STONE = new PurificationStoneBlock(FabricBlockSettings.copyOf(Blocks.STONE).luminance(state -> 7));
    public static final Block HOLY_BEACON = new HolyBeaconBlock(FabricBlockSettings.copyOf(Blocks.BEACON).luminance(state -> 15));
    public static final Block CLEANSING_ALTAR = new CleansingAltarBlock(FabricBlockSettings.copyOf(Blocks.ENCHANTING_TABLE).luminance(state -> 10));

    public static void register() {
        registerBlock("sculk_stone", SCULK_STONE);
        registerBlock("sculk_nylium", SCULK_NYLIUM);
        registerBlock("sculk_sand", SCULK_SAND);
        registerBlock("infested_wood", INFESTED_WOOD);
        registerBlock("sculk_grass", SCULK_GRASS);
        registerBlock("sculk_leaves", SCULK_LEAVES);
        registerBlock("infested_water", INFESTED_WATER);
        
        registerBlock("purification_stone", PURIFICATION_STONE);
        registerBlock("holy_beacon", HOLY_BEACON);
        registerBlock("cleansing_altar", CLEANSING_ALTAR);
        
        SculkPlagueMod.LOGGER.info("Registering blocks for " + SculkPlagueMod.MOD_ID);
    }

    private static void registerBlock(String name, Block block) {
        Registry.register(Registries.BLOCK, new Identifier(SculkPlagueMod.MOD_ID, name), block);
        Registry.register(Registries.ITEM, new Identifier(SculkPlagueMod.MOD_ID, name),
            new BlockItem(block, new FabricItemSettings()));
    }
}

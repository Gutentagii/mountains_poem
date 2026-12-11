package com.xiris.mountainspoem.registry.tag;

import com.xiris.mountainspoem.MountainsPoem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class MPBlockTags {
    public static final TagKey<Block> BOOKSHELF = create("bookshelf");
    public static final TagKey<Block> FRAGILE_BLOCK = create("fragile_block");
    public static final TagKey<Block> GUI_BLOCK = create("gui_block");
    public static final TagKey<Block> RONG_GRASS_REPLACEABLE = create("rong_grass_replaceable");
    public static final TagKey<Block> SACRIFICIAL_TABLE_BLOCK = create("sacrificial_table_block");
    public static final TagKey<Block> SOULS_BLOCK = create("souls_block");
    public static final TagKey<Block> SPECIAL_BLOCKS = create("special_blocks");
    public static final TagKey<Block> WATER_BLOCK = create("water_block");
    public static final TagKey<Block> WATER_CONTAINER = create("water_container");
    public static final TagKey<Block> ZUN_BOTTLE = create("zun_bottle");

    private static TagKey<Block> create(String id) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, id));
    }
}

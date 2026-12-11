package com.xiris.mountainspoem.registry.tag;

import com.xiris.mountainspoem.MountainsPoem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class MPItemTags {
    public static final TagKey<Item> BLOCK_PATTERN = create("block_pattern");
    public static final TagKey<Item> COMBAT_XUAN_SHELLS = create("combat_xuan_shells");
    public static final TagKey<Item> COMMON_FOOD = create("common_food");
    public static final TagKey<Item> COMMON_FOOD_2 = create("common_food_2");
    public static final TagKey<Item> COMMON_FOOD_3 = create("common_food_3");
    public static final TagKey<Item> COMMON_XUAN_SHELLS = create("common_xuan_shells");
    public static final TagKey<Item> COOKED_RICE = create("cooked_rice");
    public static final TagKey<Item> CRIMSON_FOOD = create("crimson_food");
    public static final TagKey<Item> DISGUSTING_FOODS = create("disgusting_foods");
    public static final TagKey<Item> HUN_FOOD = create("hun_food");
    public static final TagKey<Item> LEI_FOODS = create("lei_foods");
    public static final TagKey<Item> LUCKY_TOOLS = create("lucky_tools");
    public static final TagKey<Item> MANTOU = create("mantou");
    public static final TagKey<Item> MOBS_PATTERN = create("mobs_pattern");
    public static final TagKey<Item> POWERFUL_ITEM = create("powerful_item");
    public static final TagKey<Item> RICE = create("rice");
    public static final TagKey<Item> SACRIFICIAL_TOOLS = create("sacrifcial_tools");
    public static final TagKey<Item> SANGUINE_PLANTS_ITEM = create("sanguine_plants_item");
    public static final TagKey<Item> SPECIAL_XUAN_SHELLS = create("special_xuan_shells");
    public static final TagKey<Item> STORAGE_BLOCKS_RCOPPER = create("storage_blocks/rcopper");
    public static final TagKey<Item> THE_RICE = create("the_rice");
    public static final TagKey<Item> UNDER_IRON_ARMORS = create("under_iron_armors");
    public static final TagKey<Item> WATER_HORSE_ARMOR = create("water_horse_armor");
    public static final TagKey<Item> ZHENG_FOODS = create("zheng_foods");
    public static final TagKey<Item> ZHI_FOODS = create("zhi_foods");

    private static TagKey<Item> create(String id) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, id));
    }
}

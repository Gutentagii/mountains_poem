package com.xiris.mountainspoem.registry.tag;

import com.xiris.mountainspoem.MountainsPoem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public final class MPEntityTypeTags {
    public static final TagKey<EntityType<?>> AQUATIC = create("aquatic");
    public static final TagKey<EntityType<?>> BIG_CAT = create("big_cat");
    public static final TagKey<EntityType<?>> CHICKEN = create("chicken");
    public static final TagKey<EntityType<?>> ENDER_DRAGON = create("ender_dragon");
    public static final TagKey<EntityType<?>> GHOST = create("ghost");
    public static final TagKey<EntityType<?>> GHOSTS = create("ghosts");
    public static final TagKey<EntityType<?>> HUMAN = create("human");
    public static final TagKey<EntityType<?>> MILKABLE = create("milkable");
    public static final TagKey<EntityType<?>> NIGHTMARE = create("nightmare");
    public static final TagKey<EntityType<?>> PIGLIN = create("piglin");
    public static final TagKey<EntityType<?>> POWERFUL_MOBS = create("powerful_mobs");
    public static final TagKey<EntityType<?>> SANGUINE_SAND_WALKABLE = create("sanguine_sand_walkable");
    public static final TagKey<EntityType<?>> SMALL_MOBS = create("small_mobs");
    public static final TagKey<EntityType<?>> STONE_DAMAGE_IMMUNE = create("stone_damage_immune");
    public static final TagKey<EntityType<?>> UNDEAD = create("undead");
    public static final TagKey<EntityType<?>> UNDER_THORNS_CROSSABLE = create("under_thorns_crossable");
    public static final TagKey<EntityType<?>> WATER_HORSE = create("water_horse");

    private static TagKey<EntityType<?>> create(String id) {
        return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, id));
    }
}

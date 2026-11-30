package com.xiris.mountainspoem.registry.tag;

import com.xiris.mountainspoem.MountainsPoem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public final class MPBiomeTags {
    public static final TagKey<Biome> IS_TAIGA = create("is_taiga");

    private static TagKey<Biome> create(String id) {
        return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, id));
    }
}

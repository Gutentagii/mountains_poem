package com.xiris.mountainspoem.registry;

import com.mojang.datafixers.util.Pair;
import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.mixin.LevelStemAccessor;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

/**
 * Adds the mod's biomes to the vanilla overworld and nether multi-noise biome sources.
 *
 * <p>The vanilla dimensions use the preset parameter lists ({@code minecraft:overworld} /
 * {@code minecraft:nether}). Those are datapack registries, so the base table is read through
 * {@link MultiNoiseBiomeSourceParameterList#parameters()} instead of reaching into the
 * {@code MultiNoiseBiomeSource} internals, and the rebuilt generator is written back through
 * {@link LevelStemAccessor} because a {@code LevelStem} record cannot be reassigned.</p>
 */
@Mod.EventBusSubscriber(modid = MountainsPoem.MOD_ID)
public final class MPBiomes {

    private MPBiomes() {
    }

    @SubscribeEvent
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        MinecraftServer server = event.getServer();
        Registry<Biome> biomes = server.registryAccess().registryOrThrow(Registries.BIOME);

        for (LevelStem stem : server.registryAccess().registryOrThrow(Registries.LEVEL_STEM)) {
            if (!(stem.generator() instanceof NoiseBasedChunkGenerator generator)) {
                continue;
            }
            if (stem.type().is(BuiltinDimensionTypes.NETHER)) {
                injectNether(server, stem, generator, biomes);
            } else if (stem.type().is(BuiltinDimensionTypes.OVERWORLD)) {
                injectOverworld(server, stem, generator, biomes);
            }
        }
    }

    private static void injectNether(MinecraftServer server, LevelStem stem, NoiseBasedChunkGenerator generator, Registry<Biome> biomes) {
        List<Pair<Climate.ParameterPoint, Holder<Biome>>> list = new ArrayList<>(
                presetParameters(server, MultiNoiseBiomeSourceParameterList.Preset.NETHER).values());

        addBiome(list, biomes, "ancient_battlefields", 0.4999f, 1f, 0.1f, 0.3f, 0.3f, 0.6f, -0.5f, 0.5f, 0, -0.1f, 0.6f);
        addBiome(list, biomes, "ancient_battlefields", 0.4999f, 1f, 0.1f, 0.3f, 0.3f, 0.6f, -0.5f, 0.5f, 1, -0.1f, 0.6f);
        addBiome(list, biomes, "under_rock_hill", -0.5f, 0.5f, 0.8f, 1f, 0.7f, 1.1f, 0.1f, 0.5002f, 0, -1f, 1f);
        addBiome(list, biomes, "under_rock_hill", -0.5f, 0.5f, 0.8f, 1f, 0.7f, 1.1f, 0.1f, 0.5002f, 1, -1f, 1f);

        List<SurfaceRules.RuleSource> rules = new ArrayList<>();
        rules.add(anySurface(key("ancient_battlefields"), MPBlocks.UNDER_GRASS_BLOCK.get().defaultBlockState(), MPBlocks.UNDER_DIRT.get().defaultBlockState()));
        rules.add(anySurface(key("under_rock_hill"), MPBlocks.UNDER_ROCK.get().defaultBlockState(), MPBlocks.UNDER_ROCK.get().defaultBlockState()));

        rebuild(stem, generator, list, rules);
    }

    private static void injectOverworld(MinecraftServer server, LevelStem stem, NoiseBasedChunkGenerator generator, Registry<Biome> biomes) {
        List<Pair<Climate.ParameterPoint, Holder<Biome>>> list = new ArrayList<>(
                presetParameters(server, MultiNoiseBiomeSourceParameterList.Preset.OVERWORLD).values());

        addBiome(list, biomes, "yanforest", -0.5005f, 0.5f, -0.5f, 0.2f, 0.03f, 0.3001f, -0.1f, 0.78f, 0, 0.8f, 1f);
        addBiome(list, biomes, "yanforest", -0.5005f, 0.5f, -0.5f, 0.2f, 0.03f, 0.3001f, -0.1f, 0.78f, 1, 0.8f, 1f);
        addBiome(list, biomes, "newjiangforest", 0.2f, 0.55f, -1.5f, 0, 0.1f, 0.3f, 0.05f, 0.45f, 0, -1.0001f, 0.7f);
        addBiome(list, biomes, "newjiangforest", 0.2f, 0.55f, -1.5f, 0, 0.1f, 0.3f, 0.05f, 0.45f, 1, -1.0001f, 0.7f);
        addBiome(list, biomes, "jianmei_bamboo_jungle", 0.3f, 0.5f, 0.2f, 0.5f, 0.3f, 0.8f, -0.5f, 0.5f, 0, -1, 1f);
        addBiome(list, biomes, "jianmei_bamboo_jungle", 0.3f, 0.5f, 0.2f, 0.5f, 0.3f, 0.8f, -0.5f, 0.5f, 1, -1, 1f);
        addBiome(list, biomes, "shatang_forest", 0.25f, 0.55f, -0.1f, 1f, 0.3f, 0.6f, 0.05f, 0.45f, 0, 0, 1f);
        addBiome(list, biomes, "shatang_forest", 0.25f, 0.55f, -0.1f, 1f, 0.3f, 0.6f, 0.05f, 0.45f, 1, 0, 1f);
        addBiome(list, biomes, "pan_forest", 0.2f, 0.5501f, 0.1f, 0.8f, -0.1f, 0.1f, 0.2f, 1f, 0, 0, 1f);
        addBiome(list, biomes, "pan_forest", 0.2f, 0.5501f, 0.1f, 0.8f, -0.1f, 0.1f, 0.2f, 1f, 1, 0, 1f);
        addBiome(list, biomes, "peach_blossom_forest", 0.6f, 0.9f, -0.11f, 0.03f, -0.1f, 0.55f, 0.05f, 1f, 0, 0.4f, 1f);
        addBiome(list, biomes, "peach_blossom_forest", 0.6f, 0.9f, -0.11f, 0.03f, -0.1f, 0.55f, 0.05f, 1f, 1, 0.4f, 1f);
        addBiome(list, biomes, "huang_guan_forest", -0.1f, 1.2f, -0.5f, 0.5f, 0.3f, 0.6f, 0.3f, 0.5f, 0, 0.2f, 1f);
        addBiome(list, biomes, "huang_guan_forest", -0.1f, 1.2f, -0.5f, 0.5f, 0.3f, 0.6f, 0.3f, 0.5f, 1, 0.2f, 1f);
        addBiome(list, biomes, "dark_taiga", 0.1f, 0.5f, 0.1f, 0.5f, 0.1f, 0.5f, 0.1f, 0.5f, 0, -1, 1f);
        addBiome(list, biomes, "dark_taiga", 0.1f, 0.5f, 0.1f, 0.5f, 0.1f, 0.5f, 0.1f, 0.5f, 1, -1, 1f);
        addBiome(list, biomes, "green_rock_mountains", 0, 0.5f, 0.1f, 0.5f, 0.608f, 1f, 0.55f, 1f, 0, 0, 1f);
        addBiome(list, biomes, "green_rock_mountains", 0, 0.5f, 0.1f, 0.5f, 0.608f, 1f, 0.55f, 1f, 1, 0, 1f);
        addBiome(list, biomes, "old_growth_yan_forest", -0.5005f, 0.5f, 0.1f, 0.5f, 0, 1.0001f, 0.1f, 0.55f, 0, 0.8f, 1.33f);
        addBiome(list, biomes, "old_growth_yan_forest", -0.5005f, 0.5f, 0.1f, 0.5f, 0, 1.0001f, 0.1f, 0.55f, 1, 0.8f, 1.33f);

        BlockState grass = Blocks.GRASS_BLOCK.defaultBlockState();
        BlockState dirt = Blocks.DIRT.defaultBlockState();
        BlockState lushGrass = MPBlocks.LUSH_GRASS_BLOCK.get().defaultBlockState();
        BlockState lushDirt = MPBlocks.LUSH_DIRT.get().defaultBlockState();

        List<SurfaceRules.RuleSource> rules = new ArrayList<>();
        rules.add(preliminary(key("yanforest"), grass, dirt));
        rules.add(preliminary(key("newjiangforest"), grass, dirt));
        rules.add(preliminary(key("jianmei_bamboo_jungle"), lushGrass, lushDirt));
        rules.add(preliminary(key("shatang_forest"), grass, dirt));
        rules.add(preliminary(key("pan_forest"), grass, dirt));
        rules.add(preliminary(key("peach_blossom_forest"), grass, dirt));
        rules.add(preliminary(key("huang_guan_forest"), grass, dirt));
        rules.add(preliminary(key("dark_taiga"), grass, dirt));
        rules.add(preliminary(key("green_rock_mountains"), Blocks.STONE.defaultBlockState(), Blocks.STONE.defaultBlockState()));
        rules.add(preliminary(key("old_growth_yan_forest"), lushGrass, lushDirt));

        rebuild(stem, generator, list, rules);
    }

    private static void rebuild(LevelStem stem, NoiseBasedChunkGenerator original,
                                List<Pair<Climate.ParameterPoint, Holder<Biome>>> biomes,
                                List<SurfaceRules.RuleSource> extraRules) {
        NoiseGeneratorSettings settings = original.generatorSettings().value();

        List<SurfaceRules.RuleSource> rules = new ArrayList<>(extraRules);
        rules.add(settings.surfaceRule());

        NoiseGeneratorSettings newSettings = new NoiseGeneratorSettings(
                settings.noiseSettings(), settings.defaultBlock(), settings.defaultFluid(),
                settings.noiseRouter(), SurfaceRules.sequence(rules.toArray(SurfaceRules.RuleSource[]::new)),
                settings.spawnTarget(), settings.seaLevel(), settings.disableMobGeneration(),
                settings.aquifersEnabled(), settings.oreVeinsEnabled(), settings.useLegacyRandomSource());

        MultiNoiseBiomeSource source = MultiNoiseBiomeSource.createFromList(new Climate.ParameterList<>(biomes));
        ((LevelStemAccessor) (Object) stem).setGenerator(new NoiseBasedChunkGenerator(source, Holder.direct(newSettings)));
        MountainsPoem.LOGGER.info("MPBiomes: rebuilt {} with {} biome entries", stem.type().unwrapKey().map(k -> k.location().toString()).orElse("?"), biomes.size());
    }

    private static Climate.ParameterList<Holder<Biome>> presetParameters(MinecraftServer server, MultiNoiseBiomeSourceParameterList.Preset preset) {
        Registry<MultiNoiseBiomeSourceParameterList> registry =
                server.registryAccess().registryOrThrow(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST);
        ResourceKey<MultiNoiseBiomeSourceParameterList> key =
                ResourceKey.create(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, preset.id());
        return registry.getHolderOrThrow(key).value().parameters();
    }

    private static void addBiome(List<Pair<Climate.ParameterPoint, Holder<Biome>>> list, Registry<Biome> registry, String name,
                                 float tMin, float tMax, float hMin, float hMax, float cMin, float cMax,
                                 float eMin, float eMax, float weird, float rMin, float rMax) {
        ResourceKey<Biome> key = key(name);
        if (!registry.containsKey(key)) {
            return;
        }
        list.add(Pair.of(
                new Climate.ParameterPoint(
                        Climate.Parameter.span(tMin, tMax),
                        Climate.Parameter.span(hMin, hMax),
                        Climate.Parameter.span(cMin, cMax),
                        Climate.Parameter.span(eMin, eMax),
                        Climate.Parameter.point(weird),
                        Climate.Parameter.span(rMin, rMax),
                        0
                ),
                registry.getHolderOrThrow(key)
        ));
    }

    private static SurfaceRules.RuleSource preliminary(ResourceKey<Biome> biome, BlockState grass, BlockState under) {
        return SurfaceRules.ifTrue(SurfaceRules.isBiome(biome),
                SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(),
                        SurfaceRules.sequence(
                                SurfaceRules.ifTrue(SurfaceRules.stoneDepthCheck(0, false, CaveSurface.FLOOR),
                                        SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.waterBlockCheck(-1, 0), SurfaceRules.state(grass)), SurfaceRules.state(under))),
                                SurfaceRules.ifTrue(SurfaceRules.stoneDepthCheck(0, true, CaveSurface.FLOOR), SurfaceRules.state(under)))));
    }

    private static SurfaceRules.RuleSource anySurface(ResourceKey<Biome> biome, BlockState grass, BlockState under) {
        return SurfaceRules.ifTrue(SurfaceRules.isBiome(biome),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.stoneDepthCheck(0, false, CaveSurface.FLOOR),
                                SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.waterBlockCheck(-1, 0), SurfaceRules.state(grass)), SurfaceRules.state(under))),
                        SurfaceRules.ifTrue(SurfaceRules.stoneDepthCheck(0, true, CaveSurface.FLOOR), SurfaceRules.state(under))));
    }

    private static ResourceKey<Biome> key(String name) {
        return ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, name));
    }
}

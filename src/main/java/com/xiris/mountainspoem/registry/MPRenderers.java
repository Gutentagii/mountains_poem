package com.xiris.mountainspoem.registry;

import com.xiris.mountainspoem.particle.*;
import com.xiris.mountainspoem.render.entity.*;
import com.xiris.mountainspoem.render.entity.layer.*;
import com.xiris.mountainspoem.render.model.*;
import com.xiris.mountainspoem.render.model.armor.ModelAo_yin_fur_coat;
import com.xiris.mountainspoem.render.model.armor.ModelBlood_copper;
import com.xiris.mountainspoem.render.model.armor.ModelUnder_iron;
import com.xiris.mountainspoem.render.model.armor.ModelWhite_fox_coat;
import com.xiris.mountainspoem.screen.gui.*;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class MPRenderers {
    @SubscribeEvent
    public static void blockColorLoad(RegisterColorHandlersEvent.Block event) {
        event.register((bs1, world1, pos1, index1) -> world1 != null && pos1 != null ? BiomeColors.getAverageGrassColor(world1, pos1) : GrassColor.get(0.5D, 1.0D), MPBlocks.JIANMEIBAMBOO.get());
        event.register((bs, world, pos, index) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(), MPBlocks.HUANG_GUAN_LEAVES.get());
        event.register((bs1, world1, pos1, index1) -> world1 != null && pos1 != null ? BiomeColors.getAverageFoliageColor(world1, pos1) : FoliageColor.getDefaultColor(), MPBlocks.PAN_LEAVES.get());
        event.register((bs, world, pos, index) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.get(0.5D, 1.0D), MPBlocks.LUSH_GRASS_BLOCK.get());
        event.register((bs, world, pos, index) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.get(0.5D, 1.0D), MPBlocks.UNDER_DIRT.get());
        event.register((bs, world, pos, index) -> world != null && pos != null ? BiomeColors.getAverageGrassColor(world, pos) : GrassColor.get(0.5D, 1.0D), MPBlocks.WHITE_JIAN_GRASS.get());
    }

    @SubscribeEvent
    public static void itemColorLoad(RegisterColorHandlersEvent.Item event) {
        event.register((stack1, index1) -> GrassColor.get(0.5D, 1.0D), MPBlocks.JIANMEIBAMBOO.get());
        event.register((stack, index) -> FoliageColor.getDefaultColor(), MPBlocks.HUANG_GUAN_LEAVES.get());
        event.register((stack1, index1) -> FoliageColor.getDefaultColor(), MPBlocks.PAN_LEAVES.get());
        event.register((stack, index) -> GrassColor.get(0.5D, 1.0D), MPBlocks.LUSH_GRASS_BLOCK.get());
        event.register((stack, index) -> GrassColor.get(0.5D, 1.0D), MPBlocks.UNDER_DIRT.get());
        event.register((stack, index) -> GrassColor.get(0.5D, 1.0D), MPBlocks.WHITE_JIAN_GRASS.get());
    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MPEntities.RED_RU.get(), ctx -> new SimpleGeoRenderer<>(ctx, new RedRuWarmoceanModel(), 0.5f, 0f, 0f));
        event.registerEntityRenderer(MPEntities.LEI.get(), ctx -> new SimpleGeoRenderer<>(ctx, new LeiModel(), 0.8f, 0.5f, 0f));
        event.registerEntityRenderer(MPEntities.XUAN_TORTOISE.get(), ctx -> new SimpleGeoRenderer<>(ctx, new XuanTortoiseModel(), 0.3f, 0.5f, 90f));
        event.registerEntityRenderer(MPEntities.CHANGFU_CHICKEN.get(), ctx -> new SimpleGeoRenderer<>(ctx, new ChangfuChickenPlainsModel(), 0.5f, 0.5f, 0f));
        event.registerEntityRenderer(MPEntities.LUFISH.get(), ctx -> new SimpleGeoRenderer<>(ctx, new LufishModel(), 0.4f, 0f, 0f));
        event.registerEntityRenderer(MPEntities.WOOD_WORMS.get(), ctx -> new SimpleGeoRenderer<>(ctx, new WoodWormsModel(), 0.1f, 0f, 90f));
        event.registerEntityRenderer(MPEntities.BOYI_GOAT.get(), ctx -> new SimpleGeoRenderer<>(ctx, new BoshiGoatModel(), 0.5f, 0.5f, 0f));
        event.registerEntityRenderer(MPEntities.WHITE_APE.get(), ctx -> new SimpleGeoRenderer<>(ctx, new WhiteMonkeyModel(), 0.5f, 0.8f, 0f));
        event.registerEntityRenderer(MPEntities.NINE_TAILED_FOX.get(), ctx -> new SimpleGeoRenderer<>(ctx, new NineTailedFoxModel(), 0.6f, 0.5f, 0f));
        event.registerEntityRenderer(MPEntities.GU_EAGLE.get(), ctx -> new SimpleGeoRenderer<>(ctx, new GuEagleModel(), 1.4f, 0.3f, 0f));
        event.registerEntityRenderer(MPEntities.FEI_BULL.get(), ctx -> new SimpleGeoRenderer<>(ctx, new FeiBullModel(), 1.8f, 0f, 0f));
        event.registerEntityRenderer(MPEntities.LUSHUHORSE.get(), ctx -> new SimpleGeoRenderer<>(ctx, new LushuhorseModel(), 0.5f, 0.7f, 90f));
        event.registerEntityRenderer(MPEntities.SOUTH_MOUNTAIN_GOD.get(), ctx -> new SimpleGeoRenderer<>(ctx, new SouthMountainGodModel(), 1.7f, 0f, 0f));
        event.registerEntityRenderer(MPEntities.SOUTH_SECOND_MOUNTAINS_GOD.get(), ctx -> new SimpleGeoRenderer<>(ctx, new SouthSecondMountainsGodModel(), 1.7f, 0f, 0f));
        event.registerEntityRenderer(MPEntities.ZUO_COW.get(), ctx -> new SimpleGeoRenderer<>(ctx, new ZuoCowModel(), 0.8f, 0.5f, 0f));
        event.registerEntityRenderer(MPEntities.MIN_QU_BIRD.get(), ctx -> new SimpleGeoRenderer<>(ctx, new MinQuBirdModel(), 0.6f, 0.5f, 90f));
        event.registerEntityRenderer(MPEntities.XIAN_GOAT.get(), ctx -> new SimpleGeoRenderer<>(ctx, new XianGoatModel(), 0.5f, 0.5f, 90f));
        event.registerEntityRenderer(MPEntities.ZHI.get(), ctx -> new SimpleGeoRenderer<>(ctx, new ZhiModel(), 1.1f, 0.5f, 0f));
        event.registerEntityRenderer(MPEntities.FENGHUANG_PHOENIX.get(), ctx -> new SimpleGeoRenderer<>(ctx, new FenghuangPhoenixModel(), 0.5f, 0.8f, 90f));
        event.registerEntityRenderer(MPEntities.WATER_HORSE.get(), ctx -> new SimpleGeoRenderer<>(ctx, new HuHorseModel(), 0.6f, 0.7f, 90f));
        event.registerEntityRenderer(MPEntities.QING_GENG_BIRD.get(), ctx -> new SimpleGeoRenderer<>(ctx, new QingGenBirdModel(), 0.5f, 0.8f, 90f));
        event.registerEntityRenderer(MPEntities.HUN_HORSE.get(), ctx -> new SimpleGeoRenderer<>(ctx, new HuiHorseModel(), 0.5f, 0.5f, 90f));
        event.registerEntityRenderer(MPEntities.HUA_SNAKE.get(), ctx -> new SimpleGeoRenderer<>(ctx, new HuaSnakeModel(), 1.2f, 0f, 90f));
        event.registerEntityRenderer(MPEntities.RIVER_MERMAN.get(), ctx -> new SimpleGeoRenderer<>(ctx, new RiverMermanModel(), 0.5f, 0f, 0f));
        event.registerEntityRenderer(MPEntities.SHAN_GAO_PIG.get(), ctx -> new SimpleGeoRenderer<>(ctx, new ShanGaoPigModel(), 0.6f, 0.5f, 90f));
        event.registerEntityRenderer(MPEntities.PLAGUE_BALL.get(), ctx -> new SimpleModelRenderer<>(ctx, new Modelplague_ball<>(ctx.bakeLayer(Modelplague_ball.LAYER_LOCATION)), "textures/entities/plague_ball.png"));
        event.registerEntityRenderer(MPEntities.ZHENG.get(), ctx -> new SimpleGeoRenderer<>(ctx, new ZhengModel(), 0.5f, 0.5f, 0f));
        event.registerEntityRenderer(MPEntities.AO_YIN.get(), ctx -> new SimpleGeoRenderer<>(ctx, new AoYinModel(), 2.1f, 0.3f, 0f));
        event.registerEntityRenderer(MPEntities.GHOST_CORDAGE.get(), ctx -> new SimpleModelRenderer<>(ctx, new Modelghost_cordage<>(ctx.bakeLayer(Modelghost_cordage.LAYER_LOCATION)), "textures/entities/ghost_cordage.png"));
        event.registerEntityRenderer(MPEntities.HANGED_GHOST.get(), ctx -> new SimpleGeoRenderer<>(ctx, new HangedGhostModel(), 0.5f, 0f, 90f));
        event.registerEntityRenderer(MPEntities.IMPERIAL_EXAMINATION_GHOST.get(), ctx -> new SimpleGeoRenderer<>(ctx, new ImperialExaminationGhostModel(), 0.5f, 0f, 90f));
        event.registerEntityRenderer(MPEntities.WANDERING_GHOST.get(), ctx -> new SimpleGeoRenderer<>(ctx, new WanderingGhostModel(), 0.5f, 0f, 90f));
        event.registerEntityRenderer(MPEntities.HUAN.get(), ctx -> new SimpleGeoRenderer<>(ctx, new HuanModel(), 0.5f, 0.5f, 90f));
        event.registerEntityRenderer(MPEntities.UNDER_GHOST.get(), ctx -> new SimpleGeoRenderer<>(ctx, new UnderGhostModel(), 0.5f, 0f, 90f));
        event.registerEntityRenderer(MPEntities.SOUL_SHARD.get(), ctx -> new SimpleGeoRenderer<>(ctx, new SoulShardModel(), 0.5f, 0f, 90f).addLayer(SoulShardLayer::new));
        event.registerEntityRenderer(MPEntities.LONG_CHI.get(), ctx -> new SimpleGeoRenderer<>(ctx, new LongChiModel(), 1f, 0.8f, 90f));
        event.registerEntityRenderer(MPEntities.ZHU_HUAI.get(), ctx -> new SimpleGeoRenderer<>(ctx, new ZhuHuaiModel(), 0.5f, 0.6f, 0f));
        event.registerEntityRenderer(MPEntities.STONE.get(), ctx -> new SimpleModelRenderer<>(ctx, new Modelstone<>(ctx.bakeLayer(Modelstone.LAYER_LOCATION)), "textures/entities/stone.png"));
        event.registerEntityRenderer(MPEntities.JUFU.get(), ctx -> new SimpleGeoRenderer<>(ctx, new JufuModel(), 0.8f, 0.6f, 0f));
        event.registerEntityRenderer(MPEntities.CRIMSON_XUAN_TORTOISE.get(), ctx -> new SimpleGeoRenderer<>(ctx, new CrimsonXuanTortoiseModel(), 1f, 0f, 90f));
        event.registerEntityRenderer(MPEntities.LOONG_HEAD_HORSE_BODY_GOD.get(), ctx -> new SimpleGeoRenderer<>(ctx, new LoongHeadHorseBodyGodModel(), 2.3f, 0f, 0f));
        event.registerEntityRenderer(MPEntities.SOUTHERN_MOUNTAINS_GOD_HEAD.get(), ctx -> new SimpleGeoRenderer<>(ctx, new SouthernMountainsGodHeadModel(), 0f, 0f, 90f).addLayer(SouthernMountainsGodHeadLayer::new));
        event.registerEntityRenderer(MPEntities.FURIOUS_SOUTHERN_MOUNTAINS_GOD_HEAD.get(), ctx -> new SimpleGeoRenderer<>(ctx, new FuriousSouthernMountainsGodHeadModel(), 0.5f, 0f, 90f).addLayer(FuriousSouthernMountainsGodHeadLayer::new));
        event.registerEntityRenderer(MPEntities.BRONZE_DEVOURER.get(), ctx -> new SimpleGeoRenderer<>(ctx, new BronzeDevourerModel(), 0.5f, 0f, 90f));
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(Modelplague_ball.LAYER_LOCATION, Modelplague_ball::createBodyLayer);
        event.registerLayerDefinition(Modelghost_cordage.LAYER_LOCATION, Modelghost_cordage::createBodyLayer);
        event.registerLayerDefinition(Modellei_arrow.LAYER_LOCATION, Modellei_arrow::createBodyLayer);
        event.registerLayerDefinition(Modelstone.LAYER_LOCATION, Modelstone::createBodyLayer);
        event.registerLayerDefinition(Modelsoul_shards.LAYER_LOCATION, Modelsoul_shards::createBodyLayer);
        event.registerLayerDefinition(ModelUnder_iron.LAYER_LOCATION, ModelUnder_iron::createBodyLayer);
        event.registerLayerDefinition(ModelBlood_copper.LAYER_LOCATION, ModelBlood_copper::createBodyLayer);
        event.registerLayerDefinition(ModelAo_yin_fur_coat.LAYER_LOCATION, ModelAo_yin_fur_coat::createBodyLayer);
        event.registerLayerDefinition(ModelWhite_fox_coat.LAYER_LOCATION, ModelWhite_fox_coat::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(MPParticleTypes.FENG_HUANG.get(), FengHuangParticle::provider);
        event.registerSpriteSet(MPParticleTypes.PEACH_BLOSSOMS.get(), PeachBlossomsParticle::provider);
        event.registerSpriteSet(MPParticleTypes.PEACH_BLOSSOMS_2.get(), PeachBlossoms2Particle::provider);
        event.registerSpriteSet(MPParticleTypes.PLAGUES.get(), PlaguesParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_A.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_C.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_D.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_E.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_H.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_J.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_M.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_N.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.GUI_A.get(), GuiParticle::provider);
        event.registerSpriteSet(MPParticleTypes.GUI_B.get(), GuiParticle::provider);
        event.registerSpriteSet(MPParticleTypes.GUI_C.get(), GuiParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_P.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_Q.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_R.get(), SacrificeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SOULS_PIECE.get(), SoulsPieceParticle::provider);
        event.registerSpriteSet(MPParticleTypes.XIANGYUN.get(), XiangyunParticle::provider);
        event.registerSpriteSet(MPParticleTypes.THE_UNDER_WORLD.get(), TheUnderWorldParticle::provider);
        event.registerSpriteSet(MPParticleTypes.MAGIC.get(), MagicParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SOUL_MAGIC.get(), SoulMagicParticle::provider);
        event.registerSpriteSet(MPParticleTypes.UNDER_BIOME.get(), UnderBiomeParticle::provider);
        event.registerSpriteSet(MPParticleTypes.ICE.get(), IceParticle::provider);
    }

    @SubscribeEvent
    public static void clientLoad(FMLClientSetupEvent event) {
        MenuScreens.register(MPMenus.GUI_BASKETS.get(), GuiBasketsScreen::new);
        MenuScreens.register(MPMenus.DIRT_BOX.get(), DirtBoxScreen::new);
        MenuScreens.register(MPMenus.COPPER_CUTTERS.get(), CopperCuttersScreen::new);
        MenuScreens.register(MPMenus.ZUN_BOTTLES.get(), ZunBottlesScreen::new);
        MenuScreens.register(MPMenus.WATER_HORSE.get(), WaterHorseScreen::new);
    }
}

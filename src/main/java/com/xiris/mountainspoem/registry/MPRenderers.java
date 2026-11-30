package com.xiris.mountainspoem.registry;

import com.xiris.mountainspoem.particle.*;
import com.xiris.mountainspoem.render.entity.*;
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
        event.registerEntityRenderer(MPEntities.RED_RU.get(), RedRuWarmoceanRenderer::new);
        event.registerEntityRenderer(MPEntities.LEI.get(), LeiRenderer::new);
        event.registerEntityRenderer(MPEntities.XUAN_TORTOISE.get(), XuanTortoiseRenderer::new);
        event.registerEntityRenderer(MPEntities.CHANGFU_CHICKEN.get(), ChangfuChickenPlainsRenderer::new);
        event.registerEntityRenderer(MPEntities.LUFISH.get(), LufishRenderer::new);
        event.registerEntityRenderer(MPEntities.WOOD_WORMS.get(), WoodWormsRenderer::new);
        event.registerEntityRenderer(MPEntities.BOYI_GOAT.get(), BoshiGoatRenderer::new);
        event.registerEntityRenderer(MPEntities.WHITE_APE.get(), WhiteMonkeyRenderer::new);
        event.registerEntityRenderer(MPEntities.NINE_TAILED_FOX.get(), NineTailedFoxRenderer::new);
        event.registerEntityRenderer(MPEntities.GU_EAGLE.get(), GuEagleRenderer::new);
        event.registerEntityRenderer(MPEntities.FEI_BULL.get(), FeiBullRenderer::new);
        event.registerEntityRenderer(MPEntities.LUSHUHORSE.get(), LushuhorseRenderer::new);
        event.registerEntityRenderer(MPEntities.SOUTH_MOUNTAIN_GOD.get(), SouthMountainGodRenderer::new);
        event.registerEntityRenderer(MPEntities.SOUTH_SECOND_MOUNTAINS_GOD.get(), SouthSecondMountainsGodRenderer::new);
        event.registerEntityRenderer(MPEntities.ZUO_COW.get(), ZuoCowRenderer::new);
        event.registerEntityRenderer(MPEntities.MIN_QU_BIRD.get(), MinQuBirdRenderer::new);
        event.registerEntityRenderer(MPEntities.XIAN_GOAT.get(), XianGoatRenderer::new);
        event.registerEntityRenderer(MPEntities.ZHI.get(), ZhiRenderer::new);
        event.registerEntityRenderer(MPEntities.FENGHUANG_PHOENIX.get(), FenghuangPhoenixRenderer::new);
        event.registerEntityRenderer(MPEntities.WATER_HORSE.get(), HuHorseRenderer::new);
        event.registerEntityRenderer(MPEntities.QING_GENG_BIRD.get(), QingGenBirdRenderer::new);
        event.registerEntityRenderer(MPEntities.HUN_HORSE.get(), HuiHorseRenderer::new);
        event.registerEntityRenderer(MPEntities.HUA_SNAKE.get(), HuaSnakeRenderer::new);
        event.registerEntityRenderer(MPEntities.RIVER_MERMAN.get(), RiverMermanRenderer::new);
        event.registerEntityRenderer(MPEntities.SHAN_GAO_PIG.get(), ShanGaoPigRenderer::new);
        event.registerEntityRenderer(MPEntities.PLAGUE_BALL.get(), PlagueBallRenderer::new);
        event.registerEntityRenderer(MPEntities.ZHENG.get(), ZhengRenderer::new);
        event.registerEntityRenderer(MPEntities.AO_YIN.get(), AoYinRenderer::new);
        event.registerEntityRenderer(MPEntities.GHOST_CORDAGE.get(), GhostCordageRenderer::new);
        event.registerEntityRenderer(MPEntities.HANGED_GHOST.get(), HangedGhostRenderer::new);
        event.registerEntityRenderer(MPEntities.IMPERIAL_EXAMINATION_GHOST.get(), ImperialExaminationGhostRenderer::new);
        event.registerEntityRenderer(MPEntities.WANDERING_GHOST.get(), WanderingGhostRenderer::new);
        event.registerEntityRenderer(MPEntities.HUAN.get(), HuanRenderer::new);
        event.registerEntityRenderer(MPEntities.UNDER_GHOST.get(), UnderGhostRenderer::new);
        event.registerEntityRenderer(MPEntities.SOUL_SHARD.get(), SoulShardRenderer::new);
        event.registerEntityRenderer(MPEntities.LONG_CHI.get(), LongChiRenderer::new);
        event.registerEntityRenderer(MPEntities.ZHU_HUAI.get(), ZhuHuaiRenderer::new);
        event.registerEntityRenderer(MPEntities.STONE.get(), StoneRenderer::new);
        event.registerEntityRenderer(MPEntities.JUFU.get(), JufuRenderer::new);
        event.registerEntityRenderer(MPEntities.CRIMSON_XUAN_TORTOISE.get(), CrimsonXuanTortoiseRenderer::new);
        event.registerEntityRenderer(MPEntities.LOONG_HEAD_HORSE_BODY_GOD.get(), LoongHeadHorseBodyGodRenderer::new);
        event.registerEntityRenderer(MPEntities.SOUTHERN_MOUNTAINS_GOD_HEAD.get(), SouthernMountainsGodHeadRenderer::new);
        event.registerEntityRenderer(MPEntities.FURIOUS_SOUTHERN_MOUNTAINS_GOD_HEAD.get(), FuriousSouthernMountainsGodHeadRenderer::new);
        event.registerEntityRenderer(MPEntities.BRONZE_DEVOURER.get(), BronzeDevourerRenderer::new);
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
        event.registerSpriteSet(MPParticleTypes.WATER_RIDE.get(), WaterRideParticle::provider);
        event.registerSpriteSet(MPParticleTypes.PLAGUES.get(), PlaguesParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_A.get(), SacrificeAParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_B.get(), SacrificeBParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_C.get(), SacrificeCParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_D.get(), SacrificeDParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_E.get(), SacrificeEParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_F.get(), SacrificeFParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_G.get(), SacrificeGParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_H.get(), SacrificeHParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_I.get(), SacrificeIParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_J.get(), SacrificeJParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_K.get(), SacrificeKParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_L.get(), SacrificeLParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_M.get(), SacrificeMParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_N.get(), SacrificeNParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_O.get(), SacrificeOParticle::provider);
        event.registerSpriteSet(MPParticleTypes.GUI_A.get(), GuiAParticle::provider);
        event.registerSpriteSet(MPParticleTypes.GUI_B.get(), GuiBParticle::provider);
        event.registerSpriteSet(MPParticleTypes.GUI_C.get(), GuiCParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_P.get(), SacrificePParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_Q.get(), SacrificeQParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SACRIFICE_R.get(), SacrificeRParticle::provider);
        event.registerSpriteSet(MPParticleTypes.SHI.get(), ShiParticle::provider);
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

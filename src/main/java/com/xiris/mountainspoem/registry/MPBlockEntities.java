package com.xiris.mountainspoem.registry;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.item.block.entity.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class MPBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MountainsPoem.MOD_ID);

    public static final Supplier<BlockEntityType<JianmeibambooBlockEntity>> JIANMEIBAMBOO = REGISTRY.register("jianmeibamboo", () -> BlockEntityType.Builder.of(JianmeibambooBlockEntity::new, MPBlocks.JIANMEIBAMBOO.get()).build(null));
    public static final Supplier<BlockEntityType<GuiBasketBlockEntity>> GUI_BASKET = REGISTRY.register("gui_basket", () -> BlockEntityType.Builder.of(GuiBasketBlockEntity::new, MPBlocks.GUI_BASKET.get()).build(null));
    public static final Supplier<BlockEntityType<SacrificialTableBlockEntity>> SACRIFICIAL_TABLE = REGISTRY.register("sacrificial_table", () -> BlockEntityType.Builder.of(SacrificialTableBlockEntity::new, MPBlocks.SACRIFICIAL_TABLE.get()).build(null));
    public static final Supplier<BlockEntityType<HollowMudBricksBlockEntity>> HOLLOW_MUD_BRICKS = REGISTRY.register("hollow_mud_bricks", () -> BlockEntityType.Builder.of(HollowMudBricksBlockEntity::new, MPBlocks.HOLLOW_MUD_BRICKS.get()).build(null));
    public static final Supplier<BlockEntityType<WhiteJianGrassMatCoveredSacrificialTableBlockEntity>> WHITE_JIAN_GRASS_MAT_COVERED_SACRIFICIAL_TABLE = REGISTRY.register("white_jian_grass_mat_covered_sacrificial_table", () -> BlockEntityType.Builder.of(WhiteJianGrassMatCoveredSacrificialTableBlockEntity::new, MPBlocks.WHITE_JIAN_GRASS_MAT_COVERED_SACRIFICIAL_TABLE.get()).build(null));
    public static final Supplier<BlockEntityType<JadeCarverBlockEntity>> JADE_CARVER = REGISTRY.register("jade_carver", () -> BlockEntityType.Builder.of(JadeCarverBlockEntity::new, MPBlocks.JADE_CARVER.get()).build(null));
    public static final Supplier<BlockEntityType<CopperZunBottleBlockEntity>> COPPER_ZUN_BOTTLE = REGISTRY.register("copper_zun_bottle", () -> BlockEntityType.Builder.of(CopperZunBottleBlockEntity::new, MPBlocks.COPPER_ZUN_BOTTLE.get()).build(null));
    public static final Supplier<BlockEntityType<CopperGuiBlockEntity>> COPPER_GUI = REGISTRY.register("copper_gui", () -> BlockEntityType.Builder.of(CopperGuiBlockEntity::new, MPBlocks.COPPER_GUI.get()).build(null));
    public static final Supplier<BlockEntityType<CopperDouWithSauceBlockEntity>> COPPER_DOU_WITH_SAUCE = REGISTRY.register("copper_dou_with_sauce", () -> BlockEntityType.Builder.of(CopperDouWithSauceBlockEntity::new, MPBlocks.COPPER_DOU_CHANGFU_CHICKEN_SAUCE.get()).build(null));
}

package com.xiris.mountainspoem.registry;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.item.block.entity.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public final class MPBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MountainsPoem.MOD_ID);

    public static final Supplier<BlockEntityType<JianmeibambooBlockEntity>> JIANMEIBAMBOO = register("jianmeibamboo", JianmeibambooBlockEntity::new, () -> new Block[]{MPBlocks.JIANMEIBAMBOO.get()});
    public static final Supplier<BlockEntityType<GuiBasketBlockEntity>> GUI_BASKET = register("gui_basket", GuiBasketBlockEntity::new, () -> new Block[]{MPBlocks.GUI_BASKET.get()});
    public static final Supplier<BlockEntityType<SacrificialTableBlockEntity>> SACRIFICIAL_TABLE = register("sacrificial_table", SacrificialTableBlockEntity::new, () -> new Block[]{MPBlocks.SACRIFICIAL_TABLE.get()});
    public static final Supplier<BlockEntityType<HollowMudBricksBlockEntity>> HOLLOW_MUD_BRICKS = register("hollow_mud_bricks", HollowMudBricksBlockEntity::new, () -> new Block[]{MPBlocks.HOLLOW_MUD_BRICKS.get()});
    public static final Supplier<BlockEntityType<WhiteJianGrassMatCoveredSacrificialTableBlockEntity>> WHITE_JIAN_GRASS_MAT_COVERED_SACRIFICIAL_TABLE = register("white_jian_grass_mat_covered_sacrificial_table", WhiteJianGrassMatCoveredSacrificialTableBlockEntity::new, () -> new Block[]{MPBlocks.WHITE_JIAN_GRASS_MAT_COVERED_SACRIFICIAL_TABLE.get()});
    public static final Supplier<BlockEntityType<JadeCarverBlockEntity>> JADE_CARVER = register("jade_carver", JadeCarverBlockEntity::new, () -> new Block[]{MPBlocks.JADE_CARVER.get()});
    public static final Supplier<BlockEntityType<CopperZunBottleBlockEntity>> COPPER_ZUN_BOTTLE = register("copper_zun_bottle", CopperZunBottleBlockEntity::new, () -> new Block[]{MPBlocks.COPPER_ZUN_BOTTLE.get()});
    public static final Supplier<BlockEntityType<CopperGuiBlockEntity>> COPPER_GUI = register("copper_gui", CopperGuiBlockEntity::new, () -> new Block[]{MPBlocks.COPPER_GUI.get()});
    public static final Supplier<BlockEntityType<CopperDouWithSauceBlockEntity>> COPPER_DOU_WITH_SAUCE = register("copper_dou_with_sauce", CopperDouWithSauceBlockEntity::new, () -> new Block[]{MPBlocks.COPPER_DOU_CHANGFU_CHICKEN_SAUCE.get()});

    private static <T extends BlockEntity> RegistryObject<BlockEntityType<T>> register(String id, BlockEntityType.BlockEntitySupplier<T> factory, Supplier<Block[]> blocks) {
        return REGISTRY.register(id, () -> BlockEntityType.Builder.of(factory, blocks.get()).build(null));
    }
}

package com.xiris.mountainspoem.registry;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.item.*;
import com.xiris.mountainspoem.item.armor.*;
import com.xiris.mountainspoem.item.tool.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public final class MPItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, MountainsPoem.MOD_ID);

    public static final RegistryObject<SpawnEggItem> RED_RU_SPAWN_EGG = REGISTRY.register("red_ru_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.RED_RU, -10092544, -13434880, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> LEI_SPAWN_EGG = REGISTRY.register("lei_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.LEI, -16764109, -16751002, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> XUAN_TORTOISE_SPAWN_EGG = REGISTRY.register("xuan_tortoise_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.XUAN_TORTOISE, -15000805, -41449, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> CHANGFU_CHICKEN_SPAWN_EGG = REGISTRY.register("changfu_chicken_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.CHANGFU_CHICKEN, -4292332, -10092544, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> LUFISH_SPAWN_EGG = REGISTRY.register("lufish_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.LUFISH, -10092544, -9231353, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> WOOD_WORMS_SPAWN_EGG = REGISTRY.register("wood_worms_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.WOOD_WORMS, -7501495, -10326996, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> BOYI_GOAT_SPAWN_EGG = REGISTRY.register("boyi_goat_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.BOYI_GOAT, -2825748, -13952502, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> WHITE_APE_SPAWN_EGG = REGISTRY.register("white_ape_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.WHITE_APE, -1907998, -15461356, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> NINE_TAILED_FOX_SPAWN_EGG = REGISTRY.register("nine_tailed_fox_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.NINE_TAILED_FOX, -1574407, -8543589, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> GU_EAGLE_SPAWN_EGG = REGISTRY.register("gu_eagle_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.GU_EAGLE, -16751002, -13743281, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> FEI_BULL_SPAWN_EGG = REGISTRY.register("fei_bull_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.FEI_BULL, -9406663, -15199732, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> LUSHUHORSE_SPAWN_EGG = REGISTRY.register("lushuhorse_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.LUSHUHORSE, -2724839, -14155005, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> ZUO_COW_SPAWN_EGG = REGISTRY.register("zuo_cow_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.ZUO_COW, -4286899, -13299702, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> MIN_QU_BIRD_SPAWN_EGG = REGISTRY.register("min_qu_bird_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.MIN_QU_BIRD, -16448765, -1739718, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> XIAN_GOAT_SPAWN_EGG = REGISTRY.register("xian_goat_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.XIAN_GOAT, -2897720, -13492717, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> ZHI_SPAWN_EGG = REGISTRY.register("zhi_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.ZHI, -26368, -1916798, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> FENGHUANG_PHOENIX_SPAWN_EGG = REGISTRY.register("fenghuang_phoenix_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.FENGHUANG_PHOENIX, -13395712, -52480, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> ZHENG_SPAWN_EGG = REGISTRY.register("zheng_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.ZHENG, -1615049, -13235456, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> AO_YIN_SPAWN_EGG = REGISTRY.register("ao_yin_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.AO_YIN, -16317440, -16777216, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> WATER_HORSE_SPAWN_EGG = REGISTRY.register("water_horse_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.WATER_HORSE, -13871258, -16312788, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> QING_GENG_BIRD_SPAWN_EGG = REGISTRY.register("qing_geng_bird_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.QING_GENG_BIRD, -13382656, -16724788, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> HUN_HORSE_SPAWN_EGG = REGISTRY.register("hun_horse_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.HUN_HORSE, -5927295, -10990525, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> HUA_SNAKE_SPAWN_EGG = REGISTRY.register("hua_snake_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.HUA_SNAKE, -39424, -16750951, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> RIVER_MERMAN_SPAWN_EGG = REGISTRY.register("river_merman_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.RIVER_MERMAN, -16751002, -11975869, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> SHAN_GAO_PIG_SPAWN_EGG = REGISTRY.register("shan_gao_pig_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.SHAN_GAO_PIG, -39322, -13434880, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> HANGED_GHOST_SPAWN_EGG = REGISTRY.register("hanged_ghost_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.HANGED_GHOST, -5182999, -5128514, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> IMPERIAL_EXAMINATION_GHOST_SPAWN_EGG = REGISTRY.register("imperial_examination_ghost_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.IMPERIAL_EXAMINATION_GHOST, -6750208, -16777216, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> WANDERING_GHOST_SPAWN_EGG = REGISTRY.register("wandering_ghost_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.WANDERING_GHOST, -7303056, -6177610, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> HUAN_SPAWN_EGG = REGISTRY.register("huan_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.HUAN, -15516606, -1313875, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> UNDER_GHOST_SPAWN_EGG = REGISTRY.register("under_ghost_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.UNDER_GHOST, -3022161, -15853311, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> SOUL_SHARD_SPAWN_EGG = REGISTRY.register("soul_shard_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.SOUL_SHARD, -10381160, -3421237, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> LONG_CHI_SPAWN_EGG = REGISTRY.register("long_chi_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.LONG_CHI, -5332895, -7840204, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> ZHU_HUAI_SPAWN_EGG = REGISTRY.register("zhu_huai_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.ZHU_HUAI, -7175089, -15132391, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> JUFU_SPAWN_EGG = REGISTRY.register("jufu_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.JUFU, -1454165, -9818076, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> CRIMSON_XUAN_TORTOISE_SPAWN_EGG = REGISTRY.register("crimson_xuan_tortoise_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.CRIMSON_XUAN_TORTOISE, -15000805, -6750208, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> LOONG_HEAD_HORSE_BODY_GOD_SPAWN_EGG = REGISTRY.register("loong_head_horse_body_god_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.LOONG_HEAD_HORSE_BODY_GOD, -3637993, -2765930, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> SOUTHERN_MOUNTAINS_GOD_HEAD_SPAWN_EGG = REGISTRY.register("southern_mountains_god_head_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.SOUTHERN_MOUNTAINS_GOD_HEAD, -10128525, -12437191, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> FURIOUS_SOUTHERN_MOUNTAINS_GOD_HEAD_SPAWN_EGG = REGISTRY.register("furious_southern_mountains_god_head_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.FURIOUS_SOUTHERN_MOUNTAINS_GOD_HEAD, -6581369, -10477536, new Item.Properties().stacksTo(64)));
    public static final RegistryObject<SpawnEggItem> BRONZE_DEVOURER_SPAWN_EGG = REGISTRY.register("bronze_devourer_spawn_egg", () -> new ForgeSpawnEggItem(MPEntities.BRONZE_DEVOURER, -4682920, -13282754, new Item.Properties().stacksTo(64)));

    public static final RegistryObject<Item> BRONZE_DEVOURER_EXPOSED_SPAWN_EGG = REGISTRY.register("bronze_devourer_exposed_spawn_egg",
            () -> new ForgeSpawnEggItem(
                    MPEntities.BRONZE_DEVOURER,
                    -4682920,
                    -13282754,
                    new Item.Properties().stacksTo(64)
            ) {
                @Override
                public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
                    if (!context.getLevel().isClientSide) {
                        BlockPos pos = context.getClickedPos().above();
                        Entity entity = MPEntities.BRONZE_DEVOURER.get().create(context.getLevel());
                        entity.getPersistentData().putBoolean("Exposed", true);
                        entity.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
                        context.getLevel().addFreshEntity(entity);
                        if (!context.getPlayer().isCreative()) {
                            context.getItemInHand().shrink(1);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
            }
    );

    public static final RegistryObject<Item> BRONZE_DEVOURER_WEATHERED_SPAWN_EGG = REGISTRY.register("bronze_devourer_weathered_spawn_egg",
            () -> new ForgeSpawnEggItem(MPEntities.BRONZE_DEVOURER, -4682920, -13282754, new Item.Properties().stacksTo(64)) {
                @Override
                public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
                    if (!context.getLevel().isClientSide()) {
                        BlockPos pos = context.getClickedPos().above();
                        Entity entity = MPEntities.BRONZE_DEVOURER.get().create(context.getLevel());
                        entity.getPersistentData().putBoolean("Exposed", true);
                        entity.getPersistentData().putBoolean("Weathered", true);
                        entity.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
                        context.getLevel().addFreshEntity(entity);
                        if (!context.getPlayer().isCreative()) context.getItemInHand().shrink(1);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
    );

    public static final RegistryObject<Item> BRONZE_DEVOURER_WAXED_SPAWN_EGG = REGISTRY.register("bronze_devourer_waxed_spawn_egg",
            () -> new ForgeSpawnEggItem(MPEntities.BRONZE_DEVOURER, -4682920, -13282754, new Item.Properties().stacksTo(64)) {
                @Override
                public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
                    if (!context.getLevel().isClientSide()) {
                        BlockPos pos = context.getClickedPos().above();
                        Entity entity = MPEntities.BRONZE_DEVOURER.get().create(context.getLevel());
                        entity.getPersistentData().putBoolean("Waxed", true);
                        entity.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
                        context.getLevel().addFreshEntity(entity);
                        if (!context.getPlayer().isCreative()) context.getItemInHand().shrink(1);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
    );

    public static final RegistryObject<Item> BRONZE_DEVOURER_EXPOSED_WAXED_SPAWN_EGG = REGISTRY.register("bronze_devourer_exposed_waxed_spawn_egg",
            () -> new ForgeSpawnEggItem(MPEntities.BRONZE_DEVOURER, -4682920, -13282754, new Item.Properties().stacksTo(64)) {
                @Override
                public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
                    if (!context.getLevel().isClientSide()) {
                        BlockPos pos = context.getClickedPos().above();
                        Entity entity = MPEntities.BRONZE_DEVOURER.get().create(context.getLevel());
                        entity.getPersistentData().putBoolean("Exposed", true);
                        entity.getPersistentData().putBoolean("Waxed", true);
                        entity.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
                        context.getLevel().addFreshEntity(entity);
                        if (!context.getPlayer().isCreative()) context.getItemInHand().shrink(1);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
    );

    public static final RegistryObject<Item> BRONZE_DEVOURER_WEATHERED_WAXED_SPAWN_EGG = REGISTRY.register("bronze_devourer_weathered_waxed_spawn_egg",
            () -> new ForgeSpawnEggItem(MPEntities.BRONZE_DEVOURER, -4682920, -13282754, new Item.Properties().stacksTo(64)) {
                @Override
                public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
                    if (!context.getLevel().isClientSide()) {
                        BlockPos pos = context.getClickedPos().above();
                        Entity entity = MPEntities.BRONZE_DEVOURER.get().create(context.getLevel());
                        entity.getPersistentData().putBoolean("Exposed", true);
                        entity.getPersistentData().putBoolean("Weathered", true);
                        entity.getPersistentData().putBoolean("Waxed", true);
                        entity.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
                        context.getLevel().addFreshEntity(entity);
                        if (!context.getPlayer().isCreative()) context.getItemInHand().shrink(1);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
    );

    public static final RegistryObject<Item> BOYI_LEATHER = REGISTRY.register("boyi_leather", BoshileatherItem::new);
    public static final RegistryObject<Item> BLOODCOPPER = REGISTRY.register("bloodcopper", () -> new Item(new Item.Properties().stacksTo(64).fireResistant().rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> BLOODCOPPERPLATE = REGISTRY.register("bloodcopperplate", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> WHITEJADE = REGISTRY.register("whitejade", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> GREENJADE = REGISTRY.register("greenjade", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> MP_JADE_RING = REGISTRY.register("mp_jade_ring", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> JADETABLET = REGISTRY.register("jadetablet", JadetabletItem::new);
    public static final RegistryObject<Item> RED_CLOTH = REGISTRY.register("red_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> RED_CLOTH_PIECE = REGISTRY.register("red_cloth_piece", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> BLOOD_COPPER_SWORD = REGISTRY.register("blood_copper_sword", BloodcopperswordItem::new);
    public static final RegistryObject<Item> JADEPIECE = REGISTRY.register("jadepiece", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> XUN_LEAVES_BERRIES = REGISTRY.register("xun_leaves_berries", XunyearberryItem::new);
    public static final RegistryObject<Item> XUAN_SCALE = REGISTRY.register("xuan_scale", XuanscaleItem::new);
    public static final RegistryObject<Item> XUAN_HELMET_HELMET = REGISTRY.register("xuan_scute_helmet", XuanhelmetItem.Helmet::new);
    public static final RegistryObject<Item> SHATANG_FRUIT = REGISTRY.register("shatang_fruit", () -> new FoodItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(3).saturationMod(0.8f).alwaysEat().effect(new MobEffectInstance(MPMobEffects.BUOYANCY.get(), 600, 0, false, false), 1.0F).build()), 25));
    public static final RegistryObject<Item> LEI_TEETH = REGISTRY.register("lei_teeth", LeiTeethItem::new);
    public static final RegistryObject<Item> DANFRUIT = REGISTRY.register("danfruit", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(20).saturationMod(0.3f).build())));
    public static final RegistryObject<Item> WHITE_FOX_MEAT = REGISTRY.register("white_fox_meat", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON).food((new FoodProperties.Builder()).nutrition(4).saturationMod(1.1f).meat().effect(new MobEffectInstance(MPMobEffects.GU_RESISTANCE.get(), 600, 0), 1.0F).build())));
    public static final RegistryObject<Item> WHITE_APE_MEAT = REGISTRY.register("white_ape_meat", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(4).saturationMod(1.3f).meat().build())));
    public static final RegistryObject<Item> JADE_PASTE = REGISTRY.register("jade_paste", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON).food((new FoodProperties.Builder()).nutrition(6).saturationMod(4f).build())));
    public static final RegistryObject<Item> JADE_PASTE_BUCKET = REGISTRY.register("jade_paste_bucket", JadePasteBucketItem::new);
    public static final RegistryObject<Item> WOODS_WORMS = REGISTRY.register("woods_worms", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(2).saturationMod(0.3f).meat().build())));
    //public static final RegistryObject<Item> BIG_CARROTS = REGISTRY.register("big_carrots", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.3f).build())));
    public static final RegistryObject<Item> JIANG_STICK = REGISTRY.register("jiang_stick", NewjaingstickItem::new);
    public static final RegistryObject<Item> CARNELIAN = REGISTRY.register("carnelian", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> YAN_FRUIT = REGISTRY.register("yan_fruit", () -> new FoodItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(2).saturationMod(0.3f).build()), 24));
    public static final RegistryObject<Item> RED_RU_FISH = REGISTRY.register("red_ru_fish", RedRuFishItem::new);
    public static final RegistryObject<Item> COOKED_RED_RU_FISH = REGISTRY.register("cooked_red_ru_fish", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(4).saturationMod(1.2f).build())));
    public static final RegistryObject<Item> COOKED_WHITE_APE_MEAT = REGISTRY.register("cooked_white_ape_meat", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(7).saturationMod(0.8f).meat().build())));
    public static final RegistryObject<Item> COOKED_FOX_MEAT = REGISTRY.register("cooked_fox_meat", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(9).saturationMod(0.5f).meat().effect(new MobEffectInstance(MPMobEffects.GU_RESISTANCE.get(), 600, 0), 1.0F).build())));
    public static final RegistryObject<Item> WHITE_FOX_FUR = REGISTRY.register("white_fox_fur", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> TOKEN = REGISTRY.register("token", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> PLAGUE_HORN = REGISTRY.register("plague_horn", PlagueHornItem::new);
    public static final RegistryObject<Item> JINYU_JADE = REGISTRY.register("jinyu_jade", JinyuJadeItem::new);
    public static final RegistryObject<Item> WHITE_FOX_COAT = REGISTRY.register("white_fox_coat", WhiteArmorItem.Chestplate::new);
    public static final RegistryObject<Item> HUN_MEAT = REGISTRY.register("hun_meat", HunMeatItem::new);
    public static final RegistryObject<Item> COOKED_HUN_MEAT = REGISTRY.register("cooked_hun_meat", () -> new FoodItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(7).saturationMod(0.7f).meat().build()), 28));
    public static final RegistryObject<Item> DIP_OIL_VINES = REGISTRY.register("dip_oil_vines", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> DIP_OIL_VINES_PLATE = REGISTRY.register("dip_oil_vines_plate", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final Supplier<VinesArmorsItem> VINES_ARMORS_HELMET = REGISTRY.register("vines_armors_helmet", () -> new VinesArmorsItem(ArmorItem.Type.HELMET, new Item.Properties()));
    public static final Supplier<VinesArmorsItem> VINES_ARMORS_CHESTPLATE = REGISTRY.register("vines_armors_chestplate", () -> new VinesArmorsItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> LEI_MEAT = REGISTRY.register("lei_meat", LeiMeatItem::new);
    public static final RegistryObject<Item> COOKED_LEI_MEAT = REGISTRY.register("cooked_lei_meat", () -> new FoodItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(8).saturationMod(1f).meat().build()), 28));
    public static final RegistryObject<Item> CHANGFU_CHICKEN = REGISTRY.register("changfu_chicken", ChangfuChickenItem::new);
    public static final RegistryObject<Item> COOKED_CHANGFU_CHICKEN = REGISTRY.register("cooked_changfu_chicken", CookedChangfuChickenItem::new);
    public static final RegistryObject<Item> WET_DIP_OIL_VINES = REGISTRY.register("wet_dip_oil_vines", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> QING_GENG_MEAT = REGISTRY.register("qing_geng_meat", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(3).saturationMod(0.4f).meat().build())));
    public static final RegistryObject<Item> COOKED_QING_GENG_MEAT = REGISTRY.register("cooked_qing_geng_meat", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(7).saturationMod(1f).meat().build())));
    public static final RegistryObject<Item> LEI_MANE = REGISTRY.register("lei_mane", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> LUSHU_HORSE_HAIR = REGISTRY.register("lushu_horse_hair", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> XIAN_GOAT_FAT = REGISTRY.register("xian_goat_fat", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> XIAN_GOAT_OIL_BOTTLE = REGISTRY.register("xian_goat_oil_bottle", AnimalOilBottleItem::new);
    public static final RegistryObject<Item> DRY_VINES = REGISTRY.register("dry_vines", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> KNOWLEDGE_BAMBOO_SLIPS = REGISTRY.register("knowledge_bamboo_slips", KnowledgeBambooSlipsItem::new);
    public static final RegistryObject<Item> PLAGUE_HALBERD = REGISTRY.register("plague_halberd", PlagueHalberdItem::new);
    public static final RegistryObject<Item> BOYI_LEG = REGISTRY.register("boyi_leg", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.5f).meat().build())));
    public static final RegistryObject<Item> COOKED_BOYI_LEG = REGISTRY.register("cooked_boyi_leg", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(12).saturationMod(0.6f).meat().build())));
    public static final RegistryObject<Item> RAW_LUFISH = REGISTRY.register("raw_lufish", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.4f).meat().effect(new MobEffectInstance(MPMobEffects.CARBUNCLES_RESISTANCE.get(), 3000, 0), 1.0F).build())));
    public static final RegistryObject<Item> COOKED_LUFISH = REGISTRY.register("cooked_lufish", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(4).saturationMod(1.5f).meat().effect(new MobEffectInstance(MPMobEffects.CARBUNCLES_RESISTANCE.get(), 3000, 0), 1.0F).build())));
    public static final RegistryObject<Item> RONG_GRASS_TUBER = REGISTRY.register("rong_grass_tuber", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(6).saturationMod(0.5f).build())));
    public static final RegistryObject<Item> UNDER_IRON_PIECE = REGISTRY.register("under_iron_piece", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> UNDER_IRONS = REGISTRY.register("under_irons", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> PUREED_RONG_GRASS_TUBER = REGISTRY.register("pureed_rong_grass_tuber", PureedRongGrassTuberItem::new);
    public static final RegistryObject<Item> ZHUYU_AND_ONION_SOUP = REGISTRY.register("zhuyu_and_onion_soup", ZhuyuAndOnionSoupInAWoodenBowlItem::new);
    public static final RegistryObject<Item> BROWN_LEI_MANE = REGISTRY.register("brown_lei_mane", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> ZHENG_SALIVA = REGISTRY.register("zheng_saliva", ZhengSalivaItem::new);
    public static final RegistryObject<Item> XUAN_SHELLS = REGISTRY.register("xuan_shells", XuanShellsItem::new);
    public static final RegistryObject<Item> TRIUMPH_XUAN_SHELLS = REGISTRY.register("triumph_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> CHIVALROUS_XUAN_SHELLS = REGISTRY.register("chivalrous_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> HARVEST_XUAN_SHELLS = REGISTRY.register("harvest_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> VITALITY_XUAN_SHELLS = REGISTRY.register("vitality_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> RAIN_XUAN_SHELLS = REGISTRY.register("rain_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> THRONE_XUAN_SHELLS = REGISTRY.register("throne_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> GU_EAGLE_FEATHER = REGISTRY.register("gu_eagle_feather", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> THE_SOUTHERN_MOUNTAIN_JADE_PENDANT = REGISTRY.register("the_southern_mountain_jade_pendant", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.RARE), "item.mountains_poem.item.decsr.sm_1_pendant"));
    public static final RegistryObject<Item> SAILING_XUAN_SHELLS = REGISTRY.register("sailing_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> HUNT_XUAN_SHELLS = REGISTRY.register("hunt_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> HEALTH_XUAN_SHELLS = REGISTRY.register("health_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> IMMORTALITY_XUAN_SHELLS = REGISTRY.register("immortality_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> WISDOM_XUAN_SHELLS = REGISTRY.register("wisdom_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> EVENTIDE_HORN = REGISTRY.register("eventide_horn", () -> new Item(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.RARE)));
    public static final RegistryObject<Item> ICY_FANGS = REGISTRY.register("icy_fangs", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    //public static final RegistryObject<Item> FLASHING_FUR = REGISTRY.register("flashing_fur", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    //public static final RegistryObject<Item> VITALITY_FEATHER = REGISTRY.register("vitality_feather", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    //public static final RegistryObject<Item> TWISTED_CLAWS = REGISTRY.register("twisted_claws", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> ETERNAL_HEART = REGISTRY.register("eternal_heart", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.RARE).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.6f).meat().build())));
    //public static final RegistryObject<Item> DARK_FEATHER = REGISTRY.register("dark_feather", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> INFERIOR_JADE = REGISTRY.register("inferior_jade", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> UNDER_IRON_SWORD = REGISTRY.register("under_iron_sword", UnderIronSwordItem::new);
    public static final RegistryObject<Item> SCINTILLATION_ENGRAVED_XUAN_SHELLS = REGISTRY.register("scintillation_engraved_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> GANLIN_ENGRAVED_XUAN_SHELLS = REGISTRY.register("ganlin_engraved_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> DAZZLING_STAR_ENGRAVED_XUAN_SHELLS = REGISTRY.register("dazzling_star_engraved_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> RUST_ENGRAVED_XUAN_SHELLS = REGISTRY.register("rust_engraved_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SCARLET_TWILIGHT_ENGRAVED_XUAN_SHELLS = REGISTRY.register("scarlet_twilight_engraved_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> DUSTY_SOIL_ENGRAVED_XUAN_SHELLS = REGISTRY.register("dusty_soil_engraved_xuan_shells", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> WHITE_CLOTH = REGISTRY.register("white_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> LUSHU_LEATHER = REGISTRY.register("lushu_leather", LushuLeatherItem::new);
    public static final RegistryObject<Item> WROUGHT_PATTERN_ZUN = REGISTRY.register("wrought_pattern_zun", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON), "item.mountains_poem.item.decsr.zun"));
    public static final RegistryObject<Item> BLANK_TOTEM_SCROLLS = REGISTRY.register("blank_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.blank"));
    public static final RegistryObject<Item> BOYI_TOTEM_SCROLLS = REGISTRY.register("boyi_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.boshi"));
    public static final RegistryObject<Item> CHANGFU_TOTEM_SCROLLS = REGISTRY.register("changfu_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.changfu"));
    public static final RegistryObject<Item> PLAGUE_HORN_CORE = REGISTRY.register("plague_horn_core", PlagueHornCoreItem::new);
    public static final RegistryObject<Item> TEETH_GRAVER = REGISTRY.register("teeth_graver", TeethGraverItem::new);
    public static final RegistryObject<Item> THE_SECOND_SOUTHERN_MOUNTAIN_JADE_PENDANT = REGISTRY.register("the_second_southern_mountain_jade_pendant", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.RARE), "item.mountains_poem.item.decsr.sm_1_pendant"));
    public static final RegistryObject<Item> ZHUYU_GRASS_JUICE = REGISTRY.register("zhuyu_grass_juice", ZhuyuGrassJuiceItem::new);
    public static final RegistryObject<Item> LEI_STEW = REGISTRY.register("lei_stew", LeiStewInAWoodenBowlItem::new);
    public static final RegistryObject<Item> PEACH_BLOSSOM_STICK = REGISTRY.register("peach_blossom_stick", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> RESENTFUL_LEAD = REGISTRY.register("resentful_lead", ResentfulLeadItem::new);
    public static final RegistryObject<Item> ALGAE_JADE = REGISTRY.register("algae_jade", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> ENGRAVED_XUAN_SHELLS_CHANGFU = REGISTRY.register("engraved_xuan_shells_changfu", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.changfu"));
    public static final RegistryObject<Item> ENGRAVED_XUAN_SHELLS_BOYI = REGISTRY.register("engraved_xuan_shells_boyi", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.boshi"));
    //public static final Supplier<TheBloodCopperItem> BLOOD_COPPER_HELMET = REGISTRY.register("blood_copper_helmet", () -> new TheBloodCopperItem(ArmorItem.Type.HELMET, new Item.Properties()));
    //public static final Supplier<TheBloodCopperItem> BLOOD_COPPER_CHESTPLATE = REGISTRY.register("blood_copper_chestplate", () -> new TheBloodCopperItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> BLOOD_COPPER_HELMET = REGISTRY.register("blood_copper_helmet", TheBloodCopperArmorsArmorItem.Helmet::new);
    public static final RegistryObject<Item> BLOOD_COPPER_CHESTPLATE = REGISTRY.register("blood_copper_chestplate", TheBloodCopperArmorsArmorItem.Chestplate::new);
    public static final RegistryObject<Item> BLOOD_COPPER_LEGGINGS = REGISTRY.register("blood_copper_leggings", TheBloodCopperArmorsArmorItem.Leggings::new);
    public static final RegistryObject<Item> BLOOD_COPPER_BOOTS = REGISTRY.register("blood_copper_boots", TheBloodCopperArmorsArmorItem.Boots::new);
    public static final RegistryObject<Item> AO_YIN_FUR_COAT_CHESTPLATE = REGISTRY.register("ao_yin_fur_coat_chestplate", AoYinFurCoatArmorItem.Chestplate::new);
    //public static final Supplier<UnderIronItem> UNDER_IRON_HELMET = REGISTRY.register("under_iron_helmet", () -> new UnderIronItem(ArmorItem.Type.HELMET, new Item.Properties()));
    //public static final Supplier<UnderIronItem> UNDER_IRON_CHESTPLATE = REGISTRY.register("under_iron_chestplate", () -> new UnderIronItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> UNDER_IRON_HELMET = REGISTRY.register("under_iron_helmet", UnderIrontItem.Helmet::new);
    public static final RegistryObject<Item> UNDER_IRON_CHESTPLATE = REGISTRY.register("under_iron_chestplate", UnderIrontItem.Chestplate::new);
    public static final RegistryObject<Item> UNDER_IRON_LEGGINGS = REGISTRY.register("under_iron_leggings", UnderIrontItem.Leggings::new);
    public static final RegistryObject<Item> UNDER_IRON_BOOTS = REGISTRY.register("under_iron_boots", UnderIrontItem.Boots::new);
    public static final RegistryObject<Item> WHITE_FOX_TAIL = REGISTRY.register("white_fox_tail", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> THE_UNDER = REGISTRY.register("the_under", TheUnderItem::new);
    public static final RegistryObject<Item> SCARLET_THORN = REGISTRY.register("scarlet_thorn", ScarletThornItem::new);
    public static final RegistryObject<Item> WROUGHT_PATTERN_JUE = REGISTRY.register("wrought_pattern_jue", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON), "item.mountains_poem.item.decsr.jue"));
    public static final RegistryObject<Item> COPPER_JUE = REGISTRY.register("copper_jue", CopperJueItem::new);
    public static final RegistryObject<Item> WATER_COPPER_JUE = REGISTRY.register("water_copper_jue", WaterCopperJueItem::new);
    public static final RegistryObject<Item> ZHUYU_COPPER_JUE = REGISTRY.register("zhuyu_copper_jue", ZhuyuCopperJueItem::new);
    public static final RegistryObject<Item> WROUGHT_PATTERN_SMALL_DING = REGISTRY.register("wrought_pattern_small_ding", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON), "item.mountains_poem.item.decsr.small_ding"));
    public static final RegistryObject<Item> MILK_COPPER_JUE = REGISTRY.register("milk_copper_jue", MilkCopperJueItem::new);
    public static final RegistryObject<Item> BOTTLE_OF_SOUL_SHARDS = REGISTRY.register("bottle_of_soul_shards", BottleOfSoulShardsItem::new);
    public static final RegistryObject<Item> UNDER_ARMOR_TRIM_SMITHING_TEMPLATE = REGISTRY.register("under_armor_trim_smithing_template", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "mountains_poem:under_armor_trim_smithing_template_dscr", "", "item.mountains_poem.under_armor_trim.base_slot_description", "item.mountains_poem.under_armor_trim.applies_to", "item.mountains_poem.under_armor_trim.upgrade_description", "item.mountains_poem.under_armor_trim.ingredients"));
    public static final RegistryObject<Item> TING_ZHU_JUICE_BOTTLE = REGISTRY.register("ting_zhu_juice_bottle", TingZhuJuiceBottleItem::new);
    public static final RegistryObject<Item> TING_ZHU_JUICE_COPPER_JUE = REGISTRY.register("ting_zhu_juice_copper_jue", TingZhuJuiceCopperJueItem::new);
    public static final RegistryObject<Item> BLOOD_COPPER_INGOT = REGISTRY.register("blood_copper_ingot", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> LEI_TEETH_SWORD = REGISTRY.register("lei_teeth_sword", LeiTeethSwordItem::new);
    public static final RegistryObject<Item> WRAPPED_CHANGFU_CHICKEN = REGISTRY.register("wrapped_changfu_chicken", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(3).saturationMod(0.3f).meat().effect(new MobEffectInstance(MPMobEffects.NOCTURNAL_JOURNEYMAN.get(), 600, 1), 1.0F).build())));
    public static final RegistryObject<Item> CHANGFU_CHICKEN_WRAPPED_IN_MUD = REGISTRY.register("changfu_chicken_wrapped_in_mud", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(3).saturationMod(0.3f).effect(new MobEffectInstance(MPMobEffects.NOCTURNAL_JOURNEYMAN.get(), 600, 1), 1.0F).effect(new MobEffectInstance(MobEffects.CONFUSION, 300, 1), 0.3F).build())));
    public static final RegistryObject<Item> CHANGFU_CHICKEN_WRAPPED_IN_BURNT_MUD = REGISTRY.register("changfu_chicken_wrapped_in_burnt_mud", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(2f).effect(new MobEffectInstance(MPMobEffects.NOCTURNAL_JOURNEYMAN.get(), 600, 1), 1.0F).effect(new MobEffectInstance(MobEffects.CONFUSION, 200, 1), 0.1F).build())));
    public static final RegistryObject<Item> CONCOCTED_CHANGFU_CHICKEN = REGISTRY.register("concocted_changfu_chicken", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(16).saturationMod(3f).effect(new MobEffectInstance(MPMobEffects.NOCTURNAL_JOURNEYMAN.get(), 1200, 1), 1.0F).build())));
    public static final RegistryObject<Item> GINGER = REGISTRY.register("ginger", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(3).saturationMod(0.3f).build())));
    public static final RegistryObject<Item> GINGER_SLICES = REGISTRY.register("ginger_slices", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(1).saturationMod(0.1f).build())));
    public static final RegistryObject<Item> GREEN_ONION = REGISTRY.register("green_onion", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(3).saturationMod(0.6f).build())));
    public static final RegistryObject<Item> GARLIC = REGISTRY.register("garlic", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(3).saturationMod(0.9f).build())));
    public static final RegistryObject<Item> GARLIC_CLOVES = REGISTRY.register("garlic_cloves", GarlicClovesItem::new);
    public static final RegistryObject<Item> CHOPPED_GREEN_ONION = REGISTRY.register("chopped_green_onion", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(1).saturationMod(0.2f).build())));
    public static final RegistryObject<Item> WROUGHT_PATTERN_DOU = REGISTRY.register("wrought_pattern_dou", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON), "item.mountains_poem.item.decsr.dou"));
    public static final RegistryObject<Item> LEI_MEAT_SAUCE = REGISTRY.register("lei_meat_sauce", LeiMeatSauceItem::new);
    public static final RegistryObject<Item> BOYI_MEAT_SAUCE = REGISTRY.register("boyi_meat_sauce", BoyiMeatSauceItem::new);
    public static final RegistryObject<Item> RICE = REGISTRY.register("rice", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(3).saturationMod(0.3f).build())));
    public static final RegistryObject<Item> SHATANG_FRUIT_COOKIE = REGISTRY.register("shatang_fruit_cookie", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.4f).effect(new MobEffectInstance(MPMobEffects.BUOYANCY.get(), 600, 0, false, false), 1.0F).build())));
    public static final RegistryObject<Item> MOONCAKE_CRUST = REGISTRY.register("mooncake_crust", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(2).saturationMod(0.2f).build())));
    public static final RegistryObject<Item> MOONCAKE_GINGER = REGISTRY.register("mooncake_ginger", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(10).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.ginger"));
    public static final RegistryObject<Item> SACRIFICE_ARMOR_TRIM_SMITHING_TEMPLATE = REGISTRY.register("sacrifice_armor_trim_smithing_template", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "mountains_poem:sacrifice_armor_trim_smithing_template_dscr", "", "item.mountains_poem.under_armor_trim.base_slot_description", "item.mountains_poem.under_armor_trim.applies_to", "item.mountains_poem.under_armor_trim.upgrade_description", "item.mountains_poem.under_armor_trim.ingredients"));
    public static final RegistryObject<Item> UNBAKED_MOONCAKE_GINGER = REGISTRY.register("unbaked_mooncake_ginger", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.ginger"));
    public static final RegistryObject<Item> MOONCAKE_FRUITS = REGISTRY.register("mooncake_fruits", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(10).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.fruits"));
    public static final RegistryObject<Item> UNBAKED_MOONCAKE_FRUITS = REGISTRY.register("unbaked_mooncake_fruits", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.fruits"));
    public static final RegistryObject<Item> MOONCAKE_CENTIPEDE = REGISTRY.register("mooncake_centipede", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(10).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.JUMP, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.centipede"));
    public static final RegistryObject<Item> UNBAKED_MOONCAKE_CENTIPEDE = REGISTRY.register("unbaked_mooncake_centipede", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.JUMP, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.centipede"));
    public static final RegistryObject<Item> CENTIPEDE = REGISTRY.register("centipede", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(2).saturationMod(0.2f).meat().build())));
    public static final RegistryObject<Item> ENGRAVED_XUAN_SHELLS_PIGLIN = REGISTRY.register("engraved_xuan_shells_piglin", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.piglin"));
    public static final RegistryObject<Item> ENGRAVED_XUAN_SHELLS_CHICKEN = REGISTRY.register("engraved_xuan_shells_chicken", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.chicken"));
    public static final RegistryObject<Item> PIGLIN_TOTEM_SCROLLS = REGISTRY.register("piglin_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.piglin"));
    public static final RegistryObject<Item> CHICKEN_TOTEM_SCROLLS = REGISTRY.register("chicken_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.chicken"));
    public static final RegistryObject<Item> COPPER_YUE = REGISTRY.register("copper_yue", CopperYueItem::new);
    public static final RegistryObject<Item> WROUGHT_PATTERN_YUE = REGISTRY.register("wrought_pattern_yue", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON), "item.mountains_poem.item.decsr.yue"));
    public static final RegistryObject<Item> WROUGHT_PATTERN_GUI = REGISTRY.register("wrought_pattern_gui", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON), "item.mountains_poem.item.decsr.gui"));
    public static final RegistryObject<Item> COPPER_DAGGER_AXE = REGISTRY.register("copper_dagger_axe", CopperDaggerAxeItem::new);
    public static final RegistryObject<Item> WROUGHT_PATTERN_DAGGER_AXE = REGISTRY.register("wrought_pattern_dagger_axe", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON), "item.mountains_poem.item.decsr.ge"));
    public static final RegistryObject<Item> LONG_CHI_MEAT = REGISTRY.register("long_chi_meat", LongChiMeatItem::new);
    public static final RegistryObject<Item> COOKED_LONG_CHI_MEAT = REGISTRY.register("cooked_long_chi_meat", CookedLongChiMeatItem::new);
    public static final RegistryObject<Item> MOONCAKE_EGG_YOLK = REGISTRY.register("mooncake_egg_yolk", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(10).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.JUMP, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.egg_yolk"));
    public static final RegistryObject<Item> UNBAKED_MOONCAKE_EGG_YOLK = REGISTRY.register("unbaked_mooncake_egg_yolk", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.JUMP, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.egg_yolk"));
    public static final RegistryObject<Item> ELDER_LOONG_ARMOR_TRIM_SMITHING_TEMPLATE = REGISTRY.register("elder_loong_armor_trim_smithing_template", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "mountains_poem:elder_loong_armor_trim_smithing_template_dscr", "", "item.mountains_poem.under_armor_trim.base_slot_description", "item.mountains_poem.under_armor_trim.applies_to", "item.mountains_poem.under_armor_trim.upgrade_description", "item.mountains_poem.under_armor_trim.ingredients"));
    public static final RegistryObject<Item> MANTOU = REGISTRY.register("mantou", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(4).saturationMod(1f).build())));
    public static final RegistryObject<Item> SWEET_RICE_CAKE = REGISTRY.register("sweet_rice_cake", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(3).saturationMod(4f).alwaysEat().effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 2), 1.0F).build())));
    public static final RegistryObject<Item> MANTOU_WITH_LEI_MEAT_SAUCE = REGISTRY.register("mantou_with_lei_meat_sauce", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(1.1f).meat().effect(new MobEffectInstance(MobEffects.SATURATION, 100, 0), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0), 1.0F).build())));
    public static final RegistryObject<Item> MANTOU_WITH_BOYI_MEAT_SAUCE = REGISTRY.register("mantou_with_boyi_meat_sauce", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(7).saturationMod(0.9f).meat().effect(new MobEffectInstance(MobEffects.SATURATION, 100, 0), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0), 1.0F).build())));
    public static final RegistryObject<Item> MANTOU_SOAKED_IN_MUTTON_SOUP = REGISTRY.register("mantou_soaked_in_mutton_soup", MantouSoakedInMuttonSoupItem::new);
    public static final RegistryObject<Item> MANTOU_WITH_MEAT = REGISTRY.register("mantou_with_meat", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.8f).alwaysEat().build())));
    public static final RegistryObject<Item> COOKED_RICE = REGISTRY.register("cooked_rice", CookedRiceItem::new);
    public static final RegistryObject<Item> RAW_RICE = REGISTRY.register("raw_rice", RawRiceItem::new);
    public static final RegistryObject<Item> CHANGFU_CHICKEN_SAUCE = REGISTRY.register("changfu_chicken_sauce", ChangfuChickenSauceItem::new);
    public static final RegistryObject<Item> COOKED_RICE_WITH_LEI_MEAT_SAUCE = REGISTRY.register("cooked_rice_with_lei_meat_sauce", CookedRiceWithLeiMeatSauceItem::new);
    public static final RegistryObject<Item> MANTOU_WITH_CHANGFU_CHICKEN_SAUCE = REGISTRY.register("mantou_with_changfu_chicken_sauce", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(1.4f).alwaysEat().effect(new MobEffectInstance(MobEffects.SATURATION, 100, 0), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0), 1.0F).effect(new MobEffectInstance(MPMobEffects.NOCTURNAL_JOURNEYMAN.get(), 100, 0), 1.0F).build())));
    public static final RegistryObject<Item> COOKED_RICE_WITH_CHANGFU_CHICKEN_SAUCE = REGISTRY.register("cooked_rice_with_changfu_chicken_sauce", CookedRiceWithChangfuChickenSauceItem::new);
    public static final RegistryObject<Item> COOKED_RICE_WITH_BOYI_MEAT_SAUCE = REGISTRY.register("cooked_rice_with_boyi_meat_sauce", CookedRiceWithBoyiMeatSauceItem::new);
    public static final RegistryObject<Item> ICY_FANGS_MACE = REGISTRY.register("icy_fangs_mace", IcyFangsMaceItem::new);
    public static final RegistryObject<Item> PEACHWOOD_SWORD = REGISTRY.register("peachwood_sword", PeachwoodSwordItem::new);
    public static final RegistryObject<Item> MOONCAKE_HONEY = REGISTRY.register("mooncake_honey", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(10).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.HEAL, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.honey"));
    public static final RegistryObject<Item> UNBAKED_MOONCAKE_HONEY = REGISTRY.register("unbaked_mooncake_honey", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.HEAL, 100, 0), 1.0F).build()), "item.mountains_poem.item.mooncake.filling", "item.mountains_poem.item.mooncake.honey"));

    public static final RegistryObject<Item> COLD_CRIMSON_FUNGUS_SALAD = REGISTRY.register("cold_crimson_fungus_salad", ColdCrimsonFungusSaladItem::new);
    public static final RegistryObject<Item> ANCIENT_FIVE_NUTS_MOONCAKE = REGISTRY.register("ancient_five_nuts_mooncake", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(10).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.CONFUSION, 360, 0), 1.0F).effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 360, 0), 1.0F).build())));
    public static final RegistryObject<Item> UNBAKED_ANCIENT_FIVE_NUTS_MOONCAKE = REGISTRY.register("unbaked_ancient_five_nuts_mooncake", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(1f).alwaysEat().effect(new MobEffectInstance(MobEffects.CONFUSION, 360, 0), 1.0F).effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 360, 0), 1.0F).build())));
    public static final RegistryObject<Item> SANGUINE_MOONCAKE = REGISTRY.register("sanguine_mooncake", SanguineMooncakeItem::new);
    public static final RegistryObject<Item> UNBAKED_SANGUINE_MOONCAKE = REGISTRY.register("unbaked_sanguine_mooncake", UnbakedSanguineMooncakeItem::new);
    public static final RegistryObject<Item> UNDER_FLOWER_MOONCAKE = REGISTRY.register("under_flower_mooncake", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(8).saturationMod(1.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 360, 2), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 480, 2), 1.0F).effect(new MobEffectInstance(MobEffects.GLOWING, 480, 0), 1.0F).build())));
    public static final RegistryObject<Item> UNBAKED_UNDER_FLOWER_MOONCAKE = REGISTRY.register("unbaked_under_flower_mooncake", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 360, 2), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 480, 2), 1.0F).effect(new MobEffectInstance(MobEffects.GLOWING, 480, 0), 1.0F).build())));
    public static final RegistryObject<Item> ETERNAL_HEART_MOONCAKE = REGISTRY.register("eternal_heart_mooncake", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(10).saturationMod(5f).alwaysEat().effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 2), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 2), 1.0F).effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0), 1.0F).effect(new MobEffectInstance(MobEffects.WATER_BREATHING, 600, 0), 1.0F).effect(new MobEffectInstance(MPMobEffects.GU_RESISTANCE.get(), 600, 0), 1.0F).build())));
    public static final RegistryObject<Item> UNBAKED_ETERNAL_HEART_MOONCAKE = REGISTRY.register("unbaked_eternal_heart_mooncake", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 2), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 2), 1.0F).effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0), 1.0F).effect(new MobEffectInstance(MobEffects.WATER_BREATHING, 600, 0), 1.0F).effect(new MobEffectInstance(MPMobEffects.GU_RESISTANCE.get(), 600, 0), 1.0F).build())));
    public static final RegistryObject<Item> DARK_CUISINE_MOONCAKE = REGISTRY.register("dark_cuisine_mooncake", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON).food((new FoodProperties.Builder()).nutrition(10).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.CONFUSION, 360, 0), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 480, 2), 1.0F).effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 480, 0), 1.0F).build())));
    public static final RegistryObject<Item> CLASSIC_SUPER_DARK_CUISINE_MOONCAKE = REGISTRY.register("classic_super_dark_cuisine_mooncake", ClassicSuperDarkCuisineMooncakeItem::new);
    public static final RegistryObject<Item> UNBAKED_CUISINE_MOONCAKE = REGISTRY.register("unbaked_cuisine_mooncake", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(1f).alwaysEat().effect(new MobEffectInstance(MobEffects.CONFUSION, 360, 0), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 480, 2), 1.0F).effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 480, 0), 1.0F).build())));

    public static final RegistryObject<Item> THE_NINTH_CENTRAL_MOUNTAIN_JADE_PENDANT = REGISTRY.register("the_ninth_central_mountain_jade_pendant", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.RARE), "item.mountains_poem.item.decsr.sm_1_pendant"));
    public static final RegistryObject<Item> LEI_TOTEM_SCROLLS = REGISTRY.register("lei_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.lei"));
    public static final RegistryObject<Item> ENGRAVED_XUAN_SHELLS_LEI = REGISTRY.register("engraved_xuan_shells_lei", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.lei"));
    public static final RegistryObject<Item> LONG_CHI_TOTEM_SCROLLS = REGISTRY.register("long_chi_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.long_chi"));
    public static final RegistryObject<Item> ENGRAVED_XUAN_SHELLS_LONG_CHI = REGISTRY.register("engraved_xuan_shells_long_chi", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.long_chi"));
    public static final RegistryObject<Item> ZHENG_TOTEM_SCROLLS = REGISTRY.register("zheng_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.zheng"));
    public static final RegistryObject<Item> ENGRAVED_XUAN_SHELLS_ZHENG = REGISTRY.register("engraved_xuan_shells_zheng", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.zheng"));
    public static final RegistryObject<Item> ENDER_DRAGON_TOTEM_SCROLLS = REGISTRY.register("ender_dragon_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.ender_dragon"));
    public static final RegistryObject<Item> SOUTH_MOUNTAINS_GOD_TOTEM_SCROLLS = REGISTRY.register("south_mountains_god_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.south_mountains_god"));
    public static final RegistryObject<Item> ENGRAVED_XUAN_SHELLS_ENDER_DRAGON = REGISTRY.register("engraved_xuan_shells_ender_dragon", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.ender_dragon"));
    public static final RegistryObject<Item> ENGRAVED_XUAN_SHELLS_ZHI = REGISTRY.register("engraved_xuan_shells_zhi", () -> new TooltipItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.zhi"));
    public static final RegistryObject<Item> ZHI_TOTEM_SCROLLS = REGISTRY.register("zhi_totem_scrolls", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "item.mountains_poem.item.decsr.totem.zhi"));
    public static final RegistryObject<Item> JUFU_HUMERUS = REGISTRY.register("jufu_humerus", JufuHumerusItem::new);
    public static final RegistryObject<Item> GOLDEN_XUN_LEAVES_BERRIES = REGISTRY.register("golden_xun_leaves_berries", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.RARE).food((new FoodProperties.Builder()).nutrition(5).saturationMod(1.2f).alwaysEat().effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 2), 1.0F).effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 2), 1.0F).build())));
    public static final RegistryObject<Item> GOLDEN_YAN_FRUIT = REGISTRY.register("golden_yan_fruit", () -> new FoodItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(1.2f).alwaysEat().effect(new MobEffectInstance(MPMobEffects.GU_RESISTANCE.get(), 1200, 0), 1.0F).effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0F).effect(new MobEffectInstance(MobEffects.WATER_BREATHING, 1200, 0), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 2), 1.0F).build()), 24));
    public static final RegistryObject<Item> BAKED_RONG_GRASS_TUBER = REGISTRY.register("baked_rong_grass_tuber", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(7).saturationMod(0.8f).build())));

    public static final RegistryObject<Item> THROWER_ARMOR_TRIM_SMITHING_TEMPLATE = REGISTRY.register("thrower_armor_trim_smithing_template", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON), "mountains_poem:thrower_armor_trim_smithing_template_dscr", "", "item.mountains_poem.under_armor_trim.base_slot_description", "item.mountains_poem.under_armor_trim.applies_to", "item.mountains_poem.under_armor_trim.upgrade_description", "item.mountains_poem.under_armor_trim.ingredients"));
    public static final RegistryObject<Item> GOLDEN_SHATANG_FRUIT = REGISTRY.register("golden_shatang_fruit", () -> new FoodItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON).food((new FoodProperties.Builder()).nutrition(6).saturationMod(1.2f).alwaysEat().effect(new MobEffectInstance(MPMobEffects.GU_RESISTANCE.get(), 1200, 0), 1.0F).effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0F).effect(new MobEffectInstance(MobEffects.WATER_BREATHING, 1200, 0), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 2), 1.0F).build()), 24));
    public static final RegistryObject<Item> GOLDEN_WATER_HORSE_ARMOR = REGISTRY.register("golden_water_horse_armor", () -> new WaterHorseArmorItem(22));
    public static final RegistryObject<Item> DIAMOND_WATER_HORSE_ARMOR = REGISTRY.register("diamond_water_horse_armor", () -> new WaterHorseArmorItem(10));
    public static final RegistryObject<Item> IRON_WATER_HORSE_ARMOR = REGISTRY.register("iron_water_horse_armor", () -> new WaterHorseArmorItem(14));
    public static final RegistryObject<Item> WATER_HORSE_MANE = REGISTRY.register("water_horse_mane", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> NETHERITE_WATER_HORSE_ARMOR = REGISTRY.register("netherite_water_horse_armor", () -> new WaterHorseArmorItem(15));
    public static final RegistryObject<Item> BLOOD_COPPER_WATER_HORSE_ARMOR = REGISTRY.register("blood_copper_water_horse_armor", () -> new WaterHorseArmorItem(20));
    public static final RegistryObject<Item> JUFU_HUMERUS_GLAIVE = REGISTRY.register("jufu_humerus_glaive", JufuHumerusGlaiveItem::new);
    public static final RegistryObject<Item> BLOOD_COPPER_YUE = REGISTRY.register("blood_copper_yue", BloodCopperYueItem::new);
    public static final RegistryObject<Item> BLOOD_COPPER_UPGRADE_SMITHING_TEMPLATE = REGISTRY.register("blood_copper_upgrade_smithing_template", () -> new TooltipItem(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON), "mountains_poem:blood_copper_upgrade_smithing_template_dscr", "", "item.mountains_poem.under_armor_trim.base_slot_description", "item.mountains_poem.blood_copper_upgrade.applies_to", "item.mountains_poem.under_armor_trim.upgrade_description", "item.mountains_poem.blood_copper_upgrade.ingredients"));
    public static final RegistryObject<Item> BLOOD_COPPER_DAGGER_AXE = REGISTRY.register("blood_copper_dagger_axe", BloodCopperDaggerAxeItem::new);
    public static final RegistryObject<Item> WOODEN_RING_HEAD_KNIFE = REGISTRY.register("wooden_ring_head_knife", WoodenRingHeadKnifeItem::new);
    public static final RegistryObject<Item> STONE_RING_HEAD_KNIFE = REGISTRY.register("stone_ring_head_knife", StoneRingHeadKnifeItem::new);
    public static final RegistryObject<Item> GOLDEN_RING_HEAD_KNIFE = REGISTRY.register("golden_ring_head_knife", GoldenRingHeadKnifeItem::new);
    public static final RegistryObject<Item> DIAMOND_RING_HEAD_KNIFE = REGISTRY.register("diamond_ring_head_knife", DiamondRingHeadKnifeItem::new);
    public static final RegistryObject<Item> NETHERITE_RING_HEAD_KNIFE = REGISTRY.register("netherite_ring_head_knife", NetheriteRingHeadKnifeItem::new);
    public static final RegistryObject<Item> BLOOD_COPPER_RING_HEAD_KNIFE = REGISTRY.register("blood_copper_ring_head_knife", BloodCopperRingHeadKnifeItem::new);
    public static final RegistryObject<Item> UNDER_IRON_RING_HEAD_KNIFE = REGISTRY.register("under_iron_ring_head_knife", UnderIronRingHeadKnifeItem::new);
    public static final RegistryObject<Item> IRON_RING_HEAD_KNIFE = REGISTRY.register("iron_ring_head_knife", IronRingHeadKnifeItem::new);
    public static final RegistryObject<Item> STONE_SHAPING_CHISEL = REGISTRY.register("stone_shaping_chisel", StoneShapingChiselItem::new);
    public static final RegistryObject<Item> IRON_SHAPING_CHISEL = REGISTRY.register("iron_shaping_chisel", IronShapingChiselItem::new);
    public static final RegistryObject<Item> GOLDEN_SHAPING_CHISEL = REGISTRY.register("golden_shaping_chisel", GoldenShapingChiselItem::new);
    public static final RegistryObject<Item> DIAMOND_SHAPING_CHISEL = REGISTRY.register("diamond_shaping_chisel", DiamondShapingChiselItem::new);
    public static final RegistryObject<Item> NETHERITE_SHAPING_CHISEL = REGISTRY.register("netherite_shaping_chisel", NetheriteShapingChiselItem::new);
    public static final RegistryObject<Item> SPOOKY_BRONZE_DEVOURER_STATUE_PIECE = REGISTRY.register("spooky_bronze_devourer_statue_piece", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final Supplier<BronzeDevourerPieceItem> BRONZE_DEVOURER_PIECE_HELMET = REGISTRY.register("bronze_devourer_piece_helmet", () -> new BronzeDevourerPieceItem(ArmorItem.Type.HELMET, new Item.Properties()));
    public static final Supplier<BronzeDevourerPieceItem> BRONZE_DEVOURER_PIECE_CHESTPLATE = REGISTRY.register("bronze_devourer_piece_chestplate", () -> new BronzeDevourerPieceItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> WOODEN_FRAME = REGISTRY.register("wooden_frame", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> BAMBOO_FRAME = REGISTRY.register("bamboo_frame", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> YELLOW_CLOTH = REGISTRY.register("yellow_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> GRAY_CLOTH = REGISTRY.register("gray_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> PURPLE_CLOTH = REGISTRY.register("purple_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> PINK_CLOTH = REGISTRY.register("pink_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> BLUE_CLOTH = REGISTRY.register("blue_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> BLACK_CLOTH = REGISTRY.register("black_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> CYAN_CLOTH = REGISTRY.register("cyan_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> BROWN_CLOTH = REGISTRY.register("brown_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> GREEN_CLOTH = REGISTRY.register("green_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> LIGHT_BLUE_CLOTH = REGISTRY.register("light_blue_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> LIME_CLOTH = REGISTRY.register("lime_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> MAGENTA_CLOTH = REGISTRY.register("magenta_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> LIGHT_GRAY_CLOTH = REGISTRY.register("light_gray_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> ORANGE_CLOTH = REGISTRY.register("orange_cloth", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> SOAKED_PLANTS_BUCKET = REGISTRY.register("soaked_plants_bucket", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> PAPER_PULP_BUCKET = REGISTRY.register("paper_pulp_bucket", PaperPulpBucketItem::new);
    public static final RegistryObject<Item> BAMBOO_MESH = REGISTRY.register("bamboo_mesh", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> WOODEN_MESH = REGISTRY.register("wooden_mesh", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> BAMBOO_MESH_WITH_PAPER_PULP = REGISTRY.register("bamboo_mesh_with_paper_pulp", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> WOODEN_MESH_WITH_PAPER_PULP = REGISTRY.register("wooden_mesh_with_paper_pulp", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> COARSE_SALT = REGISTRY.register("coarse_salt", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(1).saturationMod(0.5f).alwaysEat().build())));
    public static final RegistryObject<Item> SALT = REGISTRY.register("salt", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(2).saturationMod(0.6f).alwaysEat().build())));
    public static final RegistryObject<Item> AO_YIN_FUR = REGISTRY.register("ao_yin_fur", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));
    public static final RegistryObject<Item> WHITE_APE_CURVED_NAILS = REGISTRY.register("white_ape_curved_nails", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)));

    public static final RegistryObject<Item> WHITE_APE_CLIMBING_HOOK = REGISTRY.register("white_ape_climbing_hook", WhiteApeClimbingHookItem::new);

    public static final RegistryObject<Item> BLOOD_COPPER_AXE = REGISTRY.register("blood_copper_axe", BLOOD_COPPER_AXE::new);
    public static final RegistryObject<Item> BLOOD_COPPER_HOE = REGISTRY.register("blood_copper_hoe", BLOOD_COPPER_HOE::new);
    public static final RegistryObject<Item> BLOOD_COPPER_PICKAXE = REGISTRY.register("blood_copper_pickaxe", BLOOD_COPPER_PICKAXE::new);
    public static final RegistryObject<Item> BLOOD_COPPER_SHOVEL = REGISTRY.register("blood_copper_shovel", BLOOD_COPPER_SHOVEL::new);

    public static final Supplier<BambooGreenNineTailedFoxHanfuItem> BAMBOO_GREEN_NINE_TAILED_FOX_HANFU_HELMET = REGISTRY.register("bamboo_green_nine_tailed_fox_hanfu_helmet", () -> new BambooGreenNineTailedFoxHanfuItem(ArmorItem.Type.HELMET, new Item.Properties()));
    public static final Supplier<BambooGreenNineTailedFoxHanfuItem> BAMBOO_GREEN_NINE_TAILED_FOX_HANFU_CHESTPLATE = REGISTRY.register("bamboo_green_nine_tailed_fox_hanfu_chestplate", () -> new BambooGreenNineTailedFoxHanfuItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final Supplier<BambooGreenNineTailedFoxHanfuItem> BAMBOO_GREEN_NINE_TAILED_FOX_HANFU_LEGGINGS = REGISTRY.register("bamboo_green_nine_tailed_fox_hanfu_leggings", () -> new BambooGreenNineTailedFoxHanfuItem(ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final Supplier<MugwortGreenNineTailedFoxHanfuItem> MUGWORT_GREEN_NINE_TAILED_FOX_HANFU_HELMET = REGISTRY.register("mugwort_green_nine_tailed_fox_hanfu_helmet", () -> new MugwortGreenNineTailedFoxHanfuItem(ArmorItem.Type.HELMET, new Item.Properties()));
    public static final Supplier<MugwortGreenNineTailedFoxHanfuItem> MUGWORT_GREEN_NINE_TAILED_FOX_HANFU_CHESTPLATE = REGISTRY.register("mugwort_green_nine_tailed_fox_hanfu_chestplate", () -> new MugwortGreenNineTailedFoxHanfuItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final Supplier<MugwortGreenNineTailedFoxHanfuItem> MUGWORT_GREEN_NINE_TAILED_FOX_HANFU_LEGGINGS = REGISTRY.register("mugwort_green_nine_tailed_fox_hanfu_leggings", () -> new MugwortGreenNineTailedFoxHanfuItem(ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final Supplier<PeachRedNineTailedFoxHanfuItem> PEACH_RED_NINE_TAILED_FOX_HANFU_HELMET = REGISTRY.register("peach_red_nine_tailed_fox_hanfu_helmet", () -> new PeachRedNineTailedFoxHanfuItem(ArmorItem.Type.HELMET, new Item.Properties()));
    public static final Supplier<PeachRedNineTailedFoxHanfuItem> PEACH_RED_NINE_TAILED_FOX_HANFU_CHESTPLATE = REGISTRY.register("peach_red_nine_tailed_fox_hanfu_chestplate", () -> new PeachRedNineTailedFoxHanfuItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final Supplier<PeachRedNineTailedFoxHanfuItem> PEACH_RED_NINE_TAILED_FOX_HANFU_LEGGINGS = REGISTRY.register("peach_red_nine_tailed_fox_hanfu_leggings", () -> new PeachRedNineTailedFoxHanfuItem(ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final Supplier<JunBlackNineTailedFoxHanfuItem> JUN_BLACK_NINE_TAILED_FOX_HANFU_HELMET = REGISTRY.register("jun_black_nine_tailed_fox_hanfu_helmet", () -> new JunBlackNineTailedFoxHanfuItem(ArmorItem.Type.HELMET, new Item.Properties()));
    public static final Supplier<JunBlackNineTailedFoxHanfuItem> JUN_BLACK_NINE_TAILED_FOX_HANFU_CHESTPLATE = REGISTRY.register("jun_black_nine_tailed_fox_hanfu_chestplate", () -> new JunBlackNineTailedFoxHanfuItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final Supplier<JunBlackNineTailedFoxHanfuItem> JUN_BLACK_NINE_TAILED_FOX_HANFU_LEGGINGS = REGISTRY.register("jun_black_nine_tailed_fox_hanfu_leggings", () -> new JunBlackNineTailedFoxHanfuItem(ArmorItem.Type.LEGGINGS, new Item.Properties()));
}

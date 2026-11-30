package com.xiris.mountainspoem.registry;

import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.BasicItemListing;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MPTrades {
    @SubscribeEvent
    public static void registerTrades(VillagerTradesEvent event) {
        if (event.getType() == MPVillagerProfessions.COPPER_SMITH.get()) {
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.RAW_COPPER, 16),

                    new ItemStack(Items.EMERALD, 17), 10, 10, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.COPPER_INGOT, 7),

                    new ItemStack(Items.EMERALD, 14), 10, 10, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.BLOODCOPPER.get(), 8),

                    new ItemStack(Items.EMERALD, 14), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.COPPER_JUE.get(), 16),

                    new ItemStack(Items.EMERALD, 54), 10, 10, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 8),

                    new ItemStack(MPItems.WROUGHT_PATTERN_ZUN.get(), 3), 10, 5, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 8),

                    new ItemStack(MPItems.WROUGHT_PATTERN_JUE.get(), 3), 10, 5, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 8),

                    new ItemStack(MPItems.WROUGHT_PATTERN_SMALL_DING.get(), 3), 10, 5, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(MPBlocks.COPPER_ZUN_BOTTLE.get(), 3),

                    new ItemStack(Items.EMERALD, 32), 10, 5, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(MPBlocks.COPPER_ZUN_BOTTLE_BOYI.get(), 3),

                    new ItemStack(Items.EMERALD, 32), 10, 5, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(MPBlocks.COPPER_ZUN_BOTTLE_CHANGFU.get()),

                    new ItemStack(Items.EMERALD, 32), 10, 5, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(MPBlocks.COPPER_SMALL_DING.get(), 3),

                    new ItemStack(Items.EMERALD, 32), 10, 5, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(MPBlocks.COPPER_GUI.get(), 8),

                    new ItemStack(Items.EMERALD, 16), 10, 5, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 18),

                    new ItemStack(MPItems.WROUGHT_PATTERN_DOU.get(), 3), 10, 5, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 18),

                    new ItemStack(MPItems.WROUGHT_PATTERN_GUI.get(), 3), 10, 5, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 8),

                    new ItemStack(MPItems.BLOOD_COPPER_UPGRADE_SMITHING_TEMPLATE.get(), 3), 10, 5, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.BLOOD_COPPER_INGOT.get(), 14),

                    new ItemStack(Items.EMERALD, 46), 10, 10, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPBlocks.COPPER_DOU.get()),

                    new ItemStack(Items.EMERALD, 18), 10, 10, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.BLOOD_COPPER_SWORD.get()),

                    new ItemStack(Items.EMERALD, 16), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 32),

                    new ItemStack(MPItems.BLOODCOPPERPLATE.get(), 8), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.WROUGHT_PATTERN_DAGGER_AXE.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.WROUGHT_PATTERN_YUE.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.BOYI_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 5, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.CHANGFU_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.PIGLIN_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.CHICKEN_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.LEI_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.LONG_CHI_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 15, 0.05f));
            event.getTrades().get(5).add(new BasicItemListing(new ItemStack(MPItems.ZHENG_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 15, 0.05f));
            event.getTrades().get(5).add(new BasicItemListing(new ItemStack(MPItems.ENDER_DRAGON_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 15, 0.05f));
            event.getTrades().get(5).add(new BasicItemListing(new ItemStack(MPItems.SOUTH_MOUNTAINS_GOD_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 15, 0.05f));
            event.getTrades().get(5).add(new BasicItemListing(new ItemStack(MPItems.ZHI_TOTEM_SCROLLS.get()),

                    new ItemStack(Items.EMERALD, 15), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.BLOOD_COPPER_WATER_HORSE_ARMOR.get()),

                    new ItemStack(Items.EMERALD, 13), 10, 15, 0.05f));
        }
        if (event.getType() == MPVillagerProfessions.HUAXIA_SORCERER.get()) {
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.XUAN_SHELLS.get(), 15),

                    new ItemStack(Items.EMERALD, 36), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.WATER_HORSE_MANE.get(), 8),

                    new ItemStack(Items.EMERALD, 53), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.LEI_MANE.get(), 16),

                    new ItemStack(Items.EMERALD, 27), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD, 54),

                    new ItemStack(MPItems.WISDOM_XUAN_SHELLS.get(), 3), 10, 25, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD, 48),

                    new ItemStack(MPItems.IMMORTALITY_XUAN_SHELLS.get(), 3), 10, 25, 0.05f));
            event.getTrades().get(2)
                    .add(new BasicItemListing(new ItemStack(MPItems.GREENJADE.get(), 64), new ItemStack(MPItems.GREENJADE.get(), 32), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(MPItems.GREENJADE.get(), 25),

                    new ItemStack(MPItems.ETERNAL_HEART.get(), 2), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

                    new ItemStack(MPItems.RED_RU_FISH.get(), 16), 10, 15, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.ZHENG_SALIVA.get()),

                    new ItemStack(Items.EMERALD, 17), 10, 15, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.HUN_MEAT.get(), 32),

                    new ItemStack(Items.EMERALD, 38), 10, 15, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.XUN_LEAVES_BERRIES.get(), 16),

                    new ItemStack(Items.EMERALD, 27), 10, 25, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.GU_EAGLE_FEATHER.get(), 9),

                    new ItemStack(Items.EMERALD, 34), 10, 25, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 11),

                    new ItemStack(MPItems.CHIVALROUS_XUAN_SHELLS.get(), 7), 10, 25, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 14),

                    new ItemStack(MPItems.HARVEST_XUAN_SHELLS.get(), 7), 10, 25, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 17),

                    new ItemStack(MPItems.VITALITY_XUAN_SHELLS.get(), 7), 10, 25, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 16),

                    new ItemStack(MPItems.RAIN_XUAN_SHELLS.get(), 7), 10, 25, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 11),

                    new ItemStack(MPItems.THRONE_XUAN_SHELLS.get(), 7), 10, 25, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.THE_SOUTHERN_MOUNTAIN_JADE_PENDANT.get(), 5),

                    new ItemStack(MPItems.WHITEJADE.get(), 19), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

                    new ItemStack(MPBlocks.ZHUYU_GRASS.get(), 7), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD, 7),

                    new ItemStack(MPItems.WHITE_FOX_MEAT.get(), 12), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.JADEPIECE.get(), 8),

                    new ItemStack(MPItems.LUSHU_LEATHER.get(), 6), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.JADEPIECE.get(), 16),

                    new ItemStack(MPBlocks.JIANMEIBAMBOO.get(), 16), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 15),

                    new ItemStack(MPItems.XIAN_GOAT_FAT.get(), 17), 10, 15, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 14),

                    new ItemStack(MPItems.ZHENG_SALIVA.get(), 4), 10, 15, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 24),

                    new ItemStack(MPBlocks.DUHENG_FLOWER.get()), 10, 15, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 9),

                    new ItemStack(MPItems.QING_GENG_MEAT.get(), 32), 10, 15, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 24), new ItemStack(MPItems.JADETABLET.get()), new ItemStack(Blocks.SKELETON_SKULL, 3), 10, 15, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 19), new ItemStack(MPItems.JADETABLET.get()), new ItemStack(Items.ZOMBIE_HEAD, 3), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 21), new ItemStack(MPItems.JADETABLET.get()), new ItemStack(Items.CREEPER_HEAD, 3), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 32), new ItemStack(MPItems.JADETABLET.get()), new ItemStack(Blocks.PIGLIN_HEAD, 3), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 44), new ItemStack(MPItems.JADETABLET.get()), new ItemStack(Blocks.ZOMBIE_HEAD, 3), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.SCINTILLATION_ENGRAVED_XUAN_SHELLS.get(), 3), 10, 13, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.GANLIN_ENGRAVED_XUAN_SHELLS.get(), 3), 10, 13, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.DAZZLING_STAR_ENGRAVED_XUAN_SHELLS.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.RUST_ENGRAVED_XUAN_SHELLS.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.SCARLET_TWILIGHT_ENGRAVED_XUAN_SHELLS.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.DUSTY_SOIL_ENGRAVED_XUAN_SHELLS.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.JUFU_HUMERUS.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.ENGRAVED_XUAN_SHELLS_CHANGFU.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.ENGRAVED_XUAN_SHELLS_BOYI.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.HEALTH_XUAN_SHELLS.get(), 3), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.HUNT_XUAN_SHELLS.get(), 3), 10, 15, 0.11f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.SAILING_XUAN_SHELLS.get(), 3), 10, 15, 0.09f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 32),

                    new ItemStack(MPItems.SCARLET_THORN.get(), 8), 10, 15, 0.05f));
        }
        if (event.getType() == MPVillagerProfessions.JADE_MASON.get()) {
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 16),

                    new ItemStack(Items.EMERALD, 42), 10, 5, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.GREENJADE.get(), 16),

                    new ItemStack(Items.EMERALD, 30), 10, 5, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.ALGAE_JADE.get(), 16),

                    new ItemStack(Items.EMERALD, 24), 10, 5, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.INFERIOR_JADE.get(), 16),

                    new ItemStack(Items.EMERALD, 16), 10, 5, 0.05f));
        }
        if (event.getType() == MPVillagerProfessions.JADE_MASON.get()) {
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.JADETABLET.get()), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.JADE_PASTE.get()), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.JADE_PASTE_BUCKET.get()), 10, 15, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.MP_JADE_RING.get(), 32), 10, 5, 0.05f));
            event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.JADEPIECE.get()), 10, 5, 0.05f));
        }
        if (event.getType() == MPVillagerProfessions.JADE_MASON.get()) {
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 18),

                    new ItemStack(MPItems.THE_SOUTHERN_MOUNTAIN_JADE_PENDANT.get(), 6), 10, 5, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 18),

                    new ItemStack(MPItems.THE_SECOND_SOUTHERN_MOUNTAIN_JADE_PENDANT.get(), 6), 10, 5, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 18),

                    new ItemStack(MPItems.THE_NINTH_CENTRAL_MOUNTAIN_JADE_PENDANT.get(), 6), 10, 5, 0.05f));
        }
        if (event.getType() == MPVillagerProfessions.JADE_MASON.get()) {
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(MPItems.WHITEJADE.get(), 8),

                    new ItemStack(MPItems.GREENJADE.get(), 14), 10, 5, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.GREENJADE.get(), 14),

                    new ItemStack(MPItems.ALGAE_JADE.get(), 32), 10, 5, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.ALGAE_JADE.get(), 8),

                    new ItemStack(MPItems.JADEPIECE.get(), 32), 10, 5, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD, 24),

                    new ItemStack(MPItems.TOKEN.get(), 32), 10, 5, 0.05f));
        }
        if (event.getType() == MPVillagerProfessions.JADE_MASON.get()) {
            event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16), new ItemStack(MPBlocks.UNDER_ROCK_BRICKS.get(), 6), new ItemStack(MPBlocks.JADE_CARVER.get(), 3), 10, 5, 0.05f));
            event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 11),

                    new ItemStack(MPItems.JINYU_JADE.get(), 8), 10, 5, 0.05f));
            event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 14),

                    new ItemStack(MPBlocks.JADE_CONG.get(), 3), 10, 5, 0.05f));
            event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 32),

                    new ItemStack(MPBlocks.ALGAE_JADE_BLOCK.get(), 8), 10, 5, 0.05f));
        }
        if (event.getType() == VillagerProfession.FARMER) {
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.GREEN_ONION.get(), 28), 10, 5, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.GINGER.get(), 28), 10, 5, 0.05f));
            event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.GARLIC.get(), 28), 10, 5, 0.05f));
        }
        if (event.getType() == VillagerProfession.BUTCHER) {
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.LEI_MEAT.get(), 8),

                    new ItemStack(Items.EMERALD, 11), 10, 8, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.BOYI_LEG.get(), 8),

                    new ItemStack(Items.EMERALD, 21), 10, 8, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.WHITE_FOX_MEAT.get(), 8),

                    new ItemStack(Items.EMERALD, 21), 10, 8, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.WHITE_APE_MEAT.get(), 7),

                    new ItemStack(Items.EMERALD, 13), 10, 8, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.HUN_MEAT.get(), 7),

                    new ItemStack(Items.EMERALD, 13), 10, 8, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.QING_GENG_MEAT.get(), 7),

                    new ItemStack(Items.EMERALD, 13), 10, 8, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.LEI_MEAT_SAUCE.get()),

                    new ItemStack(Items.EMERALD, 34), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.BOYI_MEAT_SAUCE.get()),

                    new ItemStack(Items.EMERALD, 34), 10, 15, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.LONG_CHI_MEAT.get(), 8),

                    new ItemStack(Items.EMERALD, 11), 10, 8, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.CHANGFU_CHICKEN.get(), 8),

                    new ItemStack(Items.EMERALD, 11), 10, 8, 0.05f));
            event.getTrades().get(1).add(new BasicItemListing(new ItemStack(MPItems.CHANGFU_CHICKEN_SAUCE.get()),

                    new ItemStack(Items.EMERALD, 34), 10, 15, 0.05f));
        }
        if (event.getType() == VillagerProfession.BUTCHER) {
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.BOWL), new ItemStack(Items.EMERALD, 32), new ItemStack(MPItems.ZHUYU_AND_ONION_SOUP.get()), 10, 15, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

                    new ItemStack(MPItems.LEI_MEAT_SAUCE.get()), 10, 5, 0.05f));
            event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 14),

                    new ItemStack(MPItems.BOYI_MEAT_SAUCE.get()), 10, 5, 0.05f));
        }
    }
}

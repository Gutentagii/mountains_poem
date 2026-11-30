package com.xiris.mountainspoem.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Armor trim smithing template. Replaces the four templates, which only differed by their
 * description key and the recipe they unlock.
 */
public class ArmorTrimTemplateItem extends Item {
    private final String descriptionKey;
    private final String recipeName;

    public ArmorTrimTemplateItem(String descriptionKey, String recipeName) {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
        this.descriptionKey = descriptionKey;
        this.recipeName = recipeName;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemstack, Level world, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);
        list.add(Component.translatable(this.descriptionKey));
        list.add(Component.literal(""));
        list.add(Component.translatable("item.mountains_poem.under_armor_trim.base_slot_description"));
        list.add(Component.translatable("item.mountains_poem.under_armor_trim.applies_to"));
        list.add(Component.translatable("item.mountains_poem.under_armor_trim.upgrade_description"));
        list.add(Component.translatable("item.mountains_poem.under_armor_trim.ingredients"));
    }
}

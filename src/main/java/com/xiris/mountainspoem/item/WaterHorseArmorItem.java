package com.xiris.mountainspoem.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

/**
 * Water horse armor. Replaces the five material variants, which only differed by their
 * enchantment value and all unlock the same recipes.
 */
public class WaterHorseArmorItem extends Item {
    private final int enchantmentValue;

    public WaterHorseArmorItem(int enchantmentValue) {
        super(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
        this.enchantmentValue = enchantmentValue;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }
}

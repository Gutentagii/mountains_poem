package com.xiris.mountainspoem.enchantment;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import org.jetbrains.annotations.NotNull;

public class TightEnchantment extends Enchantment {
    public TightEnchantment(EquipmentSlot... slots) {
        super(Rarity.UNCOMMON, EnchantmentCategory.ARMOR_CHEST, slots);
    }

    @Override
    public int getDamageProtection(int level, @NotNull DamageSource source) {
        return level;
    }
}

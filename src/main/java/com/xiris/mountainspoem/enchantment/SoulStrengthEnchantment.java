package com.xiris.mountainspoem.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraftforge.common.Tags;
import org.jetbrains.annotations.NotNull;

public class SoulStrengthEnchantment extends Enchantment {
    public SoulStrengthEnchantment(EquipmentSlot... slots) {
        super(Rarity.RARE, EnchantmentCategory.ARMOR_FEET, slots);
    }

    @Override
    public boolean canApplyAtEnchantingTable(@NotNull ItemStack stack) {
        return stack.is(Tags.Items.ARMORS_BOOTS);
    }

    @Override
    public boolean isTreasureOnly() {
        return true;
    }
}

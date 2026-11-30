package com.xiris.mountainspoem.enchantment;

import com.xiris.mountainspoem.registry.MPItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantments;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class RockAttachedEnchantment extends Enchantment {
    public RockAttachedEnchantment(EquipmentSlot... slots) {
        super(Rarity.COMMON, EnchantmentCategory.WEAPON, slots);
    }

    @Override
    protected boolean checkCompatibility(@NotNull Enchantment enchantment) {
        return this != enchantment && !Objects.equals(Enchantments.FIRE_ASPECT, enchantment);
    }

    @Override
    public boolean canApplyAtEnchantingTable(@NotNull ItemStack stack) {
        return !stack.is(MPItems.JUFU_HUMERUS_GLAIVE.get());
    }
}

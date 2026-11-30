package com.xiris.mountainspoem.item.tool;

import com.xiris.mountainspoem.registry.MountainsPoemModItems;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;

public class TeethGraverItem extends AxeItem {
    public TeethGraverItem() {
        super(new Tier() {
            @Override
            public int getUses() {
                return 20;
            }

            @Override
            public float getSpeed() {
                return 4.5f;
            }

            @Override
            public float getAttackDamageBonus() {
                return 1f;
            }

            @Override
            public int getLevel() {
                return 1;
            }

            @Override
            public int getEnchantmentValue() {
                return 3;
            }

            @Override
            public Ingredient getRepairIngredient() {
                return Ingredient.of(new ItemStack(MountainsPoemModItems.LEI_TEETH.get()));
            }
        }, 1, -2.5f, new Item.Properties());
    }

    @Override
    public boolean hasCraftingRemainingItem(ItemStack stack) {
        return true;
    }

    @Override
    public ItemStack getCraftingRemainingItem(ItemStack itemstack) {
        ItemStack retval = new ItemStack(this);
        retval.setDamageValue(itemstack.getDamageValue() + 1);
        if (retval.getDamageValue() >= retval.getMaxDamage()) {
            return ItemStack.EMPTY;
        }
        return retval;
    }

    @Override
    public boolean isRepairable(ItemStack itemstack) {
        return false;
    }
}

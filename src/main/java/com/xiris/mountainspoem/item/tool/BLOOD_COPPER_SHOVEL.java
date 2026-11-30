package com.xiris.mountainspoem.item.tool;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

public class BLOOD_COPPER_SHOVEL extends ShovelItem {
    public BLOOD_COPPER_SHOVEL() {
        super(new Tier() {
            @Override
            public int getUses() {
                return 3044;
            }

            @Override
            public float getSpeed() {
                return 10f;
            }

            @Override
            public float getAttackDamageBonus() {
                return 9f;
            }

            @Override
            public int getLevel() {
                return 5;
            }

            @Override
            public int getEnchantmentValue() {
                return 20;
            }

            @Override
            public @NotNull Ingredient getRepairIngredient() {
                return Ingredient.of();
            }
        }, 1, -2.8f, new Item.Properties());
    }
}
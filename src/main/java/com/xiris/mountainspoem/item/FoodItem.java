package com.xiris.mountainspoem.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class FoodItem extends Item {
    private final int useDuration;

    public FoodItem(Item.Properties properties, int useDuration) {
        super(properties);
        this.useDuration = useDuration;
    }

    @Override
    public int getUseDuration(@NotNull ItemStack itemstack) {
        return this.useDuration;
    }
}

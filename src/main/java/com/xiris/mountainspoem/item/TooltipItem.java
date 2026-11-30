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
 * Item whose only behaviour is a description line.
 * Replaces the totem scroll and engraved xuan shell classes, which differed
 * only by their stack size and translation key.
 */
public class TooltipItem extends Item {
    private final String tooltipKey;

    public TooltipItem(int stacksTo, String tooltipKey) {
        super(new Item.Properties().stacksTo(stacksTo).rarity(Rarity.COMMON));
        this.tooltipKey = tooltipKey;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemstack, Level world, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);
        list.add(Component.translatable(this.tooltipKey));
    }
}

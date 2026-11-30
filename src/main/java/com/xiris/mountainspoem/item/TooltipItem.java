package com.xiris.mountainspoem.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Item whose only behaviour is its description lines. Replaces the totem scroll,
 * engraved xuan shell, wrought pattern, jade pendant, smithing template and mooncake
 * classes, which only differed by their properties and translation keys.
 */
public class TooltipItem extends Item {
    private final String[] tooltipKeys;

    public TooltipItem(Item.Properties properties, String... tooltipKeys) {
        super(properties);
        this.tooltipKeys = tooltipKeys;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemstack, Level world, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);
        for (String key : this.tooltipKeys) {
            list.add(key.isEmpty() ? Component.literal("") : Component.translatable(key));
        }
    }
}

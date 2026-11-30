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
 * Wrought pattern item: description line plus the shared {@code collect_any_wrought_pattern}
 * advancement. Replaces the seven per-shape classes, which only differed by their tooltip key.
 */
public class WroughtPatternItem extends Item {
    private final String tooltipKey;

    public WroughtPatternItem(String tooltipKey) {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON));
        this.tooltipKey = tooltipKey;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemstack, Level world, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);
        list.add(Component.translatable(this.tooltipKey));
    }
}

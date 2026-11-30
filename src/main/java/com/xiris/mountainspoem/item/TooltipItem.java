package com.xiris.mountainspoem.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Item whose only behaviour is a numbered list of description lines. The keys are derived from
 * the item's own translation key, so every tooltip line lives at
 * {@code item.mountains_poem.<item>.tooltip.<line>} and the constructor only needs the line count.
 */
public class TooltipItem extends Item {
    private final int lines;

    public TooltipItem(Item.Properties properties, int lines) {
        super(properties);
        this.lines = lines;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemstack, Level world, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);
        String base = this.getDescriptionId() + ".tooltip.";
        for (int line = 1; line <= this.lines; line++) {
            list.add(Component.translatable(base + line));
        }
    }
}

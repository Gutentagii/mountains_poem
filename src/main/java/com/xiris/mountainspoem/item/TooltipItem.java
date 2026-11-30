package com.xiris.mountainspoem.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Item whose only behaviour is a numbered list of description lines. By default the keys are
 * derived from the item's own translation key, so a tooltip line lives at
 * {@code item.mountains_poem.<item>.tooltip.<line>}. Items that share their description - the
 * baked and unbaked mooncakes - pass an explicit key base so both variants read the same lines.
 */
public class TooltipItem extends Item {
    private final String keyBase;
    private final int lines;

    public TooltipItem(Item.Properties properties, int lines) {
        this(properties, null, lines);
    }

    public TooltipItem(Item.Properties properties, String keyBase, int lines) {
        super(properties);
        this.keyBase = keyBase;
        this.lines = lines;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemstack, Level world, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);
        String base = (this.keyBase == null ? this.getDescriptionId() : this.keyBase) + ".tooltip.";
        for (int line = 1; line <= this.lines; line++) {
            list.add(Component.translatable(base + line));
        }
    }
}

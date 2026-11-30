package com.xiris.mountainspoem.registry;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public final class MPFuels {
    @SubscribeEvent
    public static void furnaceFuelBurnTimeEvent(FurnaceFuelBurnTimeEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.is(MPBlocks.YAN_STAIRS.get().asItem())) event.setBurnTime(800);
        else if (stack.is(MPBlocks.YAN_SLAB.get().asItem())) event.setBurnTime(800);
        else if (stack.is(MPBlocks.STRIPPED_YAN_LOG.get().asItem())) event.setBurnTime(1000);
        else if (stack.is(MPBlocks.YAN_FENCE.get().asItem())) event.setBurnTime(800);
        else if (stack.is(MPBlocks.SHATANG_PRESSURE_PLATE.get().asItem())) event.setBurnTime(800);
        else if (stack.is(MPBlocks.SHATANG_STAIRS.get().asItem())) event.setBurnTime(800);
        else if (stack.is(MPBlocks.SHATANG_SLAB.get().asItem())) event.setBurnTime(800);
        else if (stack.is(MPBlocks.SHATANG_FENCE.get().asItem())) event.setBurnTime(800);
        else if (stack.is(MPBlocks.SHATANG_FENCE_GATE.get().asItem())) event.setBurnTime(800);
        else if (stack.is(MPBlocks.SHATANG_BUTTON.get().asItem())) event.setBurnTime(800);
        else if (stack.is(MPBlocks.GUI_BASKET.get().asItem())) event.setBurnTime(400);
    }
}

package com.xiris.mountainspoem.event.handler;

import com.xiris.mountainspoem.render.animation.ArmorAnimationFactory;
import com.xiris.mountainspoem.render.animation.ItemAnimationFactory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(Dist.CLIENT)
public final class ClientEvents {
    private ClientEvents() {
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) ItemAnimationFactory.animatedItems(event.player);
        if (event.phase == TickEvent.Phase.END) ArmorAnimationFactory.animatedArmors(event.player);
    }
}

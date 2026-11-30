package com.xiris.mountainspoem.util;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.concurrent.CopyOnWriteArrayList;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class Timeout {
    private static final CopyOnWriteArrayList<Timeout> TIMEOUTS = new CopyOnWriteArrayList<>();
    private final int waitTicks;
    private final int maxTimes;
    private final Runnable callback;
    private final Runnable finalize;
    public boolean shouldRemove = false;
    private int ticks = 0;
    private int currentTimes = 0;

    private Timeout(int waitTicks, int maxTimes, Runnable callback, Runnable finalize) {
        this.waitTicks = waitTicks;
        this.maxTimes = maxTimes;
        this.callback = callback;
        this.finalize = finalize;
    }

    public static void create(int waitTicks, Runnable callback) {
        create(waitTicks, 1, callback);
    }

    public static void create(int waitTicks, int maxTimes, Runnable callback) {
        create(waitTicks, maxTimes, callback, () -> {
        });
    }

    public static void create(int waitTicks, int maxTimes, Runnable callback, Runnable finalize) {
        if (maxTimes > 0) {
            TIMEOUTS.add(new Timeout(waitTicks, maxTimes, callback, finalize));
        }
    }

    @SubscribeEvent
    public static void runTimeout(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        MinecraftServer server = event.getServer();
        TIMEOUTS.forEach((x) -> x.tick(server));
        TIMEOUTS.removeAll(TIMEOUTS.stream().filter((timeout) -> timeout.shouldRemove).toList());
    }

    public void tick(MinecraftServer server) {
        ++this.ticks;
        if (this.ticks >= this.waitTicks) {
            this.ticks -= this.waitTicks;
            server.execute(this.callback);
            ++this.currentTimes;
            if (this.currentTimes >= this.maxTimes) {
                this.shouldRemove = true;
                this.finalize.run();
            }
        }

    }
}


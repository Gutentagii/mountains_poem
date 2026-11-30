package com.xiris.mountainspoem.registry;

import com.xiris.mountainspoem.MountainsPoem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class MPPotions {
    public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, MountainsPoem.MOD_ID);

    public static final Supplier<Potion> STRANGE_ODOR = REGISTRY.register("strange_odor", () -> new Potion(new MobEffectInstance(MPMobEffects.STRONG_ODOR.get(), 3600, 0, false, true)));
    public static final Supplier<Potion> EVIL_QI_RESISTANCE = REGISTRY.register("evil_qi_resistance", () -> new Potion(new MobEffectInstance(MPMobEffects.GU_RESISTANCE.get(), 3600, 0, false, true)));
}
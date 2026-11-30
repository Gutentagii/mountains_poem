package com.xiris.mountainspoem.effect;

import com.xiris.mountainspoem.registry.MPMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class CarbunclesResistanceMobEffect extends MobEffect {
    public CarbunclesResistanceMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -14817472);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if ((Entity) entity instanceof LivingEntity living)
            living.removeEffect(MPMobEffects.CARBUNCLES.get());
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

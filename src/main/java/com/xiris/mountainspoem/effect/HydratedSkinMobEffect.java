package com.xiris.mountainspoem.effect;

import com.xiris.mountainspoem.registry.MountainsPoemModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class HydratedSkinMobEffect extends MobEffect {
    public HydratedSkinMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -16737793);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if ((Entity) entity instanceof LivingEntity _entity)
            _entity.removeEffect(MountainsPoemModMobEffects.DERMATOSIS.get());
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

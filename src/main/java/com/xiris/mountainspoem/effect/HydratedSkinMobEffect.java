package com.xiris.mountainspoem.effect;

import com.xiris.mountainspoem.registry.MPMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class HydratedSkinMobEffect extends MobEffect {
    public HydratedSkinMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -16737793);
    }

    @Override
    public void applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
        if ((Entity) entity instanceof LivingEntity _entity)
            _entity.removeEffect(MPMobEffects.DERMATOSIS.get());
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

package com.xiris.mountainspoem.effect;

import com.xiris.mountainspoem.registry.MPMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class BoshiBlessingMobEffect extends MobEffect {
    public BoshiBlessingMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -6113090);
    }

    @Override
    public void applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
        if ((Entity) entity instanceof LivingEntity _entity)
            _entity.removeEffect(MPMobEffects.LOST_SOULS.get());
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

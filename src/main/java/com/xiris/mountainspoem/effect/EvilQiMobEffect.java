package com.xiris.mountainspoem.effect;

import com.xiris.mountainspoem.registry.MPMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class EvilQiMobEffect extends MobEffect {
    public EvilQiMobEffect() {
        super(MobEffectCategory.HARMFUL, -10408586);
    }

    @Override
    public void applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
        if ((Entity) entity instanceof LivingEntity _entity && !_entity.level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance(MPMobEffects.CRAZY.get(), 60, 0, false, false));
            _entity.addEffect(new MobEffectInstance(MPMobEffects.CHAOS.get(), 60, 0, false, false));
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

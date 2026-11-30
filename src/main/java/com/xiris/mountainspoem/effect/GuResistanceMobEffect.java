package com.xiris.mountainspoem.effect;

import com.xiris.mountainspoem.registry.MPMobEffects;
import com.xiris.mountainspoem.registry.tag.MPEntityTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import java.util.Comparator;
import java.util.List;

public class GuResistanceMobEffect extends MobEffect {
    public GuResistanceMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -1640);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        LevelAccessor world = entity.level();
        if ((Entity) entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MPMobEffects.CRAZY.get());
            _entity.removeEffect(MPMobEffects.CHAOS.get());
            _entity.removeEffect(MPMobEffects.EVIL_QI.get());
        }
        final Vec3 _center = new Vec3(entity.getX(), entity.getY(), entity.getZ());
        List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(8 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
        for (Entity entityiterator : _entfound)
            if (entityiterator.getType().is(MPEntityTypeTags.GHOST))
                if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
                    _entity.addEffect(new MobEffectInstance(MPMobEffects.CRAZY.get(), 60, 2));
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

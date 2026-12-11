package com.xiris.mountainspoem.item.tool;

import com.xiris.mountainspoem.registry.MPItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

public class BloodCopperYueItem extends AxeItem {
    public BloodCopperYueItem() {
        super(new Tier() {
            @Override
            public int getUses() {
                return 946;
            }

            @Override
            public float getSpeed() {
                return 6f;
            }

            @Override
            public float getAttackDamageBonus() {
                return 16f;
            }

            @Override
            public int getLevel() {
                return 4;
            }

            @Override
            public int getEnchantmentValue() {
                return 25;
            }

            @Override
            public @NotNull Ingredient getRepairIngredient() {
                return Ingredient.of(new ItemStack(MPItems.BLOODCOPPERPLATE.get()));
            }
        }, 1, -3.4f, new Item.Properties());
    }

    @Override
    public boolean hurtEnemy(@NotNull ItemStack itemstack, @NotNull LivingEntity entity, @NotNull LivingEntity sourceentity) {
        boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
        if ((Entity) entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
            if (Math.random() < 0.5) {
                _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 2));
                _entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 200, 2));
            }
        return retval;
    }
}

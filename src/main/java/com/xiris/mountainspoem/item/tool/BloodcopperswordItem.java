package com.xiris.mountainspoem.item.tool;

import com.xiris.mountainspoem.registry.MPItems;
import com.xiris.mountainspoem.registry.MPParticleTypes;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class BloodcopperswordItem extends SwordItem {
    public BloodcopperswordItem() {
        super(new Tier() {
            @Override
            public int getUses() {
                return 1200;
            }

            @Override
            public float getSpeed() {
                return 4f;
            }

            @Override
            public float getAttackDamageBonus() {
                return 8f;
            }

            @Override
            public int getLevel() {
                return 1;
            }

            @Override
            public int getEnchantmentValue() {
                return 16;
            }

            @Override
            public @NotNull Ingredient getRepairIngredient() {
                return Ingredient.of(new ItemStack(MPItems.BLOODCOPPERPLATE.get()));
            }
        }, 3, -3f, new Item.Properties().fireResistant());
    }

    private int ShakeTime = 0;

    private LivingEntity shakeT;

    @Override
    public boolean hurtEnemy(@NotNull ItemStack stack, LivingEntity target, @NotNull LivingEntity attacker) {
        if (!target.level().isClientSide() && attacker instanceof Player player) {
            Level world = target.level();
            RandomSource random = world.random;

            this.shakeT = target;
            if (world.isClientSide) {
                this.ShakeTime = Mth.nextInt(random, 30, 40);
            }

            for (int i = 0; i < 4; i++) {
                double x = target.getX() + (random.nextDouble() - 0.5) * 2.5D;
                double y = target.getY() + random.nextDouble() * 2.2D;
                double z = target.getZ() + (random.nextDouble() - 0.5) * 2.5D;
                world.addParticle(MPParticleTypes.SACRIFICE_H.get(), x, y, z, 0, 0.1, 0);
            }

            if (target instanceof Zombie || target instanceof Skeleton || target instanceof WitherSkeleton
                    || target instanceof ZombifiedPiglin || target instanceof Phantom) {
                target.setSecondsOnFire(15);
            }

            if (target instanceof Player targetPlayer) {
                targetPlayer.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 15 * 20, 0, false, true));
            }
        }

        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull Level world, @NotNull Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);

        if (this.ShakeTime > 0 && world.isClientSide() && entity instanceof Player player && this.shakeT != null) {
            RandomSource random = RandomSource.create();

            for (Player p : world.getEntitiesOfClass(Player.class, this.shakeT.getBoundingBox().inflate(10.0D))) {
                Vec3 eye = p.getEyePosition(1.0F);
                Vec3 look = p.getLookAngle();

                double ox = Mth.nextDouble(random, -0.4, 0.4);
                double oy = Mth.nextDouble(random, -0.4, 0.4);
                double oz = Mth.nextDouble(random, -0.4, 0.4);

                Vec3 targetPos = eye.add(look.scale(5.0D)).add(ox, oy, oz);
                p.lookAt(EntityAnchorArgument.Anchor.EYES, targetPos);
            }
            this.ShakeTime--;
        }
    }
}

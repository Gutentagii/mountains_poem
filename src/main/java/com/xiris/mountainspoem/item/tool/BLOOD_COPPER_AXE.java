package com.xiris.mountainspoem.item.tool;

import com.xiris.mountainspoem.registry.MPParticleTypes;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class BLOOD_COPPER_AXE extends AxeItem {
    public BLOOD_COPPER_AXE() {
        super(new Tier() {
            @Override
            public int getUses() {
                return 3044;
            }

            @Override
            public float getSpeed() {
                return 10f;
            }

            @Override
            public float getAttackDamageBonus() {
                return 9f;
            }

            @Override
            public int getLevel() {
                return 5;
            }

            @Override
            public int getEnchantmentValue() {
                return 20;
            }

            @Override
            public @NotNull Ingredient getRepairIngredient() {
                return Ingredient.of();
            }
        }, 1, -3f, new Item.Properties());
    }

    private int ShakeTime = 0;

    private LivingEntity shakeT;

    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull Level world, @NotNull Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);

        if (this.ShakeTime > 0 && world.isClientSide() && entity instanceof Player player) {
            RandomSource random = RandomSource.create();

            for (Player ignored : world.getEntitiesOfClass(Player.class, this.shakeT.getBoundingBox().inflate(10))) {
                Vec3 eyePos = player.getEyePosition(1.0F);
                Vec3 lookVec = player.getLookAngle();

                double offsetX = Mth.nextDouble(random, -0.4, 0.4);
                double offsetY = Mth.nextDouble(random, -0.4, 0.4);
                double offsetZ = Mth.nextDouble(random, -0.4, 0.4);

                Vec3 targetPos = eyePos.add(lookVec.scale(5.0D)).add(offsetX, offsetY, offsetZ);
                player.lookAt(EntityAnchorArgument.Anchor.EYES, targetPos);
            }

            this.ShakeTime--;
        }
    }

    @Override
    public boolean hurtEnemy(@NotNull ItemStack itemstack, @NotNull LivingEntity target, @NotNull LivingEntity attacker) {
        boolean retval = super.hurtEnemy(itemstack, target, attacker);

        if (retval && !target.level().isClientSide() && attacker instanceof Player player) {
            Level world = target.level();
            RandomSource random = RandomSource.create();

            if (world.isClientSide) {
                this.ShakeTime = Mth.nextInt(random, 30, 40);
            }

            for (int i = 0; i < 4; i++) {
                double x = target.getX() + (random.nextDouble() - 0.5) * 3.0D;
                double y = target.getY() + random.nextDouble() * 2.0D;
                double z = target.getZ() + (random.nextDouble() - 0.5) * 3.0D;
                world.addParticle(MPParticleTypes.SACRIFICE_P.get(), x, y, z, 2, 3, 2);
            }

            if (target instanceof Zombie
                    || target instanceof Skeleton
                    || target instanceof WitherSkeleton
                    || target instanceof ZombifiedPiglin
                    || target instanceof Phantom) {
                target.setSecondsOnFire(15);
            }
        }

        return retval;
    }
}
package com.xiris.mountainspoem.item.tool;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class BLOOD_COPPER_HOE extends HoeItem {
    public BLOOD_COPPER_HOE() {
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
                return 10f;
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
        }, 0, -3f, new Item.Properties());
    }

    @Override
    public boolean mineBlock(@NotNull ItemStack stack, Level world, @NotNull BlockState state, @NotNull BlockPos pos, @NotNull LivingEntity entity) {
        if (!world.isClientSide()) {
            if (state.is(Blocks.TORCHFLOWER)) {
                this.spawnSeeds(world, pos, Items.TORCHFLOWER_SEEDS);
            }

            if (state.is(Blocks.PITCHER_CROP) && state.getValue(CropBlock.AGE) == 4) {
                this.spawnSeeds(world, pos, Items.PITCHER_POD);
            }
        }

        return super.mineBlock(stack, world, state, pos, entity);
    }

    private void spawnSeeds(Level world, BlockPos pos, Item seed) {
        world.addFreshEntity(new ItemEntity(world,
                pos.getX() + 0.5, pos.getY() + 0.3, pos.getZ() + 0.5,
                new ItemStack(seed)));

        if (world.random.nextBoolean()) {
            world.addFreshEntity(new ItemEntity(world,
                    pos.getX() + 0.5, pos.getY() + 0.3, pos.getZ() + 0.5,
                    new ItemStack(seed)));
        }
    }
}
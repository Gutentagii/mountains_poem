package com.xiris.mountainspoem.item.block;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.registry.MPBlocks;
import com.xiris.mountainspoem.registry.MPEnchantments;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.NotNull;

public class SanguineGrassBlock extends FlowerBlock {
    public SanguineGrassBlock() {
        super(MobEffects.DARKNESS, 100, BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .sound(SoundType.GRASS)
                .strength(1f, 1f)
                .noCollission()
                .offsetType(BlockBehaviour.OffsetType.XZ)
                .pushReaction(PushReaction.DESTROY));
    }

    @Override
    public boolean mayPlaceOn(BlockState groundState, @NotNull BlockGetter worldIn, @NotNull BlockPos pos) {
        return groundState.is(MPBlocks.SANGUINE_SAND.get()) ||
                groundState.is(MPBlocks.UNDER_GRASS_BLOCK.get()) ||
                groundState.is(MPBlocks.UNDER_DIRT.get()) ||
                groundState.is(Blocks.NETHERRACK) ||
                groundState.is(Blocks.CRIMSON_NYLIUM) ||
                groundState.is(Blocks.WARPED_NYLIUM) ||
                groundState.is(MPBlocks.SANGUINE_SOIL.get());
    }

    @Override
    public boolean canSurvive(@NotNull BlockState blockstate, LevelReader worldIn, BlockPos pos) {
        BlockPos blockpos = pos.below();
        BlockState groundState = worldIn.getBlockState(blockpos);
        return this.mayPlaceOn(groundState, worldIn, blockpos);
    }

    @Override
    public void entityInside(@NotNull BlockState blockstate, @NotNull Level world, @NotNull BlockPos pos, @NotNull Entity entity) {
        super.entityInside(blockstate, world, pos, entity);
        if (entity instanceof LivingEntity living
                && EnchantmentHelper.getItemEnchantmentLevel(MPEnchantments.TIGHT.get(), living.getItemBySlot(EquipmentSlot.CHEST)) == 0
                && !entity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "under_thorns_crossable")))) {

            entity.hurt(new DamageSource(world.registryAccess()
                            .registryOrThrow(Registries.DAMAGE_TYPE)
                            .getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE,
                                    ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "sanguine_thorn_stung")))),
                    1);
        }
    }

    @Override
    public void stepOn(@NotNull Level world, @NotNull BlockPos pos, @NotNull BlockState blockstate, @NotNull Entity entity) {
        super.stepOn(world, pos, blockstate, entity);
        if (entity instanceof LivingEntity living
                && EnchantmentHelper.getItemEnchantmentLevel(MPEnchantments.TIGHT.get(), living.getItemBySlot(EquipmentSlot.CHEST)) == 0
                && !entity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "under_thorns_crossable")))) {

            entity.hurt(new DamageSource(world.registryAccess()
                            .registryOrThrow(Registries.DAMAGE_TYPE)
                            .getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE,
                                    ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "sanguine_thorn_stung")))),
                    1);
        }
    }
}
package com.xiris.mountainspoem.item.block;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.registry.MPBlocks;
import com.xiris.mountainspoem.registry.MPEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class RongGrassBlock extends FlowerBlock implements BonemealableBlock {
    public RongGrassBlock() {
        super(MobEffects.DAMAGE_BOOST, 100, BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .sound(SoundType.GRASS)
                .instabreak()
                .noCollission()
                .offsetType(BlockBehaviour.OffsetType.XZ)
                .pushReaction(PushReaction.DESTROY)
        );
    }

    @Override
    public void playerDestroy(@NotNull Level world, @NotNull Player player, @NotNull BlockPos blockPos, @NotNull BlockState blockState,
                              @Nullable BlockEntity blockEntity, @NotNull ItemStack itemStack) {
        super.playerDestroy(world, player, blockPos, blockState, blockEntity, itemStack);

        if (!world.isClientSide()) {
            popResource(world, blockPos, new ItemStack(Blocks.DIRT));
        }

        if (Math.random() < 0.05 && world instanceof ServerLevel serverLevel) {
            this.summonEntity(serverLevel, blockPos, MPEntities.WOOD_WORMS.get());
        }
    }

    @Override
    public boolean isValidBonemealTarget(@NotNull LevelReader worldIn, @NotNull BlockPos pos, @NotNull BlockState blockstate, boolean clientSide) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(@NotNull Level world, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState blockstate) {
        return true;
    }

    @Override
    public void performBonemeal(@NotNull ServerLevel world, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState blockstate) {
        List<BlockPos> offsets = List.of(
                new BlockPos(0, -1, -1),
                new BlockPos(0, -1, 1),
                new BlockPos(1, -1, 0),
                new BlockPos(-1, -1, 0),
                new BlockPos(-1, -1, -1),
                new BlockPos(-1, -1, 1),
                new BlockPos(1, -1, -1),
                new BlockPos(1, -1, 1)
        );

        for (BlockPos p : offsets) {
            BlockPos targetPos = pos.offset(p);
            if (Math.random() < 0.2 && world.getBlockState(targetPos).is(BlockTags.create(ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "rong_grass_replaceable")))) {
                world.setBlock(targetPos, MPBlocks.DIRT_WITH_RONG_GRASS_TUBERS.get().defaultBlockState(), 3);
                if (Math.random() < 0.3 && world.isEmptyBlock(targetPos.above())) {
                    world.setBlock(targetPos.above(), MPBlocks.RONG_GRASS.get().defaultBlockState(), 3);
                }
            }
        }
    }

    private void summonEntity(ServerLevel level, BlockPos pos, EntityType<? extends Entity> type) {
        double x = pos.getX() + 0.5;
        double y = pos.getY();
        double z = pos.getZ() + 0.5;
        type.spawn(level, BlockPos.containing(x, y, z), MobSpawnType.NATURAL);
    }
}
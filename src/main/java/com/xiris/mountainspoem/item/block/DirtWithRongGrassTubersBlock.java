package com.xiris.mountainspoem.item.block;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.registry.MPBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class DirtWithRongGrassTubersBlock extends Block implements BonemealableBlock {
    public DirtWithRongGrassTubersBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.GRAVEL).strength(1f, 5f));
    }

    @Override
    public int getLightBlock(@NotNull BlockState state, @NotNull BlockGetter worldIn, @NotNull BlockPos pos) {
        return 15;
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
        if (Math.random() < 0.7) {
            if (world.isEmptyBlock(pos.above()))
                world.setBlock(pos.above(), MPBlocks.RONG_GRASS.get().defaultBlockState(), 3);
            if (world.getBlockState(pos.below()).is(BlockTags.create(ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "rong_grass_replaceable"))))
                world.setBlock(pos.below(), MPBlocks.DIRT_WITH_RONG_GRASS_TUBERS.get().defaultBlockState(), 3);
        }
    }
}

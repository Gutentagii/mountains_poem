package com.xiris.mountainspoem.world.feature;

import com.mojang.serialization.Codec;
import com.xiris.mountainspoem.registry.MountainsPoemModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TrunkVineDecorator;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class YanForestsTrunkDecorator extends TrunkVineDecorator {
    public static final Codec<YanForestsTrunkDecorator> CODEC = Codec.unit(YanForestsTrunkDecorator::new);
    public static final TreeDecoratorType<?> DECORATOR_TYPE = new TreeDecoratorType<>(CODEC);

    @SubscribeEvent
    public static void registerTreeDecorator(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.TREE_DECORATOR_TYPES, registerHelper -> registerHelper.register("ancient_battlefields_tree_trunk_decorator", DECORATOR_TYPE));
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return DECORATOR_TYPE;
    }

    @Override
    public void place(TreeDecorator.Context context) {
        context.logs().forEach(blockpos -> {
            if (context.random().nextInt(3) > 0) {
                BlockPos pos = blockpos.west();
                if (context.isAir(pos)) {
                    context.setBlock(pos, oriented(MountainsPoemModBlocks.UNDER_DIRT.get().defaultBlockState(), Direction.EAST));
                }
            }
            if (context.random().nextInt(3) > 0) {
                BlockPos pos = blockpos.east();
                if (context.isAir(pos)) {
                    context.setBlock(pos, oriented(MountainsPoemModBlocks.UNDER_DIRT.get().defaultBlockState(), Direction.WEST));
                }
            }
            if (context.random().nextInt(3) > 0) {
                BlockPos pos = blockpos.north();
                if (context.isAir(pos)) {
                    context.setBlock(pos, oriented(MountainsPoemModBlocks.UNDER_DIRT.get().defaultBlockState(), Direction.SOUTH));
                }
            }
            if (context.random().nextInt(3) > 0) {
                BlockPos pos = blockpos.south();
                if (context.isAir(pos)) {
                    context.setBlock(pos, oriented(MountainsPoemModBlocks.UNDER_DIRT.get().defaultBlockState(), Direction.NORTH));
                }
            }
        });
    }

    private static BlockState oriented(BlockState blockstate, Direction direction) {
        return switch (direction) {
            case SOUTH -> blockstate.getBlock().rotate(blockstate, Rotation.CLOCKWISE_180);
            case EAST -> blockstate.getBlock().rotate(blockstate, Rotation.CLOCKWISE_90);
            case WEST -> blockstate.getBlock().rotate(blockstate, Rotation.COUNTERCLOCKWISE_90);
            default -> blockstate;
        };
    }
}

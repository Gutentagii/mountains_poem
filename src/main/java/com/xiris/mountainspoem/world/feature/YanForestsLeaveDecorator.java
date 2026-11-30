package com.xiris.mountainspoem.world.feature;

import com.mojang.serialization.Codec;
import com.xiris.mountainspoem.registry.MPBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;
import org.jetbrains.annotations.NotNull;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class YanForestsLeaveDecorator extends LeaveVineDecorator {
    public static final Codec<LeaveVineDecorator> CODEC = Codec.unit(YanForestsLeaveDecorator::new);
    public static final TreeDecoratorType<?> DECORATOR_TYPE = new TreeDecoratorType<>(CODEC);

    @SubscribeEvent
    public static void registerTreeDecorator(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.TREE_DECORATOR_TYPES, registerHelper -> registerHelper.register("ancient_battlefields_tree_leave_decorator", DECORATOR_TYPE));
    }

    public YanForestsLeaveDecorator() {
        super(0.25f);
    }

    @Override
    protected @NotNull TreeDecoratorType<?> type() {
        return DECORATOR_TYPE;
    }

    @Override
    public void place(TreeDecorator.Context context) {
        context.leaves().forEach((blockpos) -> {
            if (context.random().nextFloat() < 0.25f) {
                BlockPos pos = blockpos.west();
                if (context.isAir(pos)) {
                    addVine(pos, Direction.WEST, context);
                }
            }
            if (context.random().nextFloat() < 0.25f) {
                BlockPos pos = blockpos.east();
                if (context.isAir(pos)) {
                    addVine(pos, Direction.EAST, context);
                }
            }
            if (context.random().nextFloat() < 0.25f) {
                BlockPos pos = blockpos.north();
                if (context.isAir(pos)) {
                    addVine(pos, Direction.NORTH, context);
                }
            }
            if (context.random().nextFloat() < 0.25f) {
                BlockPos pos = blockpos.south();
                if (context.isAir(pos)) {
                    addVine(pos, Direction.SOUTH, context);
                }
            }
        });
    }

    private static void addVine(BlockPos pos, Direction direction, TreeDecorator.Context context) {
        context.setBlock(pos, MPBlocks.UNDER_DIRT.get().defaultBlockState());
        int i = 4;
        for (BlockPos blockpos = pos.below(); context.isAir(blockpos) && i > 0; --i) {
            context.setBlock(blockpos, oriented(MPBlocks.UNDER_DIRT.get().defaultBlockState(), direction));
            blockpos = blockpos.below();
        }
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

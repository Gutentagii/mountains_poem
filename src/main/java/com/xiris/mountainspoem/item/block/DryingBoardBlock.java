package com.xiris.mountainspoem.item.block;

import com.xiris.mountainspoem.registry.MPItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

public class DryingBoardBlock extends HorizontalDirectionalBlock {
    public static final IntegerProperty BLOCKSTATE = IntegerProperty.create("blockstate", 0, 3);

    public DryingBoardBlock() {
        super(BlockBehaviour.Properties.of()
                .ignitedByLava()
                .instrument(NoteBlockInstrument.BASS)
                .sound(SoundType.WOOD)
                .strength(1.5f, 15f)
                .lightLevel(s -> 0)
                .noOcclusion()
                .isRedstoneConductor((bs, br, bp) -> false)
        );
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public boolean propagatesSkylightDown(@NotNull BlockState state, @NotNull BlockGetter reader, @NotNull BlockPos pos) {
        return true;
    }

    @Override
    public int getLightBlock(@NotNull BlockState state, @NotNull BlockGetter worldIn, @NotNull BlockPos pos) {
        return 0;
    }

    @Override
    public @NotNull VoxelShape getVisualShape(@NotNull BlockState state, @NotNull BlockGetter world, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, BLOCKSTATE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public @NotNull InteractionResult use(BlockState blockstate, @NotNull Level world, @NotNull BlockPos pos, @NotNull Player entity, @NotNull InteractionHand hand, @NotNull BlockHitResult hit) {
        int currentState = blockstate.getValue(BLOCKSTATE);

        if (currentState == 3 && !world.isClientSide) {
            this.spawnItem((ServerLevel) world, pos, Items.PAPER);
            this.spawnItem((ServerLevel) world, pos, Items.PAPER);
            this.spawnItem((ServerLevel) world, pos, Items.PAPER);
            world.setBlock(pos, blockstate.setValue(BLOCKSTATE, 0), 3);
            return InteractionResult.SUCCESS;
        }

        if (currentState == 0) {
            ItemStack held = entity.getItemInHand(hand);

            if (held.is(MPItems.WOODEN_MESH_WITH_PAPER_PULP.get())) {
                held.shrink(1);
                if (!entity.getInventory().add(new ItemStack(MPItems.WOODEN_MESH.get())))
                    entity.drop(new ItemStack(MPItems.WOODEN_MESH.get()), false);

                this.startDrying(world, pos);
                return InteractionResult.SUCCESS;
            }

            if (held.is(MPItems.BAMBOO_MESH_WITH_PAPER_PULP.get())) {
                held.shrink(1);
                if (!entity.getInventory().add(new ItemStack(MPItems.BAMBOO_MESH.get())))
                    entity.drop(new ItemStack(MPItems.BAMBOO_MESH.get()), false);

                this.startDrying(world, pos);
                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.PASS;
    }

    private void startDrying(Level world, BlockPos pos) {
        if (world.isClientSide) return;

        ServerLevel serverLevel = (ServerLevel) world;
        BlockState initial = world.getBlockState(pos).setValue(BLOCKSTATE, 1);
        world.setBlock(pos, initial, 3);

        serverLevel.scheduleTick(pos, this, 40);
    }

    @Override
    public void tick(BlockState state, @NotNull ServerLevel world, @NotNull BlockPos pos, @NotNull RandomSource rand) {
        int current = state.getValue(BLOCKSTATE);
        if (current == 1) {
            world.setBlock(pos, state.setValue(BLOCKSTATE, 2), 3);
            world.scheduleTick(pos, this, 40);
        }
        if (current == 2) {
            world.setBlock(pos, state.setValue(BLOCKSTATE, 3), 3);
        }
    }

    private void spawnItem(ServerLevel level, BlockPos pos, Item item) {
        double x = pos.getX() + 0.5;
        double y = pos.getY() + 0.5;
        double z = pos.getZ() + 0.5;
        ItemEntity itemEntity = new ItemEntity(level, x, y, z, new ItemStack(item));
        level.addFreshEntity(itemEntity);
    }
}
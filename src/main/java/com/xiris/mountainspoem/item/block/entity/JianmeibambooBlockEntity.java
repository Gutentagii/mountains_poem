package com.xiris.mountainspoem.item.block.entity;


import com.xiris.mountainspoem.registry.MPBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class JianmeibambooBlockEntity extends BlockEntity {
    public JianmeibambooBlockEntity(BlockPos pos, BlockState state) {
        super(MPBlockEntities.JIANMEIBAMBOO.get(), pos, state);
    }
}

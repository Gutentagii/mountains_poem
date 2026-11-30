package com.xiris.mountainspoem.util;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.core.BlockPos;

/**
 * 容器槽位读写的统一入口，替代 MCreator 生成的匿名 {@code new Object() { getItemStack / getAmount }}
 * 与逐槽展开的扣减代码块。
 */
public final class ItemHandlerUtil {
    private ItemHandlerUtil() {
    }

    private static IItemHandler handler(LevelAccessor level, BlockPos pos) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity == null)
            return null;
        return blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).orElse(null);
    }

    /** 槽位里那一格的副本；没有容器或没有该能力时返回 {@link ItemStack#EMPTY}。 */
    public static ItemStack peek(LevelAccessor level, BlockPos pos, int slot) {
        IItemHandler handler = handler(level, pos);
        return handler == null ? ItemStack.EMPTY : handler.getStackInSlot(slot).copy();
    }

    /** 槽位里那一格的数量；没有容器或没有该能力时返回 0。 */
    public static int count(LevelAccessor level, BlockPos pos, int slot) {
        IItemHandler handler = handler(level, pos);
        return handler == null ? 0 : handler.getStackInSlot(slot).getCount();
    }

    /** 扣减槽位里的物品；容器不可写时什么也不做。 */
    public static void consume(LevelAccessor level, BlockPos pos, int slot, int amount) {
        if (amount <= 0)
            return;
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity == null)
            return;
        blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(handler -> {
            if (!(handler instanceof IItemHandlerModifiable modifiable))
                return;
            ItemStack stack = handler.getStackInSlot(slot).copy();
            stack.shrink(amount);
            modifiable.setStackInSlot(slot, stack);
        });
    }
}

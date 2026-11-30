package com.xiris.mountainspoem.procedures;

import com.xiris.mountainspoem.registry.tag.MPItemTags;
import com.xiris.mountainspoem.util.ItemHandlerUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

/** 竹篮的槽位内容变化后刷新方块 state：小麦 = 1 / 米 = 2 / 其它 = 0。 */
public final class GuiBasketDangYouXiKeGengXinShiProcedure {
    private GuiBasketDangYouXiKeGengXinShiProcedure() {
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        BlockPos pos = BlockPos.containing(x, y, z);
        ItemStack stored = ItemHandlerUtil.peek(world, pos, 0);
        if (stored.getItem() == Items.WHEAT)
            setBlockstate(world, pos, 1);
        else if (stored.is(MPItemTags.THE_RICE))
            setBlockstate(world, pos, 2);
        else
            setBlockstate(world, pos, 0);
    }

    private static void setBlockstate(LevelAccessor world, BlockPos pos, int value) {
        BlockState state = world.getBlockState(pos);
        if (state.getBlock().getStateDefinition().getProperty("blockstate") instanceof IntegerProperty property
                && property.getPossibleValues().contains(value))
            world.setBlock(pos, state.setValue(property, value), 3);
    }
}

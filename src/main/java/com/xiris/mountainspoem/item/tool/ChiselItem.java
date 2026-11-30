package com.xiris.mountainspoem.item.tool;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.registry.MPBlocks;
import com.xiris.mountainspoem.registry.MPItems;
import com.xiris.mountainspoem.registry.MPSounds;
import com.xiris.mountainspoem.util.BlockStateUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.LinkedHashMap;
import java.util.Map;

public class ChiselItem extends AxeItem {
    public ChiselItem(Tier tier, float f, float g, Properties properties) {
        super(tier, f, g, properties);
    }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        super.useOn(context);
        LevelAccessor world = context.getLevel();
        double x = context.getClickedPos().getX();
        double y = context.getClickedPos().getY();
        double z = context.getClickedPos().getZ();
        LivingEntity entity = context.getPlayer();
        ItemStack itemstack = context.getItemInHand();
        BlockPos pos = BlockPos.containing(x, y, z);
        if (world.getBlockState(pos).is(BlockTags.create(ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "zun_bottle")))) {
            if (itemstack.hurt(1, RandomSource.create(), null)) {
                itemstack.shrink(1);
                itemstack.setDamageValue(0);
            }
            Map<Item, Block> blockMap = new LinkedHashMap<>();
            blockMap.put(MPItems.BOYI_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_BOYI.get());
            blockMap.put(MPItems.CHANGFU_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_CHANGFU.get());
            blockMap.put(MPItems.PIGLIN_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_PIGLIN.get());
            blockMap.put(MPItems.CHICKEN_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_CHICKEN.get());
            blockMap.put(MPItems.LEI_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_LEI.get());
            blockMap.put(MPItems.LONG_CHI_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_LONG_CHI.get());
            blockMap.put(MPItems.ZHENG_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_ZHENG.get());
            blockMap.put(MPItems.ENDER_DRAGON_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_ENDER_DRAGON.get());
            blockMap.put(MPItems.SOUTH_MOUNTAINS_GOD_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_SOUTH_MOUNTAINS_GOD.get());
            blockMap.put(MPItems.ZHI_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE_ZHI.get());
            blockMap.put(MPItems.BLANK_TOTEM_SCROLLS.get(), MPBlocks.COPPER_ZUN_BOTTLE.get());
            ItemStack stack = entity.getOffhandItem();
            for (Map.Entry<Item, Block> entry : blockMap.entrySet())
                if (stack.is(entry.getKey())) {
                    BlockStateUtil.replaceBlock(world, BlockPos.containing(x, y, z), entry.getValue(), true);
                    break;
                }
            if (world instanceof Level _level)
                _level.playSound(null, x, y, z, MPSounds.BRONZE_SHAPING.get(), SoundSource.NEUTRAL, 1, 1);
        }
        return InteractionResult.SUCCESS;
    }
}

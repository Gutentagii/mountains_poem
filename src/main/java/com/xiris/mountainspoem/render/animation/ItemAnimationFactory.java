package com.xiris.mountainspoem.render.animation;

import com.xiris.mountainspoem.item.tool.PlagueHalberdItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class ItemAnimationFactory {
    public static void animatedItems(Player player) {
        if (!player.level().isClientSide()) return;

        ItemStack mainHandItem = player.getMainHandItem();
        ItemStack offHandItem = player.getOffhandItem();

        if (mainHandItem.getItem() instanceof PlagueHalberdItem plagueItem) {
            String animation = mainHandItem.getOrCreateTag().getString("geckoAnim");
            if (!animation.isEmpty()) {
                mainHandItem.getOrCreateTag().putString("geckoAnim", "");
                plagueItem.animationprocedure = animation;
            }
        }

        if (offHandItem.getItem() instanceof PlagueHalberdItem plagueItem) {
            String animation = offHandItem.getOrCreateTag().getString("geckoAnim");
            if (!animation.isEmpty()) {
                offHandItem.getOrCreateTag().putString("geckoAnim", "");
                plagueItem.animationprocedure = animation;
            }
        }
    }
}

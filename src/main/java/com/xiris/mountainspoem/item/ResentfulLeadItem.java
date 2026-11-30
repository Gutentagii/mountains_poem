package com.xiris.mountainspoem.item;

import com.xiris.mountainspoem.entity.GhostCordageEntity;
import com.xiris.mountainspoem.registry.MPEntities;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class ResentfulLeadItem extends Item {
    public ResentfulLeadItem() {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide()) {
            GhostCordageEntity projectile = new GhostCordageEntity(MPEntities.GHOST_CORDAGE.get(), level);
            projectile.setOwner(player);
            projectile.setBaseDamage(3.0F);
            projectile.setKnockback(1);
            projectile.setSilent(true);
            projectile.setPierceLevel((byte) 0);

            projectile.setPos(player.getX(), player.getEyeY() - 0.1D, player.getZ());
            projectile.shoot(
                    player.getLookAngle().x,
                    player.getLookAngle().y,
                    player.getLookAngle().z,
                    1.4F,
                    0.1F
            );

            level.addFreshEntity(projectile);

            if (!player.isCreative()) {
                stack.shrink(1);
            }
        }

        return InteractionResultHolder.success(stack);
    }
}
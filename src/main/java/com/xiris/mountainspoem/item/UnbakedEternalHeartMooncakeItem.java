package com.xiris.mountainspoem.item;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.registry.MPMobEffects;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class UnbakedEternalHeartMooncakeItem extends Item {
    public UnbakedEternalHeartMooncakeItem() {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(5).saturationMod(0.5f).alwaysEat().effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 2), 1.0F).effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 2), 1.0F).effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0), 1.0F).effect(new MobEffectInstance(MobEffects.WATER_BREATHING, 600, 0), 1.0F).effect(new MobEffectInstance(MPMobEffects.GU_RESISTANCE.get(), 600, 0), 1.0F).build()));
    }

    @Override
    public void inventoryTick(@NotNull ItemStack itemstack, @NotNull Level world, @NotNull Entity entity, int slot, boolean selected) {
        super.inventoryTick(itemstack, world, entity, slot, selected);
        if (entity instanceof ServerPlayer player) {
            player.awardRecipesByKey(new ResourceLocation[]{ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "item_eternal_heart_mooncake")});
            player.awardRecipesByKey(new ResourceLocation[]{ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "item_mooncake_crust")});
            player.awardRecipesByKey(new ResourceLocation[]{ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "baked_eternal_heart_mooncake_recipe_2")});
            player.awardRecipesByKey(new ResourceLocation[]{ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "baked_eternal_heart_mooncake_recipe")});
            Advancement advancement = player.server.getAdvancements().getAdvancement(ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "make_mooncake"));
            AdvancementProgress ap = player.getAdvancements().getOrStartProgress(advancement);
            if (!ap.isDone())
                for (String criteria : ap.getRemainingCriteria())
                    player.getAdvancements().award(advancement, criteria);
        }
    }
}

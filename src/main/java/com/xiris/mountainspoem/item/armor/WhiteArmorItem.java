package com.xiris.mountainspoem.item.armor;

import com.google.common.collect.Iterables;
import com.xiris.mountainspoem.registry.MPItems;
import com.xiris.mountainspoem.render.model.armor.ModelWhite_fox_coat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.world.entity.Entity;

public abstract class WhiteArmorItem extends ArmorItem {
    public WhiteArmorItem(ArmorItem.Type type, Item.Properties properties) {
        super(new MPArmorMaterial("white_fox_coat", 15, 2, 6, 5, 2)
                .enchantmentValue(9)
                .repair(() -> Ingredient.of(MPItems.WHITE_FOX_FUR.get())), type, properties);
    }

    public static class Chestplate extends UnderIrontItem {
        public Chestplate() {
            super(Type.CHESTPLATE, new Properties());
        }

        @Override
        public void initializeClient(Consumer<IClientItemExtensions> consumer) {
            consumer.accept(new IClientItemExtensions() {
                @Override
                @OnlyIn(Dist.CLIENT)
                public @NotNull HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
                    HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(),
                            Map.of("body", new ModelWhite_fox_coat(Minecraft.getInstance().getEntityModels().bakeLayer(ModelWhite_fox_coat.LAYER_LOCATION)).bipedBody, "left_arm",
                                    new ModelWhite_fox_coat(Minecraft.getInstance().getEntityModels().bakeLayer(ModelWhite_fox_coat.LAYER_LOCATION)).bipedLeftArm, "right_arm",
                                    new ModelWhite_fox_coat(Minecraft.getInstance().getEntityModels().bakeLayer(ModelWhite_fox_coat.LAYER_LOCATION)).bipedRightArm, "head",
                                    new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                                    "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
                    armorModel.crouching = living.isShiftKeyDown();
                    armorModel.riding = defaultModel.riding;
                    armorModel.young = living.isBaby();
                    return armorModel;
                }
            });
        }

        @Override
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "mountains_poem:textures/entities/white_fox_fur_coat.png";
        }

        @Override
        public void inventoryTick(@NotNull ItemStack itemstack, @NotNull Level world, @NotNull Entity entity, int slot, boolean selected) {
            super.inventoryTick(itemstack, world, entity, slot, selected);
            if (entity instanceof Player player && Iterables.contains(player.getArmorSlots(), itemstack)) {
                if (!player.level().isClientSide())
                    player.addEffect(new MobEffectInstance(MobEffects.JUMP, 1, 0, false, false));
            }
        }
    }
}

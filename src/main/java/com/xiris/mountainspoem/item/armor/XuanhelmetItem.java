package com.xiris.mountainspoem.item.armor;

import com.xiris.mountainspoem.registry.MPItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import net.minecraft.world.entity.Entity;

public abstract class XuanhelmetItem extends ArmorItem {
    public XuanhelmetItem(ArmorItem.Type type, Item.Properties properties) {
        super(new MPArmorMaterial("xuanhelmet", 25, 2, 5, 6, 3)
                .enchantmentValue(20)
                .repair(() -> Ingredient.of(MPItems.XUAN_SCALE.get()))
                .equipSound(() -> Objects.requireNonNull(ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.fromNamespaceAndPath("minecraft", "item.armor.equip_turtle"))))
                .toughness(1F), type, properties);
    }

    public static class Helmet extends XuanhelmetItem {
        public Helmet() {
            super(ArmorItem.Type.HELMET, new Item.Properties());
        }

        @Override
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "mountains_poem:textures/entities/xuan_layer.png";
        }
    }
}

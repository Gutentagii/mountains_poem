package com.xiris.mountainspoem.compat.jei;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.registry.MPBlocks;
import com.xiris.mountainspoem.registry.MPItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@JeiPlugin
public class MountainsPoemModJeiInformation implements IModPlugin {
    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "information");
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addIngredientInfo(List.of(new ItemStack(MPBlocks.SACRIFICIAL_TABLE.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.block_1"));
        registration.addIngredientInfo(List.of(new ItemStack(MPBlocks.WHITE_JIAN_GRASS_MAT_COVERED_SACRIFICIAL_TABLE.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.block_2"));
        registration.addIngredientInfo(List.of(new ItemStack(MPItems.THE_SOUTHERN_MOUNTAIN_JADE_PENDANT.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.jade_pendant_1"));
        registration.addIngredientInfo(List.of(new ItemStack(MPItems.THE_SECOND_SOUTHERN_MOUNTAIN_JADE_PENDANT.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.jade_pendant_2"));
        registration.addIngredientInfo(List.of(new ItemStack(MPItems.COLD_CRIMSON_FUNGUS_SALAD.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.item_1"));
        registration.addIngredientInfo(List.of(new ItemStack(MPBlocks.GUI_BASKET.get()), new ItemStack(MPBlocks.COPPER_GUI.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.block_3"));
        registration.addIngredientInfo(List.of(new ItemStack(MPItems.BOYI_LEATHER.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.item_2"));
        registration.addIngredientInfo(List.of(new ItemStack(MPItems.THE_NINTH_CENTRAL_MOUNTAIN_JADE_PENDANT.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.jade_pendant_3"));
        registration.addIngredientInfo(List.of(new ItemStack(MPItems.SOAKED_PLANTS_BUCKET.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.item_3"));
        registration.addIngredientInfo(List.of(new ItemStack(MPItems.LEI_MEAT_SAUCE.get()), new ItemStack(MPItems.BOYI_MEAT_SAUCE.get()), new ItemStack(MPItems.CHANGFU_CHICKEN_SAUCE.get())),
                VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.item_4"));
        registration.addIngredientInfo(List.of(new ItemStack(MPBlocks.HOLLOW_MUD_BRICKS.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.item_5"));
        registration.addIngredientInfo(List.of(new ItemStack(MPBlocks.UNDER_FLOWER.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.item_6"));
        registration.addIngredientInfo(List.of(new ItemStack(MPItems.PAPER_PULP_BUCKET.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.item_7"));
        registration.addIngredientInfo(List.of(new ItemStack(MPItems.WOODEN_MESH.get()), new ItemStack(MPItems.BAMBOO_MESH.get()), new ItemStack(MPItems.BAMBOO_MESH_WITH_PAPER_PULP.get()),
                new ItemStack(MPItems.WOODEN_MESH_WITH_PAPER_PULP.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.item_8"));
        registration.addIngredientInfo(List.of(new ItemStack(MPBlocks.RED_LANTERN.get()), new ItemStack(MPBlocks.WHITE_LANTERN.get()), new ItemStack(MPBlocks.BLUE_LANTERN.get()),
                new ItemStack(MPBlocks.CYAN_LANTERN.get()), new ItemStack(MPBlocks.LIGHT_BLUE_LANTERN.get()), new ItemStack(MPBlocks.ORANGE_LANTERN.get()),
                new ItemStack(MPBlocks.YELLOW_LANTERN.get()), new ItemStack(MPBlocks.GREEN_LANTERN.get()), new ItemStack(MPBlocks.LIME_LANTERN.get()),
                new ItemStack(MPBlocks.PURPLE_LANTERN.get()), new ItemStack(MPBlocks.GRAY_LANTERN.get()), new ItemStack(MPBlocks.LIGHT_GRAY_LANTERN.get()),
                new ItemStack(MPBlocks.MAGENTA_LANTERN.get())), VanillaTypes.ITEM_STACK, Component.translatable("jei.mountains_poem.block_4"));
    }
}

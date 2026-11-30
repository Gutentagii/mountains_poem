package com.xiris.mountainspoem.registry;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.recipe.DippingSauceRecipe;
import com.xiris.mountainspoem.recipe.DryingBoardCraftingRecipe;
import com.xiris.mountainspoem.recipe.PapermakingBoardCraftingRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;

//FIXME::
public class MPRecipeTypes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, MountainsPoem.MOD_ID);

    static {
        SERIALIZERS.register("dipping_sauce", () -> DippingSauceRecipe.Serializer.INSTANCE);
        SERIALIZERS.register("papermaking_board_crafting", () -> PapermakingBoardCraftingRecipe.Serializer.INSTANCE);
        SERIALIZERS.register("drying_board_crafting", () -> DryingBoardCraftingRecipe.Serializer.INSTANCE);
    }
}

package com.xiris.mountainspoem.registry;

import com.xiris.mountainspoem.MountainsPoem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

@SuppressWarnings("unused")
public final class MPCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MountainsPoem.MOD_ID);

    public static final Supplier<CreativeModeTab> MOUNTAINS_POEM = REGISTRY.register(MountainsPoem.MOD_ID, () -> CreativeModeTab.builder()
            .title(Component.translatable("item_group.mountains_poem.mountains_poem"))
            .icon(() -> new ItemStack(MPItems.IMMORTALITY_XUAN_SHELLS.get()))
            .displayItems((parameters, output) -> MPItems.REGISTRY.getEntries().stream().map(RegistryObject::get).forEach(output::accept))
            .build()
    );
}
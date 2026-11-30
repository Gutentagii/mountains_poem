package com.xiris.mountainspoem;

import com.mojang.logging.LogUtils;
import com.xiris.mountainspoem.registry.*;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(MountainsPoem.MOD_ID)
@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class MountainsPoem {
    public static final String MOD_ID = "mountains_poem";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MountainsPoem(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();

        MPBlockEntities.REGISTRY.register(bus);
        MPBlocks.REGISTRY.register(bus);
        MPCreativeModeTabs.REGISTRY.register(bus);
        MPEnchantments.REGISTRY.register(bus);
        MPEntities.REGISTRY.register(bus);
        MPItems.REGISTRY.register(bus);
        MPMenus.REGISTRY.register(bus);
        MPMobEffects.REGISTRY.register(bus);
        MPPaintingVariants.REGISTRY.register(bus);
        MPParticleTypes.REGISTRY.register(bus);
        MPPotions.REGISTRY.register(bus);
        MPSounds.REGISTRY.register(bus);
        MPVillagerProfessions.PROFESSIONS.register(bus);
    }

    @SubscribeEvent
    private void init(final FMLCommonSetupEvent event) {
        ComposterBlock.COMPOSTABLES.put(MPItems.YAN_FRUIT.get(), 0.18f);
    }
}
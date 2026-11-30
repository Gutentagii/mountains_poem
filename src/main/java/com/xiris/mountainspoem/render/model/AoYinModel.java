package com.xiris.mountainspoem.render.model;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.entity.AoYinEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class AoYinModel extends GeoModel<AoYinEntity> {
    @Override
    public ResourceLocation getAnimationResource(AoYinEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "animations/ao_yin.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(AoYinEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "geo/ao_yin.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(AoYinEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "textures/entities/" + entity.getTexture() + ".png");
    }

}

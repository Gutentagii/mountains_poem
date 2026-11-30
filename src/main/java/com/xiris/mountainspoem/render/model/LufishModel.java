package com.xiris.mountainspoem.render.model;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.entity.LufishEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class LufishModel extends GeoModel<LufishEntity> {
    @Override
    public ResourceLocation getAnimationResource(LufishEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "animations/lufish.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(LufishEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "geo/lufish.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(LufishEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "textures/entities/" + entity.getTexture() + ".png");
    }

}

package com.xiris.mountainspoem.render.model;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.entity.BronzeDevourerEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BronzeDevourerModel extends GeoModel<BronzeDevourerEntity> {
    @Override
    public ResourceLocation getAnimationResource(BronzeDevourerEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "animations/bronze_devourer.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(BronzeDevourerEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "geo/bronze_devourer.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(BronzeDevourerEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "textures/entities/" + entity.getTexture() + ".png");
    }

}

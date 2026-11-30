package com.xiris.mountainspoem.render.model;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.item.tool.PlagueHalberdItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PlagueHalberdItemModel extends GeoModel<PlagueHalberdItem> {
    @Override
    public ResourceLocation getAnimationResource(PlagueHalberdItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "animations/plague_halberd.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(PlagueHalberdItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "geo/plague_halberd.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(PlagueHalberdItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "textures/item/plague_halberd.png");
    }
}

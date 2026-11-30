package com.xiris.mountainspoem.render.model;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.item.armor.JunBlackNineTailedFoxHanfuItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class JunBlackNineTailedFoxHanfuModel extends GeoModel<JunBlackNineTailedFoxHanfuItem> {
    @Override
    public ResourceLocation getAnimationResource(JunBlackNineTailedFoxHanfuItem object) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "animations/nine_tailed_fox_hanfu.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(JunBlackNineTailedFoxHanfuItem object) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "geo/nine_tailed_fox_hanfu.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(JunBlackNineTailedFoxHanfuItem object) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "textures/models/armor/nine_tailed_fox_hanfu/hujiuwei4.png");
    }
}

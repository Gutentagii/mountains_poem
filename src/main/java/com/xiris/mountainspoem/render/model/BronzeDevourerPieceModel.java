package com.xiris.mountainspoem.render.model;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.item.armor.BronzeDevourerPieceItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BronzeDevourerPieceModel extends GeoModel<BronzeDevourerPieceItem> {
    @Override
    public ResourceLocation getAnimationResource(BronzeDevourerPieceItem object) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "animations/bronze_devourer_armor.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(BronzeDevourerPieceItem object) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "geo/bronze_devourer_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(BronzeDevourerPieceItem object) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "textures/models/armor/bronze_devourer_armor/bronze_devourer_armor.png");
    }
}

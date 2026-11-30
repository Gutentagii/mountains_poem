package com.xiris.mountainspoem.render.model;

import com.xiris.mountainspoem.MountainsPoemMod;
import com.xiris.mountainspoem.entity.WanderingGhostEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class WanderingGhostModel extends GeoModel<WanderingGhostEntity> {
    @Override
    public ResourceLocation getAnimationResource(WanderingGhostEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoemMod.MOD_ID, "animations/wandering_ghost.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(WanderingGhostEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoemMod.MOD_ID, "geo/wandering_ghost.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(WanderingGhostEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MountainsPoemMod.MOD_ID, "textures/entities/" + entity.getTexture() + ".png");
    }

    @Override
    public void setCustomAnimations(WanderingGhostEntity animatable, long instanceId, AnimationState animationState) {
        CoreGeoBone head = this.getAnimationProcessor().getBone("head2");
        if (head != null) {
            EntityModelData entityData = (EntityModelData) animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }

    }
}

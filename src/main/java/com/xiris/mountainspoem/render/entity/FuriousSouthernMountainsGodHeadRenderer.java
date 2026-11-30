package com.xiris.mountainspoem.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.xiris.mountainspoem.entity.FuriousSouthernMountainsGodHeadEntity;
import com.xiris.mountainspoem.render.entity.layer.FuriousSouthernMountainsGodHeadLayer;
import com.xiris.mountainspoem.render.model.FuriousSouthernMountainsGodHeadModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FuriousSouthernMountainsGodHeadRenderer extends GeoEntityRenderer<FuriousSouthernMountainsGodHeadEntity> {
    public FuriousSouthernMountainsGodHeadRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new FuriousSouthernMountainsGodHeadModel());
        this.shadowRadius = 0.5f;
        this.addRenderLayer(new FuriousSouthernMountainsGodHeadLayer(this));
    }

    @Override
    public RenderType getRenderType(FuriousSouthernMountainsGodHeadEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent(this.getTextureLocation(animatable));
    }

    @Override
    public void preRender(PoseStack poseStack, FuriousSouthernMountainsGodHeadEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay,
                          float red, float green, float blue, float alpha) {
        float scale = 1f;
        this.scaleHeight = scale;
        this.scaleWidth = scale;
        super.preRender(poseStack, entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
    }
}

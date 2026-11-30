package com.xiris.mountainspoem.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.entity.PlagueBallEntity;
import com.xiris.mountainspoem.render.model.Modelplague_ball;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class PlagueBallRenderer extends EntityRenderer<PlagueBallEntity> {
    private static final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "textures/entities/plague_ball.png");
    private final Modelplague_ball model;

    public PlagueBallRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new Modelplague_ball(context.bakeLayer(Modelplague_ball.LAYER_LOCATION));
    }

    @Override
    public void render(@NotNull PlagueBallEntity entityIn, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn) {
        VertexConsumer vb = bufferIn.getBuffer(RenderType.entityCutout(this.getTextureLocation(entityIn)));
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entityIn.yRotO, entityIn.getYRot()) - 90));
        poseStack.mulPose(Axis.ZP.rotationDegrees(90 + Mth.lerp(partialTicks, entityIn.xRotO, entityIn.getXRot())));
        this.model.renderToBuffer(poseStack, vb, packedLightIn, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();
        super.render(entityIn, entityYaw, partialTicks, poseStack, bufferIn, packedLightIn);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull PlagueBallEntity entity) {
        return texture;
    }
}

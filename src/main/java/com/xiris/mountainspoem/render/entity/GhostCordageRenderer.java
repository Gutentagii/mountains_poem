package com.xiris.mountainspoem.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.entity.GhostCordageEntity;
import com.xiris.mountainspoem.render.model.Modelghost_cordage;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class GhostCordageRenderer extends EntityRenderer<GhostCordageEntity> {
    private static final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "textures/entities/ghost_cordage.png");
    private final Modelghost_cordage model;

    public GhostCordageRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new Modelghost_cordage(context.bakeLayer(Modelghost_cordage.LAYER_LOCATION));
    }

    @Override
    public void render(@NotNull GhostCordageEntity entityIn, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn) {
        VertexConsumer vb = bufferIn.getBuffer(RenderType.entityCutout(this.getTextureLocation(entityIn)));
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entityIn.yRotO, entityIn.getYRot()) - 90));
        poseStack.mulPose(Axis.ZP.rotationDegrees(90 + Mth.lerp(partialTicks, entityIn.xRotO, entityIn.getXRot())));
        this.model.renderToBuffer(poseStack, vb, packedLightIn, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();
        super.render(entityIn, entityYaw, partialTicks, poseStack, bufferIn, packedLightIn);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull GhostCordageEntity entity) {
        return texture;
    }
}

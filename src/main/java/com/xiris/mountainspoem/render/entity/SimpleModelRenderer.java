package com.xiris.mountainspoem.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.xiris.mountainspoem.MountainsPoem;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

/**
 * Shared first-person style renderer for the mod's simple projectiles and props.
 *
 * <p>The former {@code GhostCordageRenderer}, {@code PlagueBallRenderer} and
 * {@code StoneRenderer} only differed by their texture, so the texture path is the
 * single parameter here.</p>
 */
public class SimpleModelRenderer<T extends Entity> extends EntityRenderer<T> {
    private final EntityModel<?> model;
    private final ResourceLocation texture;

    public SimpleModelRenderer(EntityRendererProvider.Context context, EntityModel<?> model, String texturePath) {
        super(context);
        this.model = model;
        this.texture = ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, texturePath);
    }

    @Override
    public void render(@NotNull T entityIn, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn) {
        VertexConsumer vb = bufferIn.getBuffer(RenderType.entityCutout(this.getTextureLocation(entityIn)));
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entityIn.yRotO, entityIn.getYRot()) - 90));
        poseStack.mulPose(Axis.ZP.rotationDegrees(90 + Mth.lerp(partialTicks, entityIn.xRotO, entityIn.getXRot())));
        this.model.renderToBuffer(poseStack, vb, packedLightIn, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();
        super.render(entityIn, entityYaw, partialTicks, poseStack, bufferIn, packedLightIn);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return this.texture;
    }
}

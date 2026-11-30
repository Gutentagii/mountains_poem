package com.xiris.mountainspoem.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

import java.util.function.Function;

/**
 * Shared {@link GeoEntityRenderer} for the mod's mobs.
 *
 * <p>Every mob used the same skeleton: translucent render type, a fixed shadow radius,
 * an optional baby scale and an optional "no death rotation" override. The parameters
 * are the only differences, so a single renderer replaces the former per-mob classes.</p>
 *
 * <p>{@code babyScale <= 0} means "never scale". {@code deathRotation} is passed through
 * to {@link GeoEntityRenderer#getDeathMaxRotation}, whose default is 90 degrees.</p>
 */
public class SimpleGeoRenderer<T extends LivingEntity & GeoAnimatable> extends GeoEntityRenderer<T> {
    private final float babyScale;
    private final float deathRotation;

    public SimpleGeoRenderer(EntityRendererProvider.Context context, GeoModel<T> model, float shadowRadius, float babyScale, float deathRotation) {
        super(context, model);
        this.shadowRadius = shadowRadius;
        this.babyScale = babyScale;
        this.deathRotation = deathRotation;
    }

    public SimpleGeoRenderer<T> addLayer(Function<GeoRenderer<T>, GeoRenderLayer<T>> layerFactory) {
        this.addRenderLayer(layerFactory.apply(this));
        return this;
    }

    @Override
    public RenderType getRenderType(T animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent(this.getTextureLocation(animatable));
    }

    @Override
    public void preRender(PoseStack poseStack, T entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green,
                          float blue, float alpha) {
        if (this.babyScale > 0.0F && entity.isBaby()) {
            poseStack.scale(this.babyScale, this.babyScale, this.babyScale);
        }
        super.preRender(poseStack, entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    protected float getDeathMaxRotation(T entity) {
        return this.deathRotation;
    }
}

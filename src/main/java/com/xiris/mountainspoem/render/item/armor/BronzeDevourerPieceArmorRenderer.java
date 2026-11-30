package com.xiris.mountainspoem.render.item.armor;

import com.xiris.mountainspoem.item.armor.BronzeDevourerPieceItem;
import com.xiris.mountainspoem.render.model.BronzeDevourerPieceModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class BronzeDevourerPieceArmorRenderer extends GeoArmorRenderer<BronzeDevourerPieceItem> {
    public BronzeDevourerPieceArmorRenderer() {
        super(new BronzeDevourerPieceModel());
    }

    @Override
    protected void applyBoneVisibilityBySlot(EquipmentSlot slot) {
        this.setBoneVisible(this.head, false);
        this.setBoneVisible(this.body, false);
        this.setBoneVisible(this.rightArm, false);
        this.setBoneVisible(this.leftArm, false);
        this.setBoneVisible(this.rightLeg, false);
        this.setBoneVisible(this.leftLeg, false);
        this.setBoneVisible(this.rightBoot, false);
        this.setBoneVisible(this.leftBoot, false);

        switch (slot) {
            case HEAD -> this.setBoneVisible(this.head, true);
            case CHEST -> {
                this.setBoneVisible(this.body, true);
                this.setBoneVisible(this.rightArm, true);
                this.setBoneVisible(this.leftArm, true);
            }
            case LEGS -> {
                this.setBoneVisible(this.rightLeg, true);
                this.setBoneVisible(this.leftLeg, true);
            }
            case FEET -> {
                this.setBoneVisible(this.rightBoot, true);
                this.setBoneVisible(this.leftBoot, true);
            }
        }
    }

    @Override
    public RenderType getRenderType(BronzeDevourerPieceItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent(this.getTextureLocation(animatable));
    }
}
package com.xiris.mountainspoem.item.armor;

import com.xiris.mountainspoem.registry.MPItems;
import com.xiris.mountainspoem.render.item.armor.VinesArmorsArmorRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;
import java.util.function.Consumer;

public class VinesArmorsItem extends ArmorItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public VinesArmorsItem(ArmorItem.Type type, Item.Properties properties) {
        super(new MPArmorMaterial("vines_armors", 27, 3, 6, 7, 3)
                .enchantmentValue(9)
                .repair(() -> Ingredient.of(MPItems.DIP_OIL_VINES_PLATE.get()))
                .toughness(0.2F)
                .knockbackResistance(0.1F), type, properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private GeoArmorRenderer<?> renderer;

            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                if (this.renderer == null)
                    this.renderer = new VinesArmorsArmorRenderer();
                this.renderer.prepForRender(livingEntity, itemStack, equipmentSlot, original);
                return this.renderer;
            }
        });
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemstack, Level world, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);
    }

    @Override
    public void onArmorTick(ItemStack itemstack, Level world, Player entity) {
        if (itemstack.getItem() instanceof VinesArmorsItem armor && armor.getType() == ArmorItem.Type.HELMET) {
            entity.setMaxUpStep((float) 0.7);
            if ((Entity) entity instanceof LivingEntity living)
                if (entity.isOnFire() && EnchantmentHelper.getItemEnchantmentLevel(Enchantments.FIRE_PROTECTION, living.getItemBySlot(EquipmentSlot.CHEST)) == 0) {
                    ItemStack stack = living.getItemBySlot(EquipmentSlot.CHEST);
                    if (stack.hurt(4, RandomSource.create(), null)) {
                        stack.shrink(1);
                        stack.setDamageValue(0);
                    }
                    entity.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
                    entity.setSecondsOnFire(0);
                }
        }
        if (itemstack.getItem() instanceof VinesArmorsItem armor && armor.getType() == ArmorItem.Type.CHESTPLATE) {
            entity.setMaxUpStep((float) 0.7);
            if ((Entity) entity instanceof LivingEntity living)
                if (entity.isOnFire() && EnchantmentHelper.getItemEnchantmentLevel(Enchantments.FIRE_PROTECTION, living.getItemBySlot(EquipmentSlot.CHEST)) == 0) {
                    ItemStack stack = living.getItemBySlot(EquipmentSlot.CHEST);
                    if (stack.hurt(4, RandomSource.create(), null)) {
                        stack.shrink(1);
                        stack.setDamageValue(0);
                    }
                    entity.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
                    entity.setSecondsOnFire(0);
                }
        }
    }

    private PlayState predicate(AnimationState event) {
        return event.setAndContinue(RawAnimation.begin().thenLoop("idle"));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar data) {
        data.add(new AnimationController<>(this, "controller", 5, this::predicate));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}

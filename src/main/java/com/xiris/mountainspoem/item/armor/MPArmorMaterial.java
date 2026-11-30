package com.xiris.mountainspoem.item.armor;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Supplier;

/**
 * 本模组所有盔甲共用的 {@link ArmorMaterial} 实现，替代每个盔甲类里那份 40 行的匿名内部类。
 * <p>
 * 原版把「部位 → 耐久倍率」表藏在 {@code ArmorMaterial} 的实现里（{@code ArmorItem.Type#getDurability}
 * 直到 1.20.5 才有），所以这张表在这里只放一份。
 */
public final class MPArmorMaterial implements ArmorMaterial {
    /** 靴 / 腿 / 胸 / 头的耐久倍率，与 {@code EquipmentSlot#getIndex()} 对应。 */
    private static final int[] DURABILITY_PER_SLOT = {13, 15, 16, 11};

    private final String name;
    private final int durabilityMultiplier;
    private final int[] defensePerSlot;

    private int enchantmentValue;
    private Supplier<SoundEvent> equipSound = () -> SoundEvents.EMPTY;
    private Supplier<Ingredient> repairIngredient = () -> Ingredient.EMPTY;
    private float toughness;
    private float knockbackResistance;

    public MPArmorMaterial(String name, int durabilityMultiplier, int... defensePerSlot) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.defensePerSlot = defensePerSlot;
    }

    public MPArmorMaterial enchantmentValue(int value) {
        this.enchantmentValue = value;
        return this;
    }

    public MPArmorMaterial equipSound(Supplier<SoundEvent> sound) {
        this.equipSound = sound;
        return this;
    }

    public MPArmorMaterial repair(Supplier<Ingredient> ingredient) {
        this.repairIngredient = ingredient;
        return this;
    }

    public MPArmorMaterial toughness(float value) {
        this.toughness = value;
        return this;
    }

    public MPArmorMaterial knockbackResistance(float value) {
        this.knockbackResistance = value;
        return this;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return DURABILITY_PER_SLOT[type.getSlot().getIndex()] * this.durabilityMultiplier;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return this.defensePerSlot[type.getSlot().getIndex()];
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public SoundEvent getEquipSound() {
        return this.equipSound.get();
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public float getToughness() {
        return this.toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return this.knockbackResistance;
    }
}

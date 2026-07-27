package com.Drepa1887.syntheticosmium.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.ArmorItem;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public enum SuperArmorMaterial implements ArmorMaterial {
    SUPER_MATERIAL("super_material", 40,
            new EnumMap<>(java.util.Map.of(
                    ArmorItem.Type.BOOTS, 5,
                    ArmorItem.Type.LEGGINGS, 8,
                    ArmorItem.Type.CHESTPLATE, 10,
                    ArmorItem.Type.HELMET, 5
            )),
            15, SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F,
            () -> Ingredient.of(ModItems.SUPER_URANIUM.get()));

    private final String name;
    private final int durabilityMultiplier;
    private final EnumMap<ArmorItem.Type, Integer> defense;
    private final int enchantmentValue;
    private final SoundEvent sound;
    private final float toughness;
    private final float knockbackResistance;
    private final Supplier<Ingredient> repairIngredient;

    SuperArmorMaterial(String name, int durabilityMultiplier, EnumMap<ArmorItem.Type, Integer> defense,
                       int enchantmentValue, SoundEvent sound, float toughness, float knockbackResistance,
                       Supplier<Ingredient> repairIngredient) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.defense = defense;
        this.enchantmentValue = enchantmentValue;
        this.sound = sound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return switch (type) {
            case BOOTS -> 13 * durabilityMultiplier;
            case LEGGINGS -> 15 * durabilityMultiplier;
            case CHESTPLATE -> 16 * durabilityMultiplier;
            case HELMET -> 11 * durabilityMultiplier;

        };
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return defense.get(type);
    }

    @Override
    public int getEnchantmentValue() {
        return enchantmentValue;
    }

    @Override
    public SoundEvent getEquipSound() {
        return sound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }

    @Override
    public String getName() {
        return "syntheticosmium:" + name;
    }

    @Override
    public float getToughness() {
        return toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return knockbackResistance;
    }
}

package com.Drepa1887.syntheticosmium.item;

import com.Drepa1887.syntheticosmium.SyntheticOsmiumMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;import net.minecraft.world.item.ArmorItem;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SyntheticOsmiumMod.MODID);

    public static RegistryObject<Item> registerItem(String name, Supplier<Item> supplier) {
        return ITEMS.register(name, supplier);
    }

    public static final RegistryObject<Item> SYNTHETIC_PLATINUM =
            registerItem("synthetic_platinum", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SYNTHETIC_OSMIUM =
            registerItem("synthetic_osmium", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SUPER_URANIUM =
            registerItem("super_uranium", () -> new ItemSuperUranium(new Item.Properties()));

    public static final RegistryObject<Item> SYNTHETIC_EMERALD =
            registerItem("synthetic_emerald", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SUPER_URANIUM_SWORD =
            registerItem("super_uranium_sword", () -> new ItemSuperUraniumSword(new Item.Properties()));

    public static final RegistryObject<Item> SUPER_JETPACK =
            registerItem("super_jetpack", () -> new ItemSuperJetpack(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> SUPER_ARMORED_JETPACK =
            registerItem("super_armored_jetpack", () -> new ItemSuperArmoredJetpack(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> SUPER_HELMET =
            registerItem("super_helmet", () -> new ItemSuperArmor(SuperArmorMaterial.SUPER_MATERIAL, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> SUPER_CHESTPLATE =
            registerItem("super_chestplate", () -> new ItemSuperArmor(SuperArmorMaterial.SUPER_MATERIAL, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> SUPER_LEGGINGS =
            registerItem("super_leggings", () -> new ItemSuperArmor(SuperArmorMaterial.SUPER_MATERIAL, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> SUPER_BOOTS =
            registerItem("super_boots", () -> new ItemSuperArmor(SuperArmorMaterial.SUPER_MATERIAL, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    public static final RegistryObject<Item> SUPER_ENRICHED_CARBON =
            registerItem("super_enriched_carbon", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SYNTHETIC_FLUORITE =
            registerItem("synthetic_fluorite", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SYNTHETIC_URANIUM =
            registerItem("synthetic_uranium", () -> new Item(new Item.Properties()));
}
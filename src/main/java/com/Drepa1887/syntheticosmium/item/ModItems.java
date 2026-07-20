package com.Drepa1887.syntheticosmium.item;

import com.Drepa1887.syntheticosmium.SyntheticOsmiumMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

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



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
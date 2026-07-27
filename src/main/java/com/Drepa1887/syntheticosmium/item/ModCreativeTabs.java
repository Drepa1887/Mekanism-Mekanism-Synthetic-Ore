package com.Drepa1887.syntheticosmium.item;

import com.Drepa1887.syntheticosmium.SyntheticOsmiumMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SyntheticOsmiumMod.MODID);

    public static final RegistryObject<CreativeModeTab> SYNTHETICOSMIUM_TAB = CREATIVE_MODE_TABS.register("syntheticosmium_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.syntheticosmium"))
                    .icon(() -> new ItemStack(ModItems.SYNTHETIC_OSMIUM.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.SYNTHETIC_PLATINUM.get());
                        output.accept(ModItems.SYNTHETIC_OSMIUM.get());
                        output.accept(ModItems.SYNTHETIC_EMERALD.get());
                        output.accept(ModItems.SYNTHETIC_FLUORITE.get());
                        output.accept(ModItems.SYNTHETIC_URANIUM.get());
                        output.accept(ModItems.SUPER_URANIUM.get());
                        output.accept(ModItems.SUPER_URANIUM_SWORD.get());
                        output.accept(ModItems.SUPER_HELMET.get());
                        output.accept(ModItems.SUPER_CHESTPLATE.get());
                        output.accept(ModItems.SUPER_LEGGINGS.get());
                        output.accept(ModItems.SUPER_BOOTS.get());
                        output.accept(ModItems.SUPER_JETPACK.get());
                        output.accept(ModItems.SUPER_ARMORED_JETPACK.get());
                        output.accept(ModItems.SUPER_ENRICHED_CARBON.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
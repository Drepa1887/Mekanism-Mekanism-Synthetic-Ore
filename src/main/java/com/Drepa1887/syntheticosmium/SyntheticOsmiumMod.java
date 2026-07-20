package com.Drepa1887.syntheticosmium;

import com.Drepa1887.syntheticosmium.item.ModCreativeTabs;
import com.Drepa1887.syntheticosmium.item.ModItems;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SyntheticOsmiumMod.MODID)
public class SyntheticOsmiumMod {

    // build.gradle の mod_id と必ず一致させる
    public static final String MODID = "syntheticosmium";

    public SyntheticOsmiumMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // アイテム登録をイベントバスに紐付ける
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }
}

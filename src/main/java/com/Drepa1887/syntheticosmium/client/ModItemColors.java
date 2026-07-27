package com.Drepa1887.syntheticosmium.client;

import com.Drepa1887.syntheticosmium.SyntheticOsmiumMod;
import com.Drepa1887.syntheticosmium.item.ModItems;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.awt.Color;

@Mod.EventBusSubscriber(modid = SyntheticOsmiumMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModItemColors {

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> {
            if (tintIndex != 1) {
                return 0xFFFFFF; // layer0(ベース)には色を付けない
            }
            // 現実時間を使って色相(hue)をぐるぐる回す→虹色に見える
            long time = System.currentTimeMillis() / 30L; // 数字を大きくすると変化がゆっくりになる
            float hue = (time % 360) / 360.0F;
            return Color.HSBtoRGB(hue, 1.0F, 1.0F);
        }, ModItems.SUPER_URANIUM.get(), ModItems.SUPER_URANIUM_SWORD.get(), ModItems.SUPER_HELMET.get(), ModItems.SUPER_CHESTPLATE.get(), ModItems.SUPER_LEGGINGS.get(), ModItems.SUPER_BOOTS.get());
    }
}
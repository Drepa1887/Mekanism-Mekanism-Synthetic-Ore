package com.Drepa1887.syntheticosmium.item;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class SuperArmorHelper {
    public static boolean isFullSetEquipped(Player player) {
        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack legs = player.getItemBySlot(EquipmentSlot.LEGS);
        ItemStack feet = player.getItemBySlot(EquipmentSlot.FEET);

        boolean validChest = chest.is(ModItems.SUPER_CHESTPLATE.get())
                || chest.is(ModItems.SUPER_JETPACK.get())
                || chest.is(ModItems.SUPER_ARMORED_JETPACK.get());

        return head.is(ModItems.SUPER_HELMET.get())
                && validChest
                && legs.is(ModItems.SUPER_LEGGINGS.get())
                && feet.is(ModItems.SUPER_BOOTS.get());
    }
}
package com.Drepa1887.syntheticosmium.item;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.ItemStack;

import java.awt.Color;

public class ItemSuperArmor extends ArmorItem implements DyeableLeatherItem {

    public ItemSuperArmor(ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    public boolean hasCustomColor(ItemStack stack) {
        System.out.println("hasCustomColorが呼ばれました: " + stack.getItem());
        return true; // 常に「色が付いている」扱いにする
    }

    @Override
    public int getColor(ItemStack stack) {
        System.out.println("getColorが呼ばれました: " + stack.getItem());
        return 0xFF0000;// テスト用に固定の赤にしてみる
    }


}
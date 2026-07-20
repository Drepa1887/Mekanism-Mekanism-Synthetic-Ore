package com.Drepa1887.syntheticosmium.item;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ItemSuperUranium extends Item {
    public ItemSuperUranium(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        // エンチャントがかかっているアイテムのような「キラキラ」演出を常に出す
        return true;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);

        // サーバー側だけで処理する(clientでやると変な挙動になるため)
        if (!level.isClientSide && entity instanceof Player player) {
            // slotIdが0〜8の間 = ホットバーに入っている
            boolean inHotbar = slotId >= 0 && slotId <= 8;
            if (inHotbar && level.getGameTime() % 20 == 0) { // 20tick = 1秒ごと
                player.hurt(player.damageSources().magic(), 1.0F); // 1.0F = ハート半分ダメージ
            }
        }
    }
}
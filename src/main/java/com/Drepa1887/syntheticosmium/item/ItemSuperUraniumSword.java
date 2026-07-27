package com.Drepa1887.syntheticosmium.item;

import mekanism.api.radiation.IRadiationManager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class ItemSuperUraniumSword extends SwordItem {

    private static final double HIT_RADIATION = 1.0;      // 殴った瞬間に与える放射線量
        // 持っているだけで周囲に与える量(1秒ごと)
    private static final double NEARBY_RADIUS = 5.0;       // 効果範囲(ブロック)

    public ItemSuperUraniumSword(Properties properties) {
        super(Tiers.NETHERITE, 91, -0.5F, properties);
    }


    }




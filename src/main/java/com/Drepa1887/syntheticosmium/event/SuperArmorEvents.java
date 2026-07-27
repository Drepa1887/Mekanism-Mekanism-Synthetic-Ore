package com.Drepa1887.syntheticosmium.event;

import com.Drepa1887.syntheticosmium.SyntheticOsmiumMod;
import com.Drepa1887.syntheticosmium.item.SuperArmorHelper;
import mekanism.api.radiation.IRadiationManager;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = SyntheticOsmiumMod.MODID)
public class SuperArmorEvents {

    // 落下ダメージ無効化
    @SubscribeEvent
    public static void onFall(LivingFallEvent event) {
        if (event.getEntity() instanceof Player player && SuperArmorHelper.isFullSetEquipped(player)) {
            event.setDamageMultiplier(0.0F);
        }
    }

    // 放射線ダメージ・射撃ダメージ無効化
    @SubscribeEvent
    public static void onDamage(LivingDamageEvent event) {
        if (event.getEntity() instanceof Player player && SuperArmorHelper.isFullSetEquipped(player)) {
            String sourceId = event.getSource().typeHolder().unwrapKey()
                    .map(key -> key.location().toString()).orElse("");
            boolean isRadiation = sourceId.contains("radiation");
            boolean isProjectile = event.getSource().is(net.minecraft.tags.DamageTypeTags.IS_PROJECTILE);

            if (isRadiation || isProjectile) {
                event.setCanceled(true);
            }
        }
    }

    // 毎tick処理: 発光・暗視・回復・周囲のMobへの放射線付与
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide) return;
        if (!SuperArmorHelper.isFullSetEquipped(player)) return;

        // 発光・暗視を継続的に付与
        player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 30, 0, false, false));
        player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 220, 0, false, false));

        // 放射線を浴びるほど回復する、というイメージで常時わずかに回復
        if (player.tickCount % 20 == 0) {
            player.heal(1.0F);
        }

        // 半径15ブロック以内の敵Mobに放射線を蓄積させる
        if (player.tickCount % 40 == 0) {
            AABB area = player.getBoundingBox().inflate(7.0);
            List<Monster> nearbyMonsters = player.level().getEntitiesOfClass(Monster.class, area);
            for (Monster monster : nearbyMonsters) {
                IRadiationManager.INSTANCE.radiate(monster, 0.005);
            }
        }
    }
}
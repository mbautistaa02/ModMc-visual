package com.example.item;

import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class BolilloItem extends Item {

    public BolilloItem(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        // 1. Empuje fuerte (~10 bloques hacia donde mira el atacante)
        double fuerzaHorizontal = 2.4;
        double dx = -Mth.sin(attacker.getYRot() * Mth.DEG_TO_RAD) * fuerzaHorizontal;
        double dz = Mth.cos(attacker.getYRot() * Mth.DEG_TO_RAD) * fuerzaHorizontal;
        target.push(dx, 0.45, dz);

        // 2. Efecto de aturdimiento por 3 segundos (60 ticks)
        int duracionStun = 60;
        target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, duracionStun, 255, false, true));
        target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, duracionStun, 255, false, false));
        target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, duracionStun, 0, false, false));

        super.hurtEnemy(stack, target, attacker);
    }
}
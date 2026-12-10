
package com.example.entity;

import com.example.item.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import com.example.entity.GasEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import com.example.sound.ModSounds;

public class GasPotionEntity extends ThrowableItemProjectile {

    public GasPotionEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public GasPotionEntity(Level level, double x, double y, double z, ItemStack itemStack) {
        super(ModEntities.GAS_POTION, x, y, z, level, itemStack);
    }

    public GasPotionEntity(Level level, LivingEntity owner, ItemStack itemStack) {
        super(ModEntities.GAS_POTION, owner, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.GAS_POTION;
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);

        if (!level().isClientSide()) {
            level().playSound(
                    null,
                    blockPosition(),
                    ModSounds.GAS_EXPLODE,
                    SoundSource.NEUTRAL,
                    1.0F,
                    1.0F
            );
            GasEffectCloud cloud = new GasEffectCloud(
                    level(),
                    getX(),
                    getY(),
                    getZ()
            );

            cloud.setRadius(2.5F);
            cloud.setDuration(160);
            cloud.setWaitTime(0);
            cloud.setRadiusPerTick(-2.5F / 160.0F);
            cloud.setCustomParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE);
            // Lentitud II durante 5 segundos
            cloud.addEffect(new MobEffectInstance(
                    MobEffects.SLOWNESS,
                    100,
                    1
            ));

            // Ceguera durante 10 segundos
            cloud.addEffect(new MobEffectInstance(
                    MobEffects.BLINDNESS,
                    60,
                    0
            ));

            level().addFreshEntity(cloud);

            discard();
        }
    }
}

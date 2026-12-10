
package com.example.entity;

import com.example.sound.ModSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import static net.minecraft.world.level.block.entity.BeaconBlockEntity.playSound;

public class TanquetaEntity extends PathfinderMob {

    private int spawnTimer = 0;

    public TanquetaEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void tick() {
        super.tick();

        if (level().isClientSide()) {
            return;
        }

        Player player = level().getNearestPlayer(this, 20.0);

        if (player == null) {
            spawnTimer = 0;
            return;
        }

        spawnTimer++;

        if (spawnTimer >= 200) {
            spawnTimer = 0;

            UnidadEnemigaEntity unidad = new UnidadEnemigaEntity(
                    ModEntities.UNIDAD_ENEMIGA,
                    level()
            );

            unidad.setPos(getX() + 2, getY(), getZ());
            unidad.setYRot(getYRot());

            level().addFreshEntity(unidad);
        }
    }

    public static AttributeSupplier.Builder createTanquetaAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.0);
    }
    @Override
    protected void actuallyHurt(
            ServerLevel serverLevel,
            net.minecraft.world.damagesource.DamageSource damageSource,
            float damage
    ) {
        super.actuallyHurt(serverLevel, damageSource, damage);

        playSound(ModSounds.TANK_HIT, 0.5F, 1.0F);
    }
}

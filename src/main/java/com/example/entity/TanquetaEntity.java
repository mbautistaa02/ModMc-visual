package com.example.entity;

import com.example.item.ModItems;
import com.example.sound.ModSounds;
import java.util.EnumSet;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TanquetaEntity extends PathfinderMob {

    private int spawnTimer = 0;
    private final ServerBossEvent bossEvent;

    public TanquetaEntity(EntityType<? extends TanquetaEntity> type, Level level) {
        super(type, level);
        this.bossEvent = new ServerBossEvent(
                this.getUUID(),
                Component.literal("Tanqueta del Esmad"),
                BossEvent.BossBarColor.BLUE,
                BossEvent.BossBarOverlay.PROGRESS
        );
    }

    public static AttributeSupplier.Builder createTanquetaAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.STEP_HEIGHT, 1.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new EmbestirGoal());
        this.goalSelector.addGoal(2, new RetrocederGoal());
        this.goalSelector.addGoal(3, new AcercarseGoal());
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 10.0F));
    }

    @Override
    public void tick() {
        super.tick();

        if (level().isClientSide()) {
            return;
        }

        // Sincroniza la barra de jefe con la vida actual en cada tick
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());

        // Detecta al jugador en un radio de 20 bloques para generar enemigos
        Player player = level().getNearestPlayer(this, 20.0);

        if (player == null) {
            spawnTimer = 0;
            return;
        }

        spawnTimer++;

        if (spawnTimer >= 200) { // Cada 10 segundos (200 ticks)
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

    @Override
    protected void actuallyHurt(ServerLevel serverLevel, DamageSource damageSource, float damage) {
        super.actuallyHurt(serverLevel, damageSource, damage);

        level().playSound(
                null,
                blockPosition(),
                ModSounds.TANK_HIT,
                SoundSource.HOSTILE,
                0.5F,
                1.0F
        );
    }

    @Override
    public void die(DamageSource damageSource) {
        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.playSound(
                    null,
                    blockPosition(),
                    ModSounds.TANK_DIES,
                    SoundSource.HOSTILE,
                    1.0F,
                    1.0F
            );

            this.spawnAtLocation(serverLevel, new ItemStack(ModItems.BOLILLO));
        }

        super.die(damageSource);
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    // Verdadero si se está moviendo en sentido contrario al que mira
    public boolean isReversing() {
        double dx = this.getX() - this.xo;
        double dz = this.getZ() - this.zo;
        float angulo = this.yBodyRot * Mth.DEG_TO_RAD;
        return -Mth.sin(angulo) * dx + Mth.cos(angulo) * dz < -0.001;
    }

    // Cada ~20 segundos embiste al jugador y lo lanza por los aires al atropellarlo
    private class EmbestirGoal extends Goal {
        private Player objetivo;
        private int duracionMax;
        private int siguienteEmbestida = 100; // Primera embestida a los 5s de aparecer
        private boolean atropellado;

        EmbestirGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (tickCount < siguienteEmbestida) return false;
            objetivo = level().getNearestPlayer(TanquetaEntity.this, 30.0);
            return objetivo != null && objetivo.isAlive() && !objetivo.isSpectator();
        }

        @Override
        public boolean canContinueToUse() {
            return !atropellado && objetivo != null && objetivo.isAlive() && duracionMax > 0;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            duracionMax = 120; // Máximo 6 segundos persiguiendo
            atropellado = false;
            level().playSound(null, blockPosition(), ModSounds.TANK_HIT, SoundSource.HOSTILE, 1.0F, 1.4F);
        }

        @Override
        public void tick() {
            duracionMax--;

            getLookControl().setLookAt(objetivo, 30.0F, 30.0F);
            getNavigation().moveTo(objetivo, 1.6);
            getMoveControl().setWantedPosition(objetivo.getX(), objetivo.getY(), objetivo.getZ(), 1.6);

            if (getBoundingBox().inflate(0.6).intersects(objetivo.getBoundingBox())) {
                atropellado = true;

                double dx = objetivo.getX() - getX();
                double dz = objetivo.getZ() - getZ();
                double dist = Math.sqrt(dx * dx + dz * dz);
                if (dist > 0.001) {
                    dx /= dist;
                    dz /= dist;
                } else {
                    float yaw = getYRot() * Mth.DEG_TO_RAD;
                    dx = -Mth.sin(yaw);
                    dz = Mth.cos(yaw);
                }

                // 1. Aplica el daño primero (en Supervivencia/Aventura)
                if (level() instanceof ServerLevel serverLevel) {
                    objetivo.hurtServer(serverLevel, damageSources().mobAttack(TanquetaEntity.this), 6.0F);
                    serverLevel.playSound(
                            null,
                            blockPosition(),
                            ModSounds.TANK_HIT,
                            SoundSource.HOSTILE,
                            1.0F,
                            0.7F
                    );
                }

                // 2. Lanza al jugador por los aires y sincroniza su velocidad con el cliente
                objetivo.setDeltaMovement(dx * 1.6, 1.05, dz * 1.6);
                if (objetivo instanceof ServerPlayer serverPlayer) {
                    serverPlayer.connection.send(new ClientboundSetEntityMotionPacket(serverPlayer));
                }
            }
        }

        @Override
        public void stop() {
            getNavigation().stop();
            siguienteEmbestida = tickCount + 400; // Cooldown de 20 segundos
        }
    }

    // Cada cierto tiempo se acerca al jugador y se detiene a unos 7 bloques
    private class AcercarseGoal extends Goal {
        private Player jugador;
        private int tiempo;
        private int siguiente;

        AcercarseGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (tickCount < siguiente) return false;
            jugador = level().getNearestPlayer(TanquetaEntity.this, 24.0);
            return jugador != null && distanceTo(jugador) > 9.0F;
        }

        @Override
        public boolean canContinueToUse() {
            return jugador.isAlive() && tiempo > 0 && distanceTo(jugador) > 7.0F;
        }

        @Override
        public void start() {
            tiempo = 100;
        }

        @Override
        public void tick() {
            tiempo--;
            getLookControl().setLookAt(jugador);
            getNavigation().moveTo(jugador, 1.0);
        }

        @Override
        public void stop() {
            getNavigation().stop();
            siguiente = tickCount + 200 + getRandom().nextInt(300);
        }
    }

    // Si el jugador se pone muy cerca, da marcha atrás
    private class RetrocederGoal extends Goal {
        private Player jugador;

        RetrocederGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            jugador = level().getNearestPlayer(TanquetaEntity.this, 5.0);
            return jugador != null;
        }

        @Override
        public boolean canContinueToUse() {
            return jugador.isAlive() && !jugador.isSpectator() && distanceTo(jugador) < 7.0F;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            getNavigation().stop();
        }

        @Override
        public void tick() {
            lookAt(jugador, 10.0F, 10.0F);
            getMoveControl().strafe(-0.8F, 0.0F);
        }
    }
}
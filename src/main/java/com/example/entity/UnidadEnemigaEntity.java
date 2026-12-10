package com.example.entity;

import com.example.item.ModItems;
import com.example.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;

public class UnidadEnemigaEntity extends PathfinderMob implements RangedAttackMob {

    private int contadorRadio = 0;
    private int intervaloRadio = 200 + random.nextInt(201);
    private boolean sonidoAparicionReproducido = false;

    public UnidadEnemigaEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new RangedAttackGoal(this, 1.0, 40, 12.0F));
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 12.0F));

        this.targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(this, Player.class, true)
        );
    }

    @Override
    public void performRangedAttack(LivingEntity target, float velocity) {
        if (level().isClientSide()) {
            return;
        }

        if (target instanceof Player player && jugadorProtegido(player)) {
            return;
        }

        GasPotionEntity potion = new GasPotionEntity(
                level(),
                this,
                new ItemStack(ModItems.GAS_POTION)
        );

        double dx = target.getX() - getX();
        double dy = target.getY(0.5) - potion.getY();
        double dz = target.getZ() - getZ();
        double horizontalDistance = Math.sqrt(dx * dx + dz * dz);

        potion.shoot(
                dx,
                dy + horizontalDistance * 0.2,
                dz,
                1.2F,
                6.0F
        );

        level().addFreshEntity(potion);
    }

    private boolean jugadorProtegido(Player player) {
        BlockPos center = player.blockPosition();

        for (BlockPos pos : BlockPos.betweenClosed(
                center.offset(-5, -2, -5),
                center.offset(5, 2, 5)
        )) {
            var state = level().getBlockState(pos);

            if ((state.is(Blocks.CAMPFIRE) || state.is(Blocks.SOUL_CAMPFIRE))
                    && state.getValue(CampfireBlock.LIT)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        if (target instanceof Player player && jugadorProtegido(player)) {
            return false;
        }

        return super.canAttack(target);
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effectInstance) {
        if (effectInstance.is(MobEffects.SLOWNESS) || effectInstance.is(MobEffects.BLINDNESS)) {
            return false;
        }
        return super.canBeAffected(effectInstance);
    }

    @Override
    public void tick() {
        super.tick();

        if (getTarget() instanceof Player player && jugadorProtegido(player)) {
            setTarget(null);
        }

        if (!level().isClientSide() && !sonidoAparicionReproducido) {
            playSound(ModSounds.SMAD_APPEARS, 1.0F, 1.0F);
            sonidoAparicionReproducido = true;
        }

        if (!level().isClientSide() && isAlive()) {
            contadorRadio++;

            if (contadorRadio >= intervaloRadio) {
                playSound(ModSounds.SMAD_TALKS, 0.4F, 1.0F);

                contadorRadio = 0;
                intervaloRadio = 200 + random.nextInt(201);
            }
        }
    }

    @Override
    public void die(DamageSource damageSource) {
        if (!level().isClientSide()) {
            playSound(ModSounds.SMAD_DIES, 1.0F, 1.0F);
        }

        super.die(damageSource);
    }
}
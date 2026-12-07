
package com.example.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;

public class GasEffectCloud extends AreaEffectCloud {

    public GasEffectCloud(Level level, double x, double y, double z) {
        super(level, x, y, z);
    }

    @Override
    public void tick() {
        super.tick();

        if (!level().isClientSide()) {
            for (LivingEntity entity : level().getEntitiesOfClass(
                    LivingEntity.class,
                    getBoundingBox().inflate(1.0)
            )) {
                if (nearLitCampfire(entity)) {
                    entity.removeEffect(MobEffects.SLOWNESS);
                    entity.removeEffect(MobEffects.BLINDNESS);
                }
            }
        }
    }

    private boolean nearLitCampfire(LivingEntity entity) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int x = -2; x <= 2; x++) {
            for (int y = -2; y <= 2; y++) {
                for (int z = -2; z <= 2; z++) {
                    pos.set(
                            entity.getBlockX() + x,
                            entity.getBlockY() + y,
                            entity.getBlockZ() + z
                    );

                    var state = level().getBlockState(pos);

                    if (state.getBlock() instanceof CampfireBlock
                            && state.getValue(CampfireBlock.LIT)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}

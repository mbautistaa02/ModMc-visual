
package com.example.entity;

import com.example.VisualMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;

public class ModEntities {

    private static final ResourceKey<EntityType<?>> GAS_POTION_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, VisualMod.id("gas_potion"));

    public static final EntityType<GasPotionEntity> GAS_POTION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    GAS_POTION_KEY,
                    EntityType.Builder.<GasPotionEntity>of(
                                    GasPotionEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(0.25f, 0.25f)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .build(GAS_POTION_KEY)
            );

    public static void initialize() {
    }
}

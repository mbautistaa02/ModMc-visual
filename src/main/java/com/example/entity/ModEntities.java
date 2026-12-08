package com.example.entity;

import com.example.VisualMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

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

    private static final ResourceKey<EntityType<?>> TANQUETA_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, VisualMod.id("tanqueta"));

    public static final EntityType<TanquetaEntity> TANQUETA =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    TANQUETA_KEY,
                    EntityType.Builder.of(
                                    TanquetaEntity::new,
                                    MobCategory.CREATURE
                            )
                            .sized(0.9f, 0.9f)
                            .clientTrackingRange(8)
                            .build(TANQUETA_KEY)
            );
    private static final ResourceKey<EntityType<?>> UNIDAD_ENEMIGA_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, VisualMod.id("unidad_enemiga"));

    public static final EntityType<UnidadEnemigaEntity> UNIDAD_ENEMIGA =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    UNIDAD_ENEMIGA_KEY,
                    EntityType.Builder.of(
                                    UnidadEnemigaEntity::new,
                                    MobCategory.MONSTER
                            )
                            .sized(0.6f, 1.8f)
                            .clientTrackingRange(8)
                            .build(UNIDAD_ENEMIGA_KEY)
            );

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(
                TANQUETA,
                TanquetaEntity.createTanquetaAttributes()
        );
        FabricDefaultAttributeRegistry.register(
                UNIDAD_ENEMIGA,
                UnidadEnemigaEntity.createAttributes()
        );
    }

}


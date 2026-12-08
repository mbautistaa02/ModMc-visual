package com.example;

import com.example.entity.ModEntities;
import com.example.entity.TanquetaRenderer;
import com.example.entity.model.Tanqueta;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.FallingBlockRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import com.example.entity.TanquetaRenderer;
import com.example.entity.model.Tanqueta;
import com.example.entity.UnidadEnemigaRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import com.example.entity.model.UnidadEnemiga;

public class VisualModClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        EntityRenderers.register(
                ModEntities.GAS_POTION,
                ThrownItemRenderer::new
        );
        ModelLayerRegistry.registerModelLayer(
                TanquetaRenderer.LAYER_LOCATION,
                Tanqueta::createBodyLayer
        );
        EntityRenderers.register(
                ModEntities.TANQUETA,
                TanquetaRenderer::new
        );
        ModelLayerRegistry.registerModelLayer(
                UnidadEnemigaRenderer.LAYER_LOCATION,
                UnidadEnemiga::createBodyLayer
        );

        EntityRenderers.register(
                ModEntities.UNIDAD_ENEMIGA,
                UnidadEnemigaRenderer::new
        );
    }
}
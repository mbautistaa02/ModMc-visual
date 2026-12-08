package com.example.entity;

import com.example.VisualMod;
import com.example.entity.model.Tanqueta;
import com.example.entity.TanquetaRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class TanquetaRenderer extends MobRenderer<TanquetaEntity, TanquetaRenderState, Tanqueta> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(VisualMod.id("tanqueta"), "main");

    public TanquetaRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new Tanqueta(context.bakeLayer(LAYER_LOCATION)),
                0.5f
        );
    }

    @Override
    public TanquetaRenderState createRenderState() {
        return new TanquetaRenderState();
    }

    @Override
    public Identifier getTextureLocation(TanquetaRenderState state) {
        return VisualMod.id("textures/entity/tanqueta.png");
    }
}
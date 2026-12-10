package com.example.entity;

import com.example.VisualMod;
import com.example.entity.model.UnidadEnemiga;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class UnidadEnemigaRenderer extends MobRenderer<
        UnidadEnemigaEntity,
        UnidadEnemigaRenderState,
        com.example.entity.model.UnidadEnemiga
        > {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(VisualMod.id("unidad_enemiga"), "main");

    public UnidadEnemigaRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new UnidadEnemiga(context.bakeLayer(LAYER_LOCATION)),
                0.5f
        );
    }

    @Override
    public UnidadEnemigaRenderState createRenderState() {
        return new UnidadEnemigaRenderState();
    }

    @Override
    public Identifier getTextureLocation(UnidadEnemigaRenderState state) {
        return VisualMod.id("textures/entity/unidad_enemiga.png");
    }

    @Override
    protected RenderType getRenderType(UnidadEnemigaRenderState state, boolean bodyVisible, boolean translucent, boolean showOutline) {
        if (!bodyVisible && !translucent) {
            return super.getRenderType(state, bodyVisible, translucent, showOutline);
        }
        return RenderTypes.entityTranslucent(this.getTextureLocation(state));
    }
}
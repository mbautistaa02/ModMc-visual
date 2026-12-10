package com.example.entity;

import com.example.VisualMod;
import com.example.entity.model.Tanqueta;
import com.example.entity.TanquetaRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import org.joml.Matrix4f;

public class TanquetaRenderer extends MobRenderer<TanquetaEntity, TanquetaRenderState, Tanqueta> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(VisualMod.id("tanqueta"), "main");

    public TanquetaRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new Tanqueta(context.bakeLayer(LAYER_LOCATION)),
                2.5f // Sombra
        );
    }

    @Override
    public TanquetaRenderState createRenderState() {
        return new TanquetaRenderState();
    }

    @Override
    public void extractRenderState(TanquetaEntity entity, TanquetaRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.reversing = entity.isReversing();
    }

    @Override
    public Identifier getTextureLocation(TanquetaRenderState state) {
        return VisualMod.id("textures/entity/tanqueta.png");
    }

    @Override
    protected void setupRotations(TanquetaRenderState state, PoseStack poseStack, float bodyRot, float scale) {
        super.setupRotations(state, poseStack, bodyRot, scale);
        poseStack.mulPose(new Matrix4f().rotateY((float) Math.PI));
        poseStack.translate(1F, 0.0F, 0.0F);
    }
}
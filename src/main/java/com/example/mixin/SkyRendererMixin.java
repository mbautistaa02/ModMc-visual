package com.example.mixin;

import com.example.entity.TanquetaEntity;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkyRenderer.class)
public class SkyRendererMixin {

    private static float skyTransition;

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void visualmod$changeSkyWhileTanquetaExists(
            ClientLevel level,
            float tickProgress,
            Camera camera,
            SkyRenderState state,
            CallbackInfo ci
    ) {
        boolean tanquetaExiste = false;

        for (var entity : level.entitiesForRendering()) {
            if (entity instanceof TanquetaEntity) {
                tanquetaExiste = true;
                break;
            }
        }

        float objetivo = tanquetaExiste ? 1.0F : 0.0F;
        if (skyTransition < objetivo) {
            skyTransition = Math.min(objetivo, skyTransition + 0.005F);
        } else if (skyTransition > objetivo) {
            skyTransition = Math.max(objetivo, skyTransition - 0.005F);
        }

        if (skyTransition <= 0.0F) {
            return;
        }

        float rojoOriginal = state.skyColor.x();
        float verdeOriginal = state.skyColor.y();
        float azulOriginal = state.skyColor.z();

        state.skyColor = new Vector3f(
                rojoOriginal + (0.55F - rojoOriginal) * skyTransition,
                verdeOriginal + (0.12F - verdeOriginal) * skyTransition,
                azulOriginal + (0.08F - azulOriginal) * skyTransition
        );
    }
}

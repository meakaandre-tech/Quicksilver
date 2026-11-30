package com.meakaandre.quicksilver.mixin.look;

import com.meakaandre.quicksilver.look.ShaderLook;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Package 14: the sky as the game works it out for the frame (the sun's and moon's angles, the sky's colour, the sunset's
 * colour, the rain's dimming, which sky the dimension has), for the shader look's sun direction, glint, shadows and sky.
 */
@Mixin(SkyRenderer.class)
public abstract class SkyStateLookMixin {
    @Inject(method = "extractRenderState", at = @At("RETURN"), require = 0)
    private void quicksilver$skyState(ClientLevel level, float partialTick, Camera camera, SkyRenderState state, CallbackInfo ci) {
        if (ShaderLook.sky()) {
            // package 14, the look's sky (Fast): the game's own sky drawn in richer colours, at no cost (a pass over the
            // sky's pixels cost 5% on the old-GPU profile): a deeper blue by day, warmer and stronger sunrises and sunsets;
            // a colour scaled down stays dark at night, and the clouds keep their own colour
            if (state.skyColor != null) {
                state.skyColor = new org.joml.Vector3f(state.skyColor.x() * 0.90f, state.skyColor.y() * 0.96f, Math.min(1f, state.skyColor.z() * 1.06f));
            }
            if (state.sunriseAndSunsetColor != null) {
                var c = state.sunriseAndSunsetColor;
                state.sunriseAndSunsetColor = new org.joml.Vector4f(c.x(), c.y() * 0.88f, c.z() * 0.80f, Math.min(1f, c.w() * 1.3f));
            }
        }
        // nothing kept while neither the look nor light glow is on (the review of package 14: no work per frame then)
        if (ShaderLook.level() == 0 && !com.meakaandre.quicksilver.look.LightGlow.on()) return;
        ShaderLook.sky(state.sunAngle, state.moonAngle, state.skyColor, state.sunriseAndSunsetColor, state.rainBrightness,
            String.valueOf(state.skybox));
    }
}

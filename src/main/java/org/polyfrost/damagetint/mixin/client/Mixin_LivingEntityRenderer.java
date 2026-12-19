package org.polyfrost.damagetint.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
//? if >1.8.9 && <1.21.4
//import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
//? if >=1.21.4 {
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
//?}
import net.minecraft.world.entity.LivingEntity;
//? if >=1.21.4 {
import org.polyfrost.damagetint.client.utils.DamageTintRenderState;
//?}
//? if <1.21.4 {
/*import org.polyfrost.damagetint.client.utils.DamageVariantTracker;
import org.polyfrost.damagetint.client.utils.TintFade;
*///?}
//? if >1.8.9
import org.polyfrost.damagetint.client.utils.OverlayCoords;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if =1.8.9 {
/*import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.polyfrost.damagetint.client.DamageTintConfig;
import org.polyfrost.damagetint.client.utils.ArgentumInstancing;
import org.polyfrost.damagetint.client.utils.CeraShaders;
import org.polyfrost.damagetint.client.utils.TintBlendMode;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.nio.FloatBuffer;
*///?}

@Mixin(LivingEntityRenderer.class)
public class Mixin_LivingEntityRenderer {

    //? if >=1.21.4 {
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V", at = @At("HEAD"))
    private void damageTint$extractRenderState(LivingEntity entity, LivingEntityRenderState state, float partialTick, CallbackInfo ci) {
        ((DamageTintRenderState) state).damageTint$extract(entity, partialTick);
    }

    @ModifyReturnValue(method = "getOverlayCoords", at = @At("RETURN"))
    private static int damageTint$getOverlayCoords(int original, LivingEntityRenderState state) {
        DamageTintRenderState data = (DamageTintRenderState) state;
        return OverlayCoords.of(original, state.hasRedOverlay, data.damageTint$getStrength(), data.damageTint$getVariant());
    }
    //?} elif >1.8.9 {
    /*@ModifyReturnValue(method = "getOverlayCoords", at = @At("RETURN"))
    private static int damageTint$getOverlayCoords(int original, LivingEntity entity) {
        float partialTick = Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false);
        return OverlayCoords.of(original, entity.hurtTime > 0 || entity.deathTime > 0, TintFade.strength(entity, partialTick), DamageVariantTracker.get(entity));
    }
    *///?} else {
    /*@Shadow
    protected FloatBuffer tintBuffer;

    @Inject(
            method = "setupOverlayColor(Lnet/minecraft/world/entity/LivingEntity;FZ)Z",
            at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glTexEnv(IILjava/nio/FloatBuffer;)V")
    )
    private void damageTint$modifyTint(LivingEntity entity, float tickDelta, boolean alwaysRender, CallbackInfoReturnable<Boolean> cir) {
        if (!DamageTintConfig.enabled || (entity.hurtTime == 0 && entity.deathTime == 0)) {
            return;
        }

        int argb = DamageTintConfig.colorFor(DamageVariantTracker.get(entity)).getArgb();
        float alpha = (argb >>> 24) / 255.0f * TintFade.strength(entity, tickDelta);
        float r = (argb >> 16 & 0xFF) / 255.0f;
        float g = (argb >> 8 & 0xFF) / 255.0f;
        float b = (argb & 0xFF) / 255.0f;

        int env = GL11.GL_TEXTURE_ENV;
        TintBlendMode mode = TintBlendMode.of(DamageTintConfig.blendMode);
        // Cera and Argentum skip the texture environment and read the color straight from tintBuffer, so only Normal's values work
        if (mode != TintBlendMode.NORMAL && (CeraShaders.active() || ArgentumInstancing.releaseTinted())) {
            mode = TintBlendMode.NORMAL;
        }
        switch (mode) {
            case ADDITIVE -> {
                GL11.glTexEnvi(env, GL13.GL_COMBINE_RGB, GL11.GL_ADD);
                r *= alpha;
                g *= alpha;
                b *= alpha;
            }
            case MULTIPLY -> {
                GL11.glTexEnvi(env, GL13.GL_COMBINE_RGB, GL11.GL_MODULATE);
                r = 1.0f - alpha + r * alpha;
                g = 1.0f - alpha + g * alpha;
                b = 1.0f - alpha + b * alpha;
            }
            case SCREEN -> {
                GL11.glTexEnvi(env, GL13.GL_OPERAND0_RGB, GL11.GL_ONE_MINUS_SRC_ALPHA);
                GL11.glTexEnvi(env, GL13.GL_OPERAND2_RGB, GL11.GL_SRC_COLOR);
                r *= alpha;
                g *= alpha;
                b *= alpha;
                alpha = 0.0f;
            }
            case SUBTRACT -> {
                GL11.glTexEnvi(env, GL13.GL_COMBINE_RGB, GL13.GL_SUBTRACT);
                GL11.glTexEnvi(env, GL13.GL_SOURCE0_RGB, GL13.GL_PREVIOUS);
                GL11.glTexEnvi(env, GL13.GL_SOURCE1_RGB, GL13.GL_CONSTANT);
                r *= alpha;
                g *= alpha;
                b *= alpha;
            }
            case INVERT -> {
                GL11.glTexEnvi(env, GL13.GL_SOURCE0_RGB, GL13.GL_PREVIOUS);
                GL11.glTexEnvi(env, GL13.GL_OPERAND0_RGB, GL11.GL_ONE_MINUS_SRC_COLOR);
            }
            default -> {
            }
        }

        this.tintBuffer.put(0, r);
        this.tintBuffer.put(1, g);
        this.tintBuffer.put(2, b);
        this.tintBuffer.put(3, alpha);
    }
    *///?}
}

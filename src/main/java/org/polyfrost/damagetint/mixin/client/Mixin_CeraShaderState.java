package org.polyfrost.damagetint.mixin.client;

//? if =1.8.9 {
/*import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.damagetint.client.utils.CeraOverlayContext;
import org.polyfrost.damagetint.client.utils.TintColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.ventooth.swansong.shader.ShaderState", remap = false)
public abstract class Mixin_CeraShaderState {

    @Shadow
    public abstract void updateEntityColor(double r, double g, double b, double a);

    @Inject(method = "updateEntityColor(DDDD)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void damageTint$applyTint(double r, double g, double b, double a, CallbackInfo ci) {
        LivingEntity entity = CeraOverlayContext.entity;
        if (entity == null || a <= 0.0) {
            return;
        }

        float[] tint = TintColor.of(entity);
        if (tint == null) {
            return;
        }

        ci.cancel();
        CeraOverlayContext.entity = null;
        try {
            updateEntityColor(tint[0], tint[1], tint[2], tint[3]);
        } finally {
            CeraOverlayContext.entity = entity;
        }
    }
}
*///?}

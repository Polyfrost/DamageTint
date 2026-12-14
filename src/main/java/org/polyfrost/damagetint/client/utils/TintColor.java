package org.polyfrost.damagetint.client.utils;

//? if =1.8.9 {
/*import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.damagetint.client.DamageTintConfig;

public final class TintColor {

    private TintColor() {
    }

    public static float[] of(LivingEntity entity) {
        if (!DamageTintConfig.enabled || entity.hurtTime == 0 && entity.deathTime == 0) {
            return null;
        }

        int argb = DamageTintConfig.colorFor(DamageVariantTracker.get(entity)).getArgb();
        float alpha = (argb >>> 24) / 255.0f;
        float r = (argb >> 16 & 0xFF) / 255.0f;
        float g = (argb >> 8 & 0xFF) / 255.0f;
        float b = (argb & 0xFF) / 255.0f;

        if (DamageTintConfig.fade) {
            if (entity.deathTime > 0 && DamageTintConfig.fadeDeath) {
                alpha *= Math.clamp(1.0f - entity.deathTime / DamageTintConfig.fadeDuration, 0.0f, 1.0f);
            } else if (entity.deathTime == 0) {
                alpha *= Math.clamp(entity.hurtTime / DamageTintConfig.fadeDuration, 0.0f, 1.0f);
            }
        }

        return new float[]{r, g, b, alpha};
    }
}
*///?}

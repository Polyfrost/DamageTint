package org.polyfrost.damagetint.client.utils;

import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.damagetint.client.DamageTintConfig;

public final class TintFade {
    public static final int HURT_TICKS = 10;

    public static float previewPartialTick = Float.NaN;

    private TintFade() {
    }

    public static float strength(LivingEntity entity, float partialTick) {
        float partial = Float.isNaN(previewPartialTick) ? partialTick : previewPartialTick;
        boolean perTick = DamageTintConfig.fadeSmoothing == 1;
        return strength(
                perTick ? entity.hurtTime : entity.hurtTime - partial,
                entity.deathTime > 0 ? perTick ? entity.deathTime : entity.deathTime - 1 + partial : -1,
                DamageTintConfig.fadeIn ? DamageTintConfig.fadeInDuration : 0,
                DamageTintConfig.fade ? DamageTintConfig.fadeDuration : 0,
                DamageTintConfig.fadeDeath
        );
    }

    public static float strength(float hurt, float death, float fadeIn, float fadeOut, boolean fadeDeath) {
        float strength = fadeIn > 0 && hurt > 0 ? Math.clamp((HURT_TICKS - hurt) / fadeIn, 0.0f, 1.0f) : 1.0f;
        if (fadeOut <= 0) {
            return strength;
        }
        if (death >= 0) {
            return fadeDeath ? strength * Math.clamp(1.0f - death / fadeOut, 0.0f, 1.0f) : strength;
        }
        return strength * Math.clamp(hurt / Math.min(fadeOut, HURT_TICKS - fadeIn), 0.0f, 1.0f);
    }
}

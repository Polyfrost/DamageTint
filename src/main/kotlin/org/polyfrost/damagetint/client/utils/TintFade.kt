package org.polyfrost.damagetint.client.utils

import net.minecraft.world.entity.LivingEntity
import org.polyfrost.damagetint.client.DamageTintConfig

object TintFade {
    const val HURT_TICKS = 10

    @JvmField
    var previewPartialTick = Float.NaN

    @JvmStatic
    fun strength(entity: LivingEntity, partialTick: Float): Float {
        val partial = if (previewPartialTick.isNaN()) partialTick else previewPartialTick
        val perTick = DamageTintConfig.fadeSmoothing == 1
        return strength(
            hurt = if (perTick) entity.hurtTime.toFloat() else entity.hurtTime - partial,
            death = when {
                entity.deathTime <= 0 -> -1f
                perTick -> entity.deathTime.toFloat()
                else -> entity.deathTime - 1 + partial
            },
            fadeIn = if (DamageTintConfig.fadeIn) DamageTintConfig.fadeInDuration else 0f,
            fadeOut = if (DamageTintConfig.fade) DamageTintConfig.fadeDuration else 0f,
            fadeDeath = DamageTintConfig.fadeDeath,
        )
    }

    private fun strength(hurt: Float, death: Float, fadeIn: Float, fadeOut: Float, fadeDeath: Boolean): Float {
        val strength = if (fadeIn > 0 && hurt > 0) Math.clamp((HURT_TICKS - hurt) / fadeIn, 0.0f, 1.0f) else 1.0f
        if (fadeOut <= 0) {
            return strength
        }
        if (death >= 0) {
            return if (fadeDeath) strength * Math.clamp(1.0f - death / fadeOut, 0.0f, 1.0f) else strength
        }
        return strength * Math.clamp(hurt / Math.min(fadeOut, HURT_TICKS - fadeIn), 0.0f, 1.0f)
    }
}

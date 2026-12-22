package org.polyfrost.damagetint.client.utils

//? if >1.8.9 {
import net.minecraft.client.renderer.texture.OverlayTexture
import org.polyfrost.damagetint.client.DamageTintConfig

object OverlayCoords {
    private const val WIDTH = 16
    private const val TEXELS = WIDTH * 8
    private const val VANILLA_ROW_START = WIDTH * OverlayTexture.RED_OVERLAY_V
    private const val FADE_TEXELS = TEXELS - WIDTH

    @JvmField
    val VARIANTS = DamageVariant.BLOCK.ordinal

    @JvmStatic
    fun of(original: Int, hasRedOverlay: Boolean, strength: Float, variant: DamageVariant): Int {
        val separateColors = DamageTintConfig.DamageTypeColors.enabled
        if (!DamageTintConfig.enabled || !hasRedOverlay || (strength >= 1.0f && !separateColors)) {
            return original
        }

        val texel = if (separateColors) texel(strength, variant.ordinal, VARIANTS) else texel(strength, 0, 1)
        return OverlayTexture.pack(texel % WIDTH, texel / WIDTH)
    }

    private fun texel(strength: Float, color: Int, colors: Int): Int {
        val steps = FADE_TEXELS / colors
        return skipVanillaRow(color * steps + Math.round((1.0f - strength) * (steps - 1)))
    }

    fun texels(colors: IntArray): IntArray {
        val texels = IntArray(TEXELS)
        texels.fill(colors[0])
        val steps = FADE_TEXELS / colors.size
        for (i in 0 until FADE_TEXELS) {
            val argb = colors[i / steps]
            val strength = 1.0f - i % steps / (steps - 1.0f)
            texels[skipVanillaRow(i)] = (Math.round((argb ushr 24) * strength) shl 24) or (argb and 0xFFFFFF)
        }
        return texels
    }

    private fun skipVanillaRow(index: Int): Int = if (index < VANILLA_ROW_START) index else index + WIDTH
}
//?}

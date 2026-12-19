package org.polyfrost.damagetint.client.utils;

//? if >1.8.9 {
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.polyfrost.damagetint.client.DamageTintConfig;

import java.util.Arrays;

public final class OverlayCoords {
    private static final int WIDTH = 16;
    private static final int TEXELS = WIDTH * 8;
    private static final int VANILLA_ROW_START = WIDTH * OverlayTexture.RED_OVERLAY_V;
    private static final int FADE_TEXELS = TEXELS - WIDTH;

    public static final int VARIANTS = DamageVariant.BLOCK.ordinal();

    private OverlayCoords() {
    }

    public static int of(int original, boolean hasRedOverlay, float strength, DamageVariant variant) {
        boolean separateColors = DamageTintConfig.DamageTypeColors.enabled;
        if (!DamageTintConfig.enabled || !hasRedOverlay || (strength >= 1.0f && !separateColors)) {
            return original;
        }

        int texel = separateColors ? texel(strength, variant.ordinal(), VARIANTS) : texel(strength, 0, 1);
        return OverlayTexture.pack(texel % WIDTH, texel / WIDTH);
    }

    public static int texel(float strength, int color, int colors) {
        int steps = FADE_TEXELS / colors;
        return skipVanillaRow(color * steps + Math.round((1.0f - strength) * (steps - 1)));
    }

    public static int[] texels(int[] colors) {
        int[] texels = new int[TEXELS];
        Arrays.fill(texels, colors[0]);
        int steps = FADE_TEXELS / colors.length;
        for (int i = 0; i < FADE_TEXELS; i++) {
            int argb = colors[i / steps];
            float strength = 1.0f - i % steps / (steps - 1.0f);
            texels[skipVanillaRow(i)] = Math.round((argb >>> 24) * strength) << 24 | (argb & 0xFFFFFF);
        }
        return texels;
    }

    private static int skipVanillaRow(int index) {
        return index < VANILLA_ROW_START ? index : index + WIDTH;
    }
}
//?}

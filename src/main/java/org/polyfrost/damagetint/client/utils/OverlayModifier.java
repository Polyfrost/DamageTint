package org.polyfrost.damagetint.client.utils;

public interface OverlayModifier {
    void damageTint$setOverlayColors(int[] argb);

    void damageTint$restoreOverlayColors();
}

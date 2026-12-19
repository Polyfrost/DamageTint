package org.polyfrost.damagetint.client.utils;

public enum TintBlendMode {
    NORMAL,
    ADDITIVE,
    MULTIPLY,
    SCREEN,
    SUBTRACT,
    INVERT,
    DARKEN,
    LIGHTEN,
    OVERLAY,
    DIFFERENCE,
    EXCLUSION,
    COLOR_DODGE,
    COLOR_BURN,
    HARD_LIGHT,
    SOFT_LIGHT;

    //? if >1.8.9 {
    private static final TintBlendMode[] AVAILABLE = values();
    //?} else {
    /*private static final TintBlendMode[] AVAILABLE = {NORMAL, ADDITIVE, MULTIPLY, SCREEN, SUBTRACT, INVERT};
    *///?}

    public static TintBlendMode of(int index) {
        return index >= 0 && index < AVAILABLE.length ? AVAILABLE[index] : NORMAL;
    }

    public int encode(int argb) {
        int code = ordinal();
        return (argb & ~0x30303) | 0x20000 | ((code >> 2 & 3) << 8) | (code & 3);
    }
}

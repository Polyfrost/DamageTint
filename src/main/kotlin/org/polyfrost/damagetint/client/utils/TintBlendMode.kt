@file:JvmName("TintBlendModes")

package org.polyfrost.damagetint.client.utils

//? if >1.8.9 {
private val AVAILABLE = TintBlendMode.entries.toTypedArray()
//?} else {
/*private val AVAILABLE = arrayOf(
    TintBlendMode.NORMAL, TintBlendMode.ADDITIVE, TintBlendMode.MULTIPLY,
    TintBlendMode.SCREEN, TintBlendMode.SUBTRACT, TintBlendMode.INVERT,
)
*///?}

fun tintBlendMode(index: Int): TintBlendMode =
    if (index >= 0 && index < AVAILABLE.size) AVAILABLE[index] else TintBlendMode.NORMAL

enum class TintBlendMode {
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
    SOFT_LIGHT,
    ;

    fun encode(argb: Int): Int {
        val code = ordinal
        return (argb and 0x30303.inv()) or 0x20000 or ((code shr 2 and 3) shl 8) or (code and 3)
    }
}

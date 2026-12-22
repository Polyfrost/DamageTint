package org.polyfrost.damagetint.client.utils

// the class tweaker injects this interface, and the compiler only finds its default bodies there
interface OverlayModifier {
    fun `damageTint$setOverlayColors`(argb: IntArray): Unit = throw AssertionError("Implemented by a mixin")

    fun `damageTint$restoreOverlayColors`(): Unit = throw AssertionError("Implemented by a mixin")
}

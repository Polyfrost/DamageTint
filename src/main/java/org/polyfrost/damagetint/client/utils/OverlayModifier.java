package org.polyfrost.damagetint.client.utils;

// the class tweaker injects this interface, and javac only finds its default bodies there
public interface OverlayModifier {
    default void damageTint$setOverlayColors(int[] argb) {
        throw new AssertionError("Implemented by a mixin");
    }

    default void damageTint$restoreOverlayColors() {
        throw new AssertionError("Implemented by a mixin");
    }
}

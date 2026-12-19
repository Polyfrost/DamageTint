package org.polyfrost.damagetint.client.utils;

// the class tweaker injects this interface, and javac only finds its default bodies there
public interface DamageVariantHolder {
    // Null until the entity's first damage event.
    default DamageVariant damageTint$getVariant() {
        throw new AssertionError("Implemented by a mixin");
    }

    default void damageTint$setVariant(DamageVariant variant) {
        throw new AssertionError("Implemented by a mixin");
    }

    default int damageTint$getHurtTick() {
        throw new AssertionError("Implemented by a mixin");
    }

    default void damageTint$setHurtTick(int tick) {
        throw new AssertionError("Implemented by a mixin");
    }
}

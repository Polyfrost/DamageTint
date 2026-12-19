package org.polyfrost.damagetint.client.utils;

import net.minecraft.world.entity.LivingEntity;

// the class tweaker injects this interface, and javac only finds its default bodies there
public interface DamageTintRenderState {
    default void damageTint$extract(LivingEntity entity) {
        throw new AssertionError("Implemented by a mixin");
    }

    default int damageTint$getHurtTime() {
        throw new AssertionError("Implemented by a mixin");
    }

    default int damageTint$getDeathTime() {
        throw new AssertionError("Implemented by a mixin");
    }

    default DamageVariant damageTint$getVariant() {
        throw new AssertionError("Implemented by a mixin");
    }
}

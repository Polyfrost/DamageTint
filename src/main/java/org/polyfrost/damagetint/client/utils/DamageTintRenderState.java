package org.polyfrost.damagetint.client.utils;

import net.minecraft.world.entity.LivingEntity;

// the class tweaker injects this interface, and javac only finds its default bodies there
public interface DamageTintRenderState {
    default void damageTint$extract(LivingEntity entity, float partialTick) {
        throw new AssertionError("Implemented by a mixin");
    }

    default float damageTint$getStrength() {
        throw new AssertionError("Implemented by a mixin");
    }

    default DamageVariant damageTint$getVariant() {
        throw new AssertionError("Implemented by a mixin");
    }
}

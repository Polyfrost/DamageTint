package org.polyfrost.damagetint.client.utils

// the class tweaker injects this interface, and the compiler only finds its default bodies there
interface DamageVariantHolder {
    // Null until the entity's first damage event.
    fun `damageTint$getVariant`(): DamageVariant? = throw AssertionError("Implemented by a mixin")

    fun `damageTint$setVariant`(variant: DamageVariant?): Unit = throw AssertionError("Implemented by a mixin")

    fun `damageTint$getHurtTick`(): Int = throw AssertionError("Implemented by a mixin")

    fun `damageTint$setHurtTick`(tick: Int): Unit = throw AssertionError("Implemented by a mixin")
}

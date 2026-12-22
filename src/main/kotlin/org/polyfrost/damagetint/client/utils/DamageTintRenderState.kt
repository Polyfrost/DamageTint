package org.polyfrost.damagetint.client.utils

import net.minecraft.world.entity.LivingEntity

// the class tweaker injects this interface, and the compiler only finds its default bodies there
interface DamageTintRenderState {
    fun `damageTint$extract`(entity: LivingEntity, partialTick: Float): Unit = throw AssertionError("Implemented by a mixin")

    fun `damageTint$getStrength`(): Float = throw AssertionError("Implemented by a mixin")

    fun `damageTint$getVariant`(): DamageVariant = throw AssertionError("Implemented by a mixin")
}

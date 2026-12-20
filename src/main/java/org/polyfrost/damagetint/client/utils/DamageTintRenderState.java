package org.polyfrost.damagetint.client.utils;

import net.minecraft.world.entity.LivingEntity;

public interface DamageTintRenderState {
    void damageTint$extract(LivingEntity entity, float partialTick);

    float damageTint$getStrength();

    DamageVariant damageTint$getVariant();
}

package org.polyfrost.damagetint.mixin.client;

//? if >=1.21.4 {
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.damagetint.client.utils.DamageTintRenderState;
import org.polyfrost.damagetint.client.utils.DamageVariant;
import org.polyfrost.damagetint.client.utils.DamageVariantTracker;
import org.polyfrost.damagetint.client.utils.TintFade;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
public class Mixin_EntityRenderState implements DamageTintRenderState {

    @Unique
    private float damageTint$strength;
    @Unique
    private DamageVariant damageTint$variant = DamageVariant.OTHER;

    @Override
    public void damageTint$extract(LivingEntity entity, float partialTick) {
        damageTint$strength = TintFade.strength(entity, partialTick);
        damageTint$variant = DamageVariantTracker.get(entity);
    }

    @Override
    public float damageTint$getStrength() {
        return damageTint$strength;
    }

    @Override
    public DamageVariant damageTint$getVariant() {
        return damageTint$variant;
    }
}
//?}

package org.polyfrost.damagetint.mixin.client;

//? if =1.8.9 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.damagetint.client.utils.CeraOverlayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntityRenderer.class)
public class Mixin_CeraLivingEntityRenderer {

    @WrapOperation(
            method = {
                    "setupOverlayColor(Lnet/minecraft/world/entity/LivingEntity;F)Z",
                    "renderLayers(Lnet/minecraft/world/entity/LivingEntity;FFFFFFF)V"
            },
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;setupOverlayColor(Lnet/minecraft/world/entity/LivingEntity;FZ)Z")
    )
    private boolean damageTint$exposeEntity(LivingEntityRenderer<?> instance, LivingEntity entity, float tickDelta, boolean alwaysRender, Operation<Boolean> original) {
        LivingEntity previous = CeraOverlayContext.entity;
        CeraOverlayContext.entity = entity;
        try {
            return original.call(instance, entity, tickDelta, alwaysRender);
        } finally {
            CeraOverlayContext.entity = previous;
        }
    }
}
*///?}

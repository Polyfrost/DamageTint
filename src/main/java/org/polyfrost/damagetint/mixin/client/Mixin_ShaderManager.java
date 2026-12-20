package org.polyfrost.damagetint.mixin.client;

//? if >=1.21.11 {
import net.minecraft.client.renderer.ShaderManager;
import org.polyfrost.damagetint.client.utils.TintShader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ShaderManager.class)
public class Mixin_ShaderManager {
    @ModifyArg(
            method = "loadShader",
            at = @At(value = "INVOKE", target = "Lcom/google/common/collect/ImmutableMap$Builder;put(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableMap$Builder;", remap = false),
            index = 1
    )
    private static Object damageTint$patchTintBlend(Object source) {
        return TintShader.patch((String) source);
    }
}
//?}

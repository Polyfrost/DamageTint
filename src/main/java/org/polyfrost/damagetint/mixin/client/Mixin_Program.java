package org.polyfrost.damagetint.mixin.client;

//? if >1.8.9 && <1.21.11 {
/*import com.mojang.blaze3d.shaders.Program;
import org.polyfrost.damagetint.client.utils.TintShader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Program.class)
public class Mixin_Program {
    @ModifyArg(
            method = "compileShaderInternal",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/preprocessor/GlslPreprocessor;process(Ljava/lang/String;)Ljava/util/List;"),
            index = 0
    )
    private static String damageTint$patchTintBlend(String source) {
        return TintShader.patch(source);
    }
}
*///?}

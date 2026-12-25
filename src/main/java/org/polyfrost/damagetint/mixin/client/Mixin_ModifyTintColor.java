package org.polyfrost.damagetint.mixin.client;

//? if >1.8.9 {
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.jspecify.annotations.Nullable;
import org.polyfrost.damagetint.client.utils.OverlayModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
//? if >=26.4 {
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.textures.GpuTexture;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.IntUnaryOperator;
//?} else {
/*import net.minecraft.client.renderer.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
*///?}

@Mixin(OverlayTexture.class)
public class Mixin_ModifyTintColor implements OverlayModifier {

    //? if >=26.4 {
    // vanilla frees its CPU copy after the upload, so DamageTint keeps its own to edit
    @Unique
    private @Nullable NativeImage damageTint$pixels;

    @Unique
    private @Nullable GpuTexture damageTint$texture;

    @WrapOperation(
            method = "<init>",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/NativeImage;writeToGpuTexture(Lcom/mojang/renderpearl/api/commands/CommandEncoder;Lcom/mojang/renderpearl/api/textures/GpuTexture;)V")
    )
    private void damageTint$keepPixels(NativeImage pixels, CommandEncoder encoder, GpuTexture texture, Operation<Void> original) {
        original.call(pixels, encoder, texture);
        damageTint$pixels = pixels.mappedCopy(IntUnaryOperator.identity());
        damageTint$texture = texture;
    }

    // vanilla closes the texture once its view exists, after which writes to it are rejected
    @WrapWithCondition(method = "<init>", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/textures/GpuTexture;close()V"))
    private boolean damageTint$keepTextureOpen(GpuTexture texture) {
        return false;
    }

    @Inject(method = "close", at = @At("TAIL"))
    private void damageTint$close(CallbackInfo ci) {
        if (damageTint$texture != null) {
            damageTint$texture.close();
        }
        if (damageTint$pixels != null) {
            damageTint$pixels.close();
        }
    }
    //?} else {
    /*@Shadow
    @Final
    private DynamicTexture texture;
    *///?}

    // Per-pixel snapshot of the top half before DamageTint wrote it, or null when DamageTint has not tinted
    @Unique
    private int @Nullable [] damageTint$original;

    // Pixels DamageTint last wrote. Colour or alpha that no longer matches was changed by another mod and are left alone.
    @Unique
    private int @Nullable [] damageTint$written;

    @Override
    @Unique
    public void damageTint$restoreOverlayColors() {
        int[] original = damageTint$original;
        int[] written = damageTint$written;
        if (original == null || written == null) {
            return;
        }
        NativeImage image = damageTint$image();
        int width = image.getWidth();
        for (int y = 0; y < image.getHeight() / 2; y++) {
            for (int x = 0; x < width; x++) {
                int i = y * width + x;
                damageTint$setPixel(image, x, y, damageTint$merge(damageTint$getPixel(image, x, y), written[i], original[i]));
            }
        }
        damageTint$original = null;
        damageTint$written = null;

        damageTint$upload();
    }

    @Override
    @Unique
    public void damageTint$setOverlayColors(int[] argb) {
        NativeImage image = damageTint$image();
        int width = image.getWidth();
        int rows = image.getHeight() / 2;
        int[] original = damageTint$original;
        int[] written = damageTint$written;
        boolean owned = original != null && written != null;
        if (original == null || written == null) {
            original = new int[width * rows];
            written = new int[width * rows];
            damageTint$original = original;
            damageTint$written = written;
        }

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < width; x++) {
                int i = y * width + x;
                int color = argb[i] ^ 0xFF000000;
                //? if >=1.21.4 {
                int packedColor = color;
                //?} else {
                /*int packedColor = (color & 0xFF00FF00) | ((color & 0xFF) << 16) | (color >> 16 & 0xFF);
                *///?}
                int current = damageTint$getPixel(image, x, y);
                // Re-snapshot channels another mod changed since DamageTint's last write
                original[i] = owned ? damageTint$merge(current, written[i], original[i]) : current;
                damageTint$setPixel(image, x, y, packedColor);
                written[i] = packedColor;
            }
        }

        damageTint$upload();
    }

    // A pixel whose colour another mod changed is kept whole. If only its alpha changed, the original colour comes back
    // with the mod's alpha.
    @Unique
    private static int damageTint$merge(int current, int written, int original) {
        if (((current ^ written) & 0x00FFFFFF) != 0) {
            return current;
        }
        return (original & 0x00FFFFFF) | (((current & 0xFF000000) == (written & 0xFF000000) ? original : current) & 0xFF000000);
    }

    @Unique
    private void damageTint$upload() {
        //? if >=26.4 {
        if (damageTint$texture != null) {
            damageTint$image().writeToGpuTexture(RenderSystem.getDevice().createCommandEncoder(), damageTint$texture);
        }
        //?} else {
        /*this.texture.upload();
        *///?}
    }

    @Unique
    private NativeImage damageTint$image() {
        //~ if >=26.4 'this.texture.getPixels()' -> 'damageTint$pixels'
        NativeImage image = damageTint$pixels;
        if (image == null) {
            throw new IllegalStateException("Overlay texture's image is null");
        }
        return image;
    }

    @Unique
    private static int damageTint$getPixel(NativeImage image, int x, int y) {
        //? if >=1.21.4 {
        return image.getPixel(x, y);
        //?} else {
        /*return image.getPixelRGBA(x, y);
        *///?}
    }

    @Unique
    private static void damageTint$setPixel(NativeImage image, int x, int y, int color) {
        //? if >=1.21.4 {
        image.setPixel(x, y, color);
        //?} else {
        /*image.setPixelRGBA(x, y, color);
        *///?}
    }
}
//?}

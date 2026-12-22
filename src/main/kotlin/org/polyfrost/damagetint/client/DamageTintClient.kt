package org.polyfrost.damagetint.client

import net.fabricmc.loader.api.FabricLoader
//? if >1.8.9 {
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.texture.OverlayTexture
//?}
import org.polyfrost.oneconfig.api.config.v1.ConfigManager
import org.polyfrost.oneconfig.api.event.v1.EventManager
import org.polyfrost.oneconfig.api.event.v1.events.FramebufferRenderEvent
import org.polyfrost.oneconfig.api.event.v1.events.InitializationEvent
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object DamageTintClient {
    private const val CHROMA_TIME_NANOS = 1_000_000_000L / 60

    @JvmField
    val LOGGER: Logger = LoggerFactory.getLogger("DamageTint")
    private var lastChromaTime = 0L

    //? if >1.8.9
    private var tintedOverlay: OverlayTexture? = null

    fun initialize() {
        DamageTintConfig.preload()
        EventManager.register(FramebufferRenderEvent.Start::class.java, Runnable { onFrame() })
        if (FabricLoader.getInstance().isModLoaded("overflowanimations")) {
            // Both configs must be loaded first, and a profile switch rebuilds them
            EventManager.register(InitializationEvent::class.java, Runnable { OverflowAnimationsOptions.attach() })
            ConfigManager.addProfileChangeListener { OverflowAnimationsOptions.attach() }
        }
    }

    private fun onFrame() {
        //? if >1.8.9 {
        // Checked per frame, not at construction, so a mod that builds and customizes its own overlay is tinted after its edits
        val overlay = Minecraft.getInstance().gameRenderer.overlayTexture()
        if (overlay !== tintedOverlay) {
            tintedOverlay = overlay
            DamageTintConfig.applyOverlayColors(overlay)
        }
        //?}
        updateChroma()
    }

    private fun updateChroma() {
        if (!DamageTintConfig.enabled || !DamageTintConfig.hasChroma()) {
            lastChromaTime = 0L
            return
        }

        val now = System.nanoTime()
        if (now - lastChromaTime < CHROMA_TIME_NANOS) {
            return
        }

        lastChromaTime = now
        DamageTintConfig.updateOverlayColors()
    }
}

package org.polyfrost.damagetint.client.utils

//? if =1.8.9 {
/*import dev.rdh.argentum.impl.render.entity.instancing.EntityCapture
import dev.rdh.argentum.impl.render.entity.instancing.EntityInstancing
import net.fabricmc.loader.api.FabricLoader

object ArgentumInstancing {
    private var available = FabricLoader.getInstance().isModLoaded("argentum")

    /^*
     * Whether Argentum is recording the current entity. Its shader can only mix toward one color, so this also asks it
     * to draw tinted entities the vanilla way from the next one on.
     ^/
    @JvmStatic
    fun releaseTinted(): Boolean {
        if (!available) {
            return false
        }
        try {
            if (EntityCapture.current() == null) {
                return false
            }
            EntityInstancing.current().noteOverlayPass()
            return true
        } catch (_: LinkageError) {
            available = false
            return false
        }
    }
}
*///?}

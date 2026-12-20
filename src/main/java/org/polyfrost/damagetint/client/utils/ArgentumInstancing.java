package org.polyfrost.damagetint.client.utils;

//? if =1.8.9 {
/*import dev.rdh.argentum.impl.render.entity.instancing.EntityCapture;
import dev.rdh.argentum.impl.render.entity.instancing.EntityInstancing;
import net.fabricmc.loader.api.FabricLoader;

public final class ArgentumInstancing {
    private static boolean available = FabricLoader.getInstance().isModLoaded("argentum");

    private ArgentumInstancing() {
    }

    /^*
     * Whether Argentum is recording the current entity. Its shader can only mix toward one color, so this also asks it
     * to draw tinted entities the vanilla way from the next one on.
     ^/
    public static boolean releaseTinted() {
        if (!available) {
            return false;
        }
        try {
            if (EntityCapture.current() == null) {
                return false;
            }
            EntityInstancing.current().noteOverlayPass();
            return true;
        } catch (LinkageError e) {
            available = false;
            return false;
        }
    }
}
*///?}

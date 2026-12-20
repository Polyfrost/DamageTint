package org.polyfrost.damagetint.client.utils;

//? if =1.8.9 {
/*import dev.rdh.cera.api.render.shaders.ShaderPack;
import net.fabricmc.loader.api.FabricLoader;

public final class CeraShaders {
    private static final boolean AVAILABLE = FabricLoader.getInstance().isModLoaded("cera") && hasApi();

    private CeraShaders() {
    }

    public static boolean active() {
        return AVAILABLE && ShaderPack.isActive();
    }

    private static boolean hasApi() {
        try {
            Class.forName("dev.rdh.cera.api.render.shaders.ShaderPack", false, CeraShaders.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
}
*///?}

package org.polyfrost.damagetint.client.utils

//? if =1.8.9 {
/*import dev.rdh.cera.api.render.shaders.ShaderPack
import net.fabricmc.loader.api.FabricLoader

object CeraShaders {
    private val AVAILABLE = FabricLoader.getInstance().isModLoaded("cera") && hasApi()

    @JvmStatic
    fun active(): Boolean = AVAILABLE && ShaderPack.isActive()

    private fun hasApi(): Boolean = try {
        Class.forName("dev.rdh.cera.api.render.shaders.ShaderPack", false, CeraShaders::class.java.classLoader)
        true
    } catch (_: ClassNotFoundException) {
        false
    }
}
*///?}

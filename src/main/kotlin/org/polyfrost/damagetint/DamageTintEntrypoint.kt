package org.polyfrost.damagetint

import net.fabricmc.api.ClientModInitializer
import org.polyfrost.damagetint.client.DamageTintClient

class DamageTintEntrypoint : ClientModInitializer {
    override fun onInitializeClient() {
        DamageTintClient.initialize()
    }
}

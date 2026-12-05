package dev.ms0503.mcserverautocloser.fabric

import dev.ms0503.mcserverautocloser.MCSACInfo
import dev.ms0503.mcserverautocloser.MCSACMod
import dev.ms0503.mcserverautocloser.MCSACMod.LOG
import net.fabricmc.api.DedicatedServerModInitializer

class MCSACModFabric : DedicatedServerModInitializer {
    override fun onInitializeServer() {
        MCSACMod.init()
        LOG.info("${MCSACInfo.MOD_NAME} initialized!")
    }
}

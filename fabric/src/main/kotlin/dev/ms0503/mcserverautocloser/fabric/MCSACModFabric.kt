package dev.ms0503.mcserverautocloser.fabric

import dev.ms0503.mcserverautocloser.MCSACInfo
import dev.ms0503.mcserverautocloser.MCSACMod
import dev.ms0503.mcserverautocloser.MCSACMod.LOG
import net.fabricmc.api.ModInitializer

object MCSACModFabric : ModInitializer {
    override fun onInitialize() {
        MCSACMod.init()
        LOG.info("${MCSACInfo.MOD_NAME} initialized!")
    }
}

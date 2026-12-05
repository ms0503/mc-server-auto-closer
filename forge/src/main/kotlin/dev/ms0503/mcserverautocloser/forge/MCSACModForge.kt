package dev.ms0503.mcserverautocloser.forge

import dev.architectury.platform.forge.EventBuses
import dev.ms0503.mcserverautocloser.MCSACInfo
import dev.ms0503.mcserverautocloser.MCSACMod
import dev.ms0503.mcserverautocloser.MCSACMod.LOG
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext

@Mod(MCSACInfo.MOD_ID)
class MCSACModForge {
    init {
        val bus = FMLJavaModLoadingContext.get().modEventBus
        EventBuses.registerModEventBus(MCSACInfo.MOD_ID, bus)
        bus.addListener(::onDedicatedServerSetup)
    }

    fun onDedicatedServerSetup(@Suppress("unused") event: FMLDedicatedServerSetupEvent) {
        MCSACMod.init()
        LOG.info("${MCSACInfo.MOD_NAME} initialized!")
    }
}

package dev.ms0503.mcserverautocloser.forge

import dev.architectury.platform.forge.EventBuses
import dev.ms0503.mcserverautocloser.MCSACInfo
import dev.ms0503.mcserverautocloser.MCSACMod
import dev.ms0503.mcserverautocloser.MCSACMod.LOG
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext

@Mod(MCSACInfo.MOD_ID)
class MCSACModForge {
    init {
        EventBuses.registerModEventBus(MCSACInfo.MOD_ID, FMLJavaModLoadingContext.get().modEventBus)
        MCSACMod.init()
        LOG.info("${MCSACInfo.MOD_NAME} initialized!")
    }
}

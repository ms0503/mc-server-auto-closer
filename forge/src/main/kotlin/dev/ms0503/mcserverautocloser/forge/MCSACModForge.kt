package dev.ms0503.mcserverautocloser.forge

import dev.architectury.platform.forge.EventBuses
import dev.ms0503.mcserverautocloser.MCSACInfo
import dev.ms0503.mcserverautocloser.MCSACMod
import dev.ms0503.mcserverautocloser.MCSACMod.LOG
import net.minecraftforge.fml.common.Mod
import thedarkcolour.kotlinforforge.forge.MOD_CONTEXT

@Mod(MCSACInfo.MOD_ID)
class MCSACModForge {
    init {
        EventBuses.registerModEventBus(MCSACInfo.MOD_ID, MOD_CONTEXT.getKEventBus())
        MCSACMod.init()
        LOG.info("${MCSACInfo.MOD_NAME} initialized!")
    }
}

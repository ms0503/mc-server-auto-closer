package dev.ms0503.mcserverautocloser

import dev.architectury.event.events.common.LifecycleEvent
import dev.architectury.event.events.common.PlayerEvent
import dev.ms0503.mcserverautocloser.impl.CommandSender
import dev.ms0503.mcserverautocloser.impl.ConfigFileProvider
import dev.ms0503.mcserverautocloser.impl.PlayerCounter
import net.minecraft.server.MinecraftServer
import net.minecraft.server.level.ServerPlayer
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object MCSACMod {
    @JvmField
    val LOG: Logger = LoggerFactory.getLogger(MCSACInfo.MOD_ID)

    @JvmStatic
    fun init() {
        MCSACConfig.init(ConfigFileProvider)
        MCSACCore.init(LOG)
        LOG.info("Loaded setting: Enable time: ${MCSACConfig.config.enableTimeStart} - ${MCSACConfig.config.enableTimeEnd}")
        LOG.info("Loaded setting: Wait for joining player: ${MCSACConfig.config.waitTime} ms")
        LifecycleEvent.SERVER_STARTED.register(::onServerStarted)
        PlayerEvent.PLAYER_JOIN.register(::onPlayerJoined)
        PlayerEvent.PLAYER_QUIT.register(::onPlayerLeft)
    }

    fun onServerStarted(server: MinecraftServer) {
        MCSACCore.onServerStarted(CommandSender(server))
    }

    fun onPlayerJoined(@Suppress("unused") player: ServerPlayer) {
        MCSACCore.onPlayerJoined()
    }

    fun onPlayerLeft(player: ServerPlayer) {
        val server = player.server
        MCSACCore.onPlayerLeft(CommandSender(server), PlayerCounter(server))
    }
}

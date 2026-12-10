package dev.ms0503.mcserverautocloser.impl

import dev.ms0503.mcserverautocloser.api.IPlayerCounter
import net.minecraft.server.MinecraftServer

class PlayerCounter(private val server: MinecraftServer) : IPlayerCounter {
    override fun getPlayerCount(): Int {
        return server.playerCount
    }
}

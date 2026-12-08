package dev.ms0503.mcserverautocloser.impl

import dev.ms0503.mcserverautocloser.api.IPlayerCounter
import net.minecraft.server.MinecraftServer

object PlayerCounter : IPlayerCounter {
    override fun getPlayerCount(): Int {
        return MinecraftServer.getServer().currentPlayerCount
    }
}

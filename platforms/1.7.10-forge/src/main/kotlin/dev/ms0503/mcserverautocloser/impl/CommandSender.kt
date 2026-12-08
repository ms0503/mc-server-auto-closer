package dev.ms0503.mcserverautocloser.impl

import dev.ms0503.mcserverautocloser.api.ICommandSender
import net.minecraft.server.MinecraftServer

object CommandSender : ICommandSender {
    override fun sendCommand(command: String) {
        val server = MinecraftServer.getServer()
        server.commandManager.executeCommand(server, command)
    }
}

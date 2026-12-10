package dev.ms0503.mcserverautocloser.impl

import dev.ms0503.mcserverautocloser.api.ICommandSender
import net.minecraft.server.MinecraftServer

class CommandSender(private val server: MinecraftServer) : ICommandSender {
    override fun sendCommand(command: String) {
        server.commands.performPrefixedCommand(server.createCommandSourceStack(), command)
    }
}

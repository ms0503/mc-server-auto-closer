package dev.ms0503.mcserverautocloser.impl

import dev.ms0503.mcserverautocloser.api.ICommandSender
import net.minecraftforge.fml.common.FMLCommonHandler

object CommandSender : ICommandSender {
    override fun sendCommand(command: String) {
        val server = FMLCommonHandler.instance().minecraftServerInstance
        server.commandManager.executeCommand(server, command)
    }
}

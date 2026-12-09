package dev.ms0503.mcserverautocloser.impl

import dev.ms0503.mcserverautocloser.api.IPlayerCounter
import net.minecraftforge.fml.common.FMLCommonHandler

object PlayerCounter : IPlayerCounter {
    override fun getPlayerCount(): Int {
        return FMLCommonHandler.instance().minecraftServerInstance.currentPlayerCount
    }
}

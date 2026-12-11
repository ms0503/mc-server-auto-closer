package dev.ms0503.mcserverautocloser.impl

import dev.ms0503.mcserverautocloser.MCSACInfo
import dev.ms0503.mcserverautocloser.api.IConfigFileProvider
import java.io.File
import me.shedaniel.architectury.platform.Platform

object ConfigFileProvider : IConfigFileProvider {
    override fun getConfigFile(): File {
        return Platform.getConfigFolder().resolve("${MCSACInfo.MOD_ID}.json").toFile()
    }
}

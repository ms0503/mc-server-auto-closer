package dev.ms0503.mcserverautocloser.impl

import dev.architectury.platform.Platform
import dev.ms0503.mcserverautocloser.MCSACInfo
import dev.ms0503.mcserverautocloser.api.IConfigFileProvider
import java.io.File

object ConfigFileProvider : IConfigFileProvider {
    override fun getConfigFile(): File {
        return Platform.getConfigFolder().resolve("${MCSACInfo.MOD_ID}.json").toFile()
    }
}

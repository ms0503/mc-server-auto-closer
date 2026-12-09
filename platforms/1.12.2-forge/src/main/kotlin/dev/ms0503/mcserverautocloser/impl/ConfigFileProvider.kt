package dev.ms0503.mcserverautocloser.impl

import dev.ms0503.mcserverautocloser.MCSACInfo.MOD_ID
import dev.ms0503.mcserverautocloser.api.IConfigFileProvider
import java.io.File
import net.minecraftforge.fml.common.Loader

object ConfigFileProvider : IConfigFileProvider {
    override fun getConfigFile(): File {
        return Loader.instance().configDir.toPath().resolve("${MOD_ID}.json").toFile()
    }
}

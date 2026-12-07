package dev.ms0503.mcserverautocloser.api

import java.io.File

interface IConfigFileProvider {
    fun getConfigFile(): File
}

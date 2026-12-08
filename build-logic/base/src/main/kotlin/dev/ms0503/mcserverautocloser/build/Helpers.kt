package dev.ms0503.mcserverautocloser.build

import java.io.File
import org.gradle.api.GradleException

object Helpers {
    fun findRepositoryRoot(from: File): File {
        var current = from.canonicalFile
        while (true) {
            if (File(current, "flake.nix").exists()) {
                return current
            }
            current = current.parentFile ?: throw GradleException("Repository root not found")
        }
    }
}

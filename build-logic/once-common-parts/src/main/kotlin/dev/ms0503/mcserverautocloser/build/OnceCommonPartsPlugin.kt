package dev.ms0503.mcserverautocloser.build

import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class OnceCommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        with(project) {
            val implementation = configurations.named("implementation")
            dependencies {
                implementation("dev.ms0503:MCServerAutoCloser-core:${VERSION}")
            }
        }
    }
}

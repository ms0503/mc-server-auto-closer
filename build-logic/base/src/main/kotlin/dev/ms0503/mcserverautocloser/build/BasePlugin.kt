package dev.ms0503.mcserverautocloser.build

import dev.ms0503.mcserverautocloser.build.Constants.MAVEN_GROUP
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.plugins.ide.idea.model.IdeaModel

class BasePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        with(project) {
            pluginManager.apply {
                apply("idea")
            }
            group = MAVEN_GROUP
            version = "${VERSION}+${providers.gradleProperty("mc_version_range").get()}"
            configure<IdeaModel> {
                module {
                    isDownloadJavadoc = true
                    isDownloadSources = true
                }
            }
        }
    }
}

package dev.ms0503.mcserverautocloser.build

import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import dev.ms0503.mcserverautocloser.build.Constants.ARCHIVES_NAME
import net.fabricmc.loom.api.LoomGradleExtensionAPI
import net.fabricmc.loom.task.RemapJarTask
import net.fabricmc.loom.task.RemapTaskConfiguration.REMAP_JAR_TASK_NAME
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.BasePluginExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.named

class ArchitecturyCommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        with(project) {
            pluginManager.apply {
                apply("architectury-plugin")
                apply("dev.architectury.loom")
            }
            pluginManager.withPlugin("com.gradleup.shadow") {
                tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
                    exclude("architectury_inject_*")
                }
                tasks.named<RemapJarTask>(REMAP_JAR_TASK_NAME) {
                    inputFile.set(tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME).flatMap { it.archiveFile })
                }
            }
            configure<BasePluginExtension> {
                archivesName.set("${ARCHIVES_NAME}-${name}")
            }
            configure<LoomGradleExtensionAPI> {
                silentMojangMappingsLicense()
            }
            tasks.named<RemapJarTask>(REMAP_JAR_TASK_NAME) {
                archiveClassifier.set(null as String?)
            }
            tasks.named("assemble") {
                dependsOn(tasks.named(REMAP_JAR_TASK_NAME))
            }
        }
    }
}

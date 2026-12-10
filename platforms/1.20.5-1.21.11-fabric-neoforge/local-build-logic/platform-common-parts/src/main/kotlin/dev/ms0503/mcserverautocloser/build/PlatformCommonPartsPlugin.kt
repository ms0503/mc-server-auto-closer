package dev.ms0503.mcserverautocloser.build

import co.uzzu.dotenv.gradle.DotEnvRoot
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import com.modrinth.minotaur.ModrinthExtension
import dev.ms0503.mcserverautocloser.build.Helpers.findRepositoryRoot
import java.io.File
import net.fabricmc.loom.task.RemapTaskConfiguration.REMAP_JAR_TASK_NAME
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.assign
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.project
import org.gradle.kotlin.dsl.repositories

class PlatformCommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        val env = project.extensions.getByType<DotEnvRoot>()
        with(project) {
            pluginManager.apply {
                apply("com.modrinth.minotaur")
            }
            val common = configurations.register("common") {
                isCanBeConsumed = false
                isCanBeResolved = true
            }
            repositories {
                maven {
                    name = "shedaniel"
                    url = uri("https://maven.shedaniel.me")
                }
            }
            dependencies {
                common(project(configuration = "namedElements", path = ":common")) {
                    isTransitive = false
                }
            }
            tasks.named("modrinth") {
                dependsOn(tasks.named("build"))
            }
            configure<ModrinthExtension> {
                changelog = File(findRepositoryRoot(projectDir), "CHANGELOG.md").readText()
                debugMode = false
                gameVersions.addAll(
                    "1.20.5",
                    "1.20.6",
                    "1.21",
                    "1.21.1",
                    "1.21.2",
                    "1.21.3",
                    "1.21.4",
                    "1.21.5",
                    "1.21.6",
                    "1.21.7",
                    "1.21.8",
                    "1.21.9",
                    "1.21.10",
                    "1.21.11"
                )
                projectId = providers.gradleProperty("modrinth_project_id")
                syncBodyFrom = File(findRepositoryRoot(projectDir), "README.md").readText()
                token = env.fetchOrNull("MODRINTH_TOKEN")
                versionNumber = version.toString()
                versionType = "release"
            }
            pluginManager.withPlugin("com.gradleup.shadow") {
                val shadowBundle = configurations.named("shadowBundle")
                tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
                    archiveClassifier.set("dev-shadow")
                    configurations.set(listOf(shadowBundle.get()))
                    exclude("architectury_inject_*/**/*")
                }
            }
            pluginManager.withPlugin("dev.architectury.loom") {
                configure<ModrinthExtension> {
                    uploadFile.set(tasks.named(REMAP_JAR_TASK_NAME))
                }
            }
        }
    }
}

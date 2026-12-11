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
import org.gradle.api.artifacts.VersionCatalogsExtension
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
        val rootLibs = project.extensions.getByType<VersionCatalogsExtension>().named("rootLibs")
        with(project) {
            pluginManager.apply {
                apply("com.modrinth.minotaur")
            }
            val common = configurations.register("common") {
                isCanBeConsumed = false
                isCanBeResolved = true
            }
            val shadowBundle = configurations.named("shadowBundle")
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
                shadowBundle(rootLibs.findLibrary("slf4j").get())
            }
            tasks.named("modrinth") {
                dependsOn(tasks.named("build"))
            }
            configure<ModrinthExtension> {
                changelog = File(findRepositoryRoot(projectDir), "CHANGELOG.md").readText()
                debugMode = false
                gameVersions.addAll(
                    "1.17.1",
                    "1.18",
                    "1.18.1",
                    "1.18.2",
                    "1.19",
                    "1.19.1",
                    "1.19.2",
                    "1.19.3",
                    "1.19.4",
                    "1.20",
                    "1.20.1",
                    "1.20.2",
                    "1.20.3",
                    "1.20.4"
                )
                projectId = providers.gradleProperty("modrinth_project_id")
                syncBodyFrom = File(findRepositoryRoot(projectDir), "README.md").readText()
                token = env.fetchOrNull("MODRINTH_TOKEN")
                versionNumber = version.toString()
                versionType = "release"
            }
            pluginManager.withPlugin("com.gradleup.shadow") {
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

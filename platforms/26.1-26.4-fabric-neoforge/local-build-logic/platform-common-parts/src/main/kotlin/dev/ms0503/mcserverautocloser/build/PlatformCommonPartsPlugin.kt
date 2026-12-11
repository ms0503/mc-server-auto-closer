package dev.ms0503.mcserverautocloser.build

import co.uzzu.dotenv.gradle.DotEnvRoot
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.repositories

class PlatformCommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        val env = project.extensions.getByType<DotEnvRoot>()
        with(project) {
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
                common(project(":common")) {
                    isTransitive = false
                }
            }
            pluginManager.withPlugin("com.gradleup.shadow") {
                val shadowBundle = configurations.named("shadowBundle")
                tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
                    archiveClassifier.set("dev-shadow")
                    configurations.set(listOf(shadowBundle.get()))
                    exclude("architectury_inject_*/**/*")
                }
            }
        }
    }
}

package dev.ms0503.mcserverautocloser.build

import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import com.github.jengelman.gradle.plugins.shadow.transformers.KotlinModuleMetadataTransformer
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.assign
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.kotlin
import org.gradle.kotlin.dsl.named

class FinalCommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        val rootLibs = project.extensions.getByType<VersionCatalogsExtension>().named("rootLibs")
        with(project) {
            val shadowBundle = if("shadowBundle" in configurations.names) {
                configurations.named("shadowBundle")
            } else {
                configurations.register("shadowBundle") {
                    isCanBeConsumed = false
                    isCanBeResolved = true
                    isTransitive = false
                }
            }
            dependencies {
                shadowBundle(kotlin("stdlib"))
                shadowBundle(rootLibs.findLibrary("kotlinx-coroutines-core").get())
            }
            pluginManager.withPlugin("com.gradleup.shadow") {
                tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
                    addMultiReleaseAttribute = false
                    archiveClassifier.set("dev-shadow")
                    configurations.set(listOf(shadowBundle.get()))
                    relocate("_COROUTINE", "dev.ms0503.mcserverautocloser.internal._COROUTINE")
                    relocate("kotlin", "dev.ms0503.mcserverautocloser.internal.kotlin")
                    relocate("kotlinx", "dev.ms0503.mcserverautocloser.internal.kotlinx")
                    transform(KotlinModuleMetadataTransformer::class.java)
                }
            }
        }
    }
}

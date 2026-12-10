package dev.ms0503.mcserverautocloser.build

import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import com.github.jengelman.gradle.plugins.shadow.transformers.KotlinModuleMetadataTransformer
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.attributes.Category
import org.gradle.api.attributes.LibraryElements
import org.gradle.api.attributes.Usage
import org.gradle.kotlin.dsl.assign
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.named
import org.jetbrains.kotlin.gradle.utils.extendsFrom

class OnceCommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        with(project) {
            val core = configurations.register("core") {
                attributes {
                    attribute(
                        Category.CATEGORY_ATTRIBUTE,
                        project.objects.named(Category.LIBRARY)
                    )
                    attribute(
                        LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE,
                        project.objects.named(LibraryElements.JAR)
                    )
                    attribute(
                        Usage.USAGE_ATTRIBUTE,
                        project.objects.named(Usage.JAVA_RUNTIME)
                    )
                }
                isCanBeConsumed = false
                isCanBeResolved = true
                isTransitive = false
            }
            configurations.named("compileClasspath").extendsFrom(core)
            configurations.named("runtimeClasspath").extendsFrom(core)
            dependencies {
                core("dev.ms0503:MCServerAutoCloser-core:${VERSION}")
            }
            pluginManager.withPlugin("com.gradleup.shadow") {
                tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
                    addMultiReleaseAttribute = false
                    archiveClassifier.set("dev-shadow")
                    configurations.set(listOf())
                    from(core.map { zipTree(it.singleFile) })
                    relocate("_COROUTINE", "dev.ms0503.mcserverautocloser.internal._COROUTINE")
                    relocate("kotlin", "dev.ms0503.mcserverautocloser.internal.kotlin")
                    relocate("kotlinx", "dev.ms0503.mcserverautocloser.internal.kotlinx")
                    transform(KotlinModuleMetadataTransformer::class.java)
                }
            }
        }
    }
}

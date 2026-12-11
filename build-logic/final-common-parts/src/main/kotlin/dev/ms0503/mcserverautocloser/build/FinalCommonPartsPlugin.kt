package dev.ms0503.mcserverautocloser.build

import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import com.github.jengelman.gradle.plugins.shadow.transformers.KotlinModuleMetadataTransformer
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.attributes.Category
import org.gradle.api.attributes.LibraryElements
import org.gradle.api.attributes.Usage
import org.gradle.api.file.DuplicatesStrategy
import org.gradle.api.tasks.bundling.Jar
import org.gradle.kotlin.dsl.assign
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.kotlin
import org.gradle.kotlin.dsl.named
import org.jetbrains.kotlin.gradle.utils.extendsFrom

class FinalCommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        val rootLibs = project.extensions.getByType<VersionCatalogsExtension>().named("rootLibs")
        with(project) {
            pluginManager.apply {
                apply("com.gradleup.shadow")
            }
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
            val shadowBundle = if("shadowBundle" in configurations.names) {
                configurations.named("shadowBundle")
            } else {
                configurations.register("shadowBundle") {
                    isCanBeConsumed = false
                    isCanBeResolved = true
                    isTransitive = false
                }
            }
            configurations.named("compileClasspath").extendsFrom(core)
            configurations.named("runtimeClasspath").extendsFrom(core)
            dependencies {
                core("dev.ms0503:MCServerAutoCloser-core:${VERSION}")
                shadowBundle(kotlin("stdlib"))
                shadowBundle(rootLibs.findLibrary("kotlinx-coroutines-core").get())
            }
            tasks.named<Jar>("jar") {
                archiveClassifier.set("dev")
            }
            tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
                addMultiReleaseAttribute = false
                archiveClassifier.set("dev-shadow")
                configurations.set(listOf(shadowBundle.get()))
                duplicatesStrategy = DuplicatesStrategy.INCLUDE
                from(core.map { zipTree(it.singleFile) })
                relocate("_COROUTINE", "dev.ms0503.mcserverautocloser.internal._COROUTINE")
                relocate("kotlin", "dev.ms0503.mcserverautocloser.internal.kotlin")
                relocate("kotlinx", "dev.ms0503.mcserverautocloser.internal.kotlinx")
                transform(KotlinModuleMetadataTransformer::class.java)
            }
        }
    }
}

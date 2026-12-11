package dev.ms0503.mcserverautocloser.build

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

class LocalCommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        with(project) {
            pluginManager.withPlugin("java") {
                configure<JavaPluginExtension> {
                    toolchain {
                        languageVersion.set(JavaLanguageVersion.of(8))
                    }
                }
                tasks.withType<JavaCompile>().configureEach {
                    sourceCompatibility = "1.8"
                    targetCompatibility = "1.8"
                }
            }
            pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
                tasks.withType<KotlinCompile>().configureEach {
                    compilerOptions.jvmTarget.set(JvmTarget.JVM_1_8)
                }
            }
        }
    }
}

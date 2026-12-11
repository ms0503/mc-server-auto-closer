package dev.ms0503.mcserverautocloser.build

import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

class LocalCommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        with(project) {
            pluginManager.withPlugin("com.gradleup.shadow") {
                tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
                    archiveClassifier.set(null as String?)
                }
            }
            pluginManager.withPlugin("java") {
                configure<JavaPluginExtension> {
                    toolchain {
                        languageVersion.set(JavaLanguageVersion.of(25))
                    }
                }
                tasks.withType<JavaCompile>().configureEach {
                    sourceCompatibility = "25"
                    targetCompatibility = "25"
                }
            }
            pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
                tasks.withType<KotlinCompile>().configureEach {
                    compilerOptions.jvmTarget.set(JvmTarget.JVM_25)
                }
            }
        }
    }
}

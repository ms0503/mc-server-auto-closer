package dev.ms0503.mcserverautocloser.build

import co.uzzu.dotenv.gradle.DotEnvRoot
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import dev.ms0503.mcserverautocloser.build.Constants.DESCRIPTION
import dev.ms0503.mcserverautocloser.build.Helpers.findRepositoryRoot
import java.io.File
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.BasePluginExtension
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.api.tasks.bundling.Jar
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.withType
import org.gradle.plugins.signing.SigningExtension

class CommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        val env = project.extensions.getByType<DotEnvRoot>()
        with(project) {
            pluginManager.apply {
                apply("com.gradleup.shadow")
                apply("java")
                apply("org.jetbrains.kotlin.jvm")
                apply("maven-publish")
                apply("signing")
            }
            configure<JavaPluginExtension> {
                withSourcesJar()
            }
            tasks.withType<JavaCompile>().configureEach {
                options.encoding = "UTF-8"
            }
            tasks.named<Jar>("jar") {
                archiveClassifier.set("dev")
            }
            configure<PublishingExtension> {
                publications {
                    create("maven", MavenPublication::class.java) {
                        artifact(tasks.named("jar"))
                        artifact(tasks.named(SHADOW_JAR_TASK_NAME))
                        artifactId = extensions.getByType<BasePluginExtension>().archivesName.get()
                        from(components.named("java").get())
                        pom {
                            description.set(DESCRIPTION)
                            developers {
                                developer {
                                    email.set("admin@ms0503.dev")
                                    id.set("ms0503")
                                    name.set("Sora Tonami")
                                }
                            }
                            licenses {
                                license {
                                    distribution.set("repo")
                                    name.set("MIT License")
                                    url.set("https://github.com/ms0503/mc-server-auto-closer/blob/HEAD/LICENSE.md")
                                }
                            }
                            name.set(extensions.getByType<BasePluginExtension>().archivesName.get())
                            scm {
                                connection.set("scm:git:https://github.com/ms0503/mc-server-auto-closer.git")
                                developerConnection.set("scm:git:https://github.com/ms0503/mc-server-auto-closer.git")
                                url.set("https://github.com/ms0503/mc-server-auto-closer")
                            }
                            url.set("https://github.com/ms0503/mc-server-auto-closer")
                        }
                    }
                }
                repositories {
                    maven {
                        name = "build"
                        url = File(findRepositoryRoot(projectDir), "build/repo").toURI()
                    }
                }
            }
            configure<SigningExtension> {
                sign(extensions.getByType<PublishingExtension>().publications.named<MavenPublication>("maven").get())
                useInMemoryPgpKeys(
                    env.fetchOrNull("GPG_KEY_ID"),
                    env.fetchOrNull("GPG_SECRET_KEY"),
                    env.fetchOrNull("GPG_PASSPHRASE")
                )
            }
        }
    }
}

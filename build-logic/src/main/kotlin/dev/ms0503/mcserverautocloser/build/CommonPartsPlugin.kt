package dev.ms0503.mcserverautocloser.build

import co.uzzu.dotenv.gradle.DotEnvRoot
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import com.github.jengelman.gradle.plugins.shadow.transformers.KotlinModuleMetadataTransformer
import dev.ms0503.mcserverautocloser.build.Constants.ARCHIVES_NAME
import dev.ms0503.mcserverautocloser.build.Constants.DESCRIPTION
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.plugins.BasePluginExtension
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.api.tasks.bundling.Jar
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.kotlin.dsl.assign
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.kotlin
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.withType
import org.gradle.plugins.ide.idea.model.IdeaModel
import org.gradle.plugins.signing.SigningExtension

class CommonPartsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        val env: DotEnvRoot = project.extensions.getByType<DotEnvRoot>()
        val libs: VersionCatalog = project
            .extensions
            .getByType<VersionCatalogsExtension>()
            .named("libs")
        with(project) {
            pluginManager.apply {
                apply("base")
                apply("com.gradleup.shadow")
                apply("java")
                apply("org.jetbrains.kotlin.jvm")
                apply("maven-publish")
                apply("signing")
            }
            val shadowBundle = configurations.register("shadowBundle")
            configure<BasePluginExtension> {
                archivesName.set("${ARCHIVES_NAME}-${name}")
            }
            configure<JavaPluginExtension> {
                withSourcesJar()
            }
            dependencies {
                shadowBundle(kotlin("stdlib"))
                shadowBundle(libs.findLibrary("kotlinx-coroutines-core").get())
            }
            tasks.withType<JavaCompile>().configureEach {
                options.encoding = "UTF-8"
            }
            tasks.named<Jar>("jar") {
                archiveClassifier.set("dev")
            }
            tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
                addMultiReleaseAttribute = false
                archiveClassifier.set("dev-shadow")
                configurations.set(listOf(shadowBundle.get()))
                exclude("org/**/*")
                relocate("_COROUTINE", "dev.ms0503.mcserverautocloser.internal._COROUTINE")
                relocate("kotlin", "dev.ms0503.mcserverautocloser.internal.kotlin")
                relocate("kotlinx", "dev.ms0503.mcserverautocloser.internal.kotlinx")
                transform(KotlinModuleMetadataTransformer::class.java)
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
                        url = gradle.parent!!.rootProject.layout.buildDirectory.dir("repo").map { it.asFile.toURI() }.get()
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

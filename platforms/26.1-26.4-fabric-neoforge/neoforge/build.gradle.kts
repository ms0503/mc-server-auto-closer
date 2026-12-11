import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import dev.ms0503.mcserverautocloser.build.Constants.DESCRIPTION
import dev.ms0503.mcserverautocloser.build.Constants.MOD_ID
import dev.ms0503.mcserverautocloser.build.Constants.MOD_NAME
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.jetbrains.kotlin.gradle.utils.extendsFrom

plugins {
    alias(rootLibs.plugins.architectury)
    alias(rootLibs.plugins.architectury.loom.no.remap)
    id("dev.ms0503.mcserverautocloser.build.base")
    id("dev.ms0503.mcserverautocloser.build.common-parts")
    id("dev.ms0503.mcserverautocloser.build.final-common-parts")
    id("dev.ms0503.mcserverautocloser.build.local-common-parts")
    id("dev.ms0503.mcserverautocloser.build.platform-common-parts")
}

architectury {
    neoForge()
    platformSetupLoomIde()
}

loom {
    accessWidenerPath = project(":common").loom.accessWidenerPath
    neoForge {
        @Suppress("UnstableApiUsage")
        convertAccessWideners(
            tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME),
            loom.accessWidenerPath.map { it.asFile.name }.get()
        )
    }
}

val common = configurations.named("common")
val developmentNeoForge = configurations.named("developmentNeoForge")

configurations {
    compileClasspath.extendsFrom(common)
    developmentNeoForge.extendsFrom(common)
    runtimeClasspath.extendsFrom(common)
}

repositories {
    maven {
        name = "NeoForged"
        url = uri("https://maven.neoforged.net/releases")
    }
}

dependencies {
    minecraft(libs.minecraft)
    neoForge(libs.neoforge)
    implementation(libs.architectury.neoforge)
    shadowBundle(project(configuration = "transformProductionNeoForge", path = ":common"))
}

tasks.processResources {
    val replaceProperties = mapOf(
        "description" to DESCRIPTION,
        "mod_id" to MOD_ID,
        "mod_name" to MOD_NAME,
        "version" to VERSION
    )
    filesMatching("META-INF/neoforge.mods.toml") {
        expand(replaceProperties)
    }
    inputs.properties(replaceProperties)
}

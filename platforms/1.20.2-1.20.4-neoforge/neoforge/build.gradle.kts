import com.modrinth.minotaur.dependencies.DependencyType
import com.modrinth.minotaur.dependencies.ModDependency
import dev.ms0503.mcserverautocloser.build.Constants.DESCRIPTION
import dev.ms0503.mcserverautocloser.build.Constants.MOD_ID
import dev.ms0503.mcserverautocloser.build.Constants.MOD_NAME
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.jetbrains.kotlin.gradle.utils.extendsFrom

plugins {
    id("dev.ms0503.mcserverautocloser.build.base")
    id("dev.ms0503.mcserverautocloser.build.common-parts")
    id("dev.ms0503.mcserverautocloser.build.final-common-parts")
    id("dev.ms0503.mcserverautocloser.build.architectury-common-parts")
    id("dev.ms0503.mcserverautocloser.build.local-common-parts")
    id("dev.ms0503.mcserverautocloser.build.platform-common-parts")
}

architectury {
    neoForge()
    platformSetupLoomIde()
}

loom {
    neoForge {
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
    mappings(loom.officialMojangMappings())
    minecraft(libs.minecraft)
    neoForge(libs.neoforge)
    modImplementation(libs.architectury.neoforge)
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

modrinth {
    dependencies.addAll(
        ModDependency("lhGA9TYQ", DependencyType.REQUIRED), // Architectury API
        ModDependency("ordsPcFz", DependencyType.REQUIRED) // Kotlin for Forge
    )
    loaders.add("forge")
    versionName = "v${version} for Forge"
}

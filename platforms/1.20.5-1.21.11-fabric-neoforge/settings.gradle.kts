dependencyResolutionManagement {
    versionCatalogs {
        create("rootLibs") {
            from(files("../../gradle/libs.versions.toml"))
        }
    }
}

pluginManagement {
    includeBuild("../../build-logic")
    includeBuild("local-build-logic")
    repositories {
        gradlePluginPortal()
        maven {
            name = "Architectury"
            url = uri("https://maven.architectury.dev")
        }
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net")
        }
        maven {
            name = "NeoForge"
            url = uri("https://maven.neoforged.net/releases")
        }
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.+"
}

rootProject.name = "MCServerAutoCloser-1.20.5-1.21.11-fabric-neoforge"

includeBuild("../../core")
include("common")
include("fabric")
include("neoforge")

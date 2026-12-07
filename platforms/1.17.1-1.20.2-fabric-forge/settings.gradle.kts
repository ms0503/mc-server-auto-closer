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
            name = "Forge"
            url = uri("https://maven.minecraftforge.net")
        }
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.+"
}

rootProject.name = "MCServerAutoCloser-1.17.1-1.20.2-fabric-forge"

includeBuild("../../core")
include("common")
include("fabric")
include("forge")

dependencyResolutionManagement {
    versionCatalogs {
        create("rootLibs") {
            from(files("../../gradle/libs.versions.toml"))
        }
    }
}

pluginManagement {
    includeBuild("../../build-logic")
    repositories {
        gradlePluginPortal()
        maven {
            name = "GTNH Maven"
            url = uri("https://nexus.gtnewhorizons.com/repository/public")
        }
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.+"
}

rootProject.name = "MCServerAutoCloser-1.7.10-forge"

includeBuild("../../core")

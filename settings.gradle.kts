pluginManagement {
    includeBuild("build-logic")
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.+"
}

includeBuild("core")
includeBuild("platforms/1.7.10-forge")
includeBuild("platforms/1.12.2-forge")
includeBuild("platforms/1.16.5-fabric-forge")
includeBuild("platforms/1.17.1-1.20.4-fabric-forge")
includeBuild("platforms/1.20.2-1.20.4-neoforge")
includeBuild("platforms/1.20.5-1.21.11-fabric-neoforge")
includeBuild("platforms/26.1-26.4-fabric-neoforge")

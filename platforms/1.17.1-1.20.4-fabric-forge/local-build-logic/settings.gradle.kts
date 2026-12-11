dependencyResolutionManagement {
    versionCatalogs {
        create("rootLibs") {
            from(files("../../../gradle/libs.versions.toml"))
        }
    }
}

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.+"
}

includeBuild("../../../build-logic")
include("local-common-parts")
include("platform-common-parts")

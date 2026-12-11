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
include("MCServerAutoCloser-26.1-26.4-fabric-neoforge-build-logic-local-common-parts")
include("MCServerAutoCloser-26.1-26.4-fabric-neoforge-build-logic-platform-common-parts")
project(":MCServerAutoCloser-26.1-26.4-fabric-neoforge-build-logic-local-common-parts").projectDir =
    file("local-common-parts")
project(":MCServerAutoCloser-26.1-26.4-fabric-neoforge-build-logic-platform-common-parts").projectDir =
    file("platform-common-parts")

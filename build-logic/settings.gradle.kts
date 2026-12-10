dependencyResolutionManagement {
    versionCatalogs {
        create("rootLibs") {
            from(files("../gradle/libs.versions.toml"))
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

include("MCServerAutoCloser-build-logic-architectury-common-parts")
include("MCServerAutoCloser-build-logic-base")
include("MCServerAutoCloser-build-logic-common-parts")
include("MCServerAutoCloser-build-logic-final-common-parts")
include("MCServerAutoCloser-build-logic-once-common-parts")
project(":MCServerAutoCloser-build-logic-architectury-common-parts").projectDir = file("architectury-common-parts")
project(":MCServerAutoCloser-build-logic-base").projectDir = file("base")
project(":MCServerAutoCloser-build-logic-common-parts").projectDir = file("common-parts")
project(":MCServerAutoCloser-build-logic-final-common-parts").projectDir = file("final-common-parts")
project(":MCServerAutoCloser-build-logic-once-common-parts").projectDir = file("once-common-parts")

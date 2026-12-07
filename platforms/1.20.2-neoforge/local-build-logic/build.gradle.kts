import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `kotlin-dsl`
}

group = "dev.ms0503.mcserverautocloser.build"
version = "1.0-SNAPSHOT"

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
        name = "NeoForged"
        url = uri("https://maven.neoforged.net/releases")
    }
    mavenCentral()
}

dependencies {
    implementation("dev.ms0503.mcserverautocloser.build:build-logic:1.0-SNAPSHOT")
    implementation(gradleApi())
    implementation(libs.architectury.loom)
    implementation(libs.architectury.plugin)
    implementation(libs.dotenv.plugin)
    implementation(libs.kotlin.plugin)
    implementation(libs.minotaur.plugin)
    implementation(libs.shadow.plugin)
}

gradlePlugin {
    plugins {
        create("local-common-parts") {
            id = "dev.ms0503.mcserverautocloser.build.local-common-parts"
            implementationClass = "dev.ms0503.mcserverautocloser.build.LocalCommonPartsPlugin"
        }
        create("platform-common-parts") {
            id = "dev.ms0503.mcserverautocloser.build.platform-common-parts"
            implementationClass = "dev.ms0503.mcserverautocloser.build.PlatformCommonPartsPlugin"
        }
    }
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(JvmTarget.JVM_25)
}

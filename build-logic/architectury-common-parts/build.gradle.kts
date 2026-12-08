import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `kotlin-dsl`
}

group = "dev.ms0503"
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
        name = "Forge"
        url = uri("https://maven.minecraftforge.net")
    }
    mavenCentral()
}

dependencies {
    implementation(gradleApi())
    implementation(project(":MCServerAutoCloser-build-logic-base"))
    implementation(rootLibs.architectury.loom)
    implementation(rootLibs.architectury.plugin)
    implementation(rootLibs.shadow.plugin)
}

gradlePlugin {
    plugins {
        create("architectury-common-parts") {
            id = "dev.ms0503.mcserverautocloser.build.architectury-common-parts"
            implementationClass = "dev.ms0503.mcserverautocloser.build.ArchitecturyCommonPartsPlugin"
        }
    }
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(JvmTarget.JVM_25)
}

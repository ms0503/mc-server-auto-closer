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
    maven {
        name = "NeoForged"
        url = uri("https://maven.neoforged.net")
    }
    mavenCentral()
}

dependencies {
    implementation("dev.ms0503:MCServerAutoCloser-build-logic-base:1.0-SNAPSHOT")
    implementation(gradleApi())
    implementation(rootLibs.architectury.loom)
    implementation(rootLibs.dotenv.plugin)
    implementation(rootLibs.minotaur.plugin)
    implementation(rootLibs.shadow.plugin)
}

gradlePlugin {
    plugins {
        create("platform-common-parts") {
            id = "dev.ms0503.mcserverautocloser.build.platform-common-parts"
            implementationClass = "dev.ms0503.mcserverautocloser.build.PlatformCommonPartsPlugin"
        }
    }
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(JvmTarget.JVM_25)
}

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
        name = "Forge"
        url = uri("https://maven.minecraftforge.net")
    }
    mavenCentral()
}

dependencies {
    implementation(gradleApi())
    implementation(libs.architectury.loom)
    implementation(libs.architectury.plugin)
    implementation(libs.dotenv.plugin)
    implementation(libs.kotlin.plugin)
    implementation(libs.minotaur)
    implementation(libs.shadow.plugin)
}

gradlePlugin {
    plugins {
        create("architectury-common-parts") {
            id = "dev.ms0503.mcserverautocloser.build.architectury-common-parts"
            implementationClass = "dev.ms0503.mcserverautocloser.build.ArchitecturyCommonPartsPlugin"
        }
        create("base") {
            id = "dev.ms0503.mcserverautocloser.build.base"
            implementationClass = "dev.ms0503.mcserverautocloser.build.BasePlugin"
        }
        create("common-parts") {
            id = "dev.ms0503.mcserverautocloser.build.common-parts"
            implementationClass = "dev.ms0503.mcserverautocloser.build.CommonPartsPlugin"
        }
    }
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(JvmTarget.JVM_25)
}

import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `kotlin-dsl`
}

group = "dev.ms0503"
version = "1.0-SNAPSHOT"

repositories {
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    implementation(gradleApi())
    implementation(rootLibs.kotlin.plugin)
    implementation(rootLibs.shadow.plugin)
}

gradlePlugin {
    plugins {
        create("local-common-parts") {
            id = "dev.ms0503.mcserverautocloser.build.local-common-parts"
            implementationClass = "dev.ms0503.mcserverautocloser.build.LocalCommonPartsPlugin"
        }
    }
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(JvmTarget.JVM_25)
}

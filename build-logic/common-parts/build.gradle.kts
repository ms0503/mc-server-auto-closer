import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `kotlin-dsl`
}

group = "dev.ms0503.mcserverautocloser.build"
version = "1.0-SNAPSHOT"

repositories {
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    implementation(gradleApi())
    implementation(rootLibs.dotenv.plugin)
    implementation(rootLibs.kotlin.plugin)
    implementation(rootLibs.shadow.plugin)
    implementation(project(":MCServerAutoCloser-build-logic-base"))
}

gradlePlugin {
    plugins {
        create("common-parts") {
            id = "dev.ms0503.mcserverautocloser.build.common-parts"
            implementationClass = "dev.ms0503.mcserverautocloser.build.CommonPartsPlugin"
        }
    }
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(JvmTarget.JVM_25)
}

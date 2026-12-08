import dev.ms0503.mcserverautocloser.build.Constants.ARCHIVES_NAME
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `java-library`
    alias(rootLibs.plugins.kotlin)
    id("dev.ms0503.mcserverautocloser.build.base") apply false
}

group = "dev.ms0503"
version = VERSION

base {
    archivesName = "${ARCHIVES_NAME}-core"
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    sourceCompatibility = "1.8"
    targetCompatibility = "1.8"
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(JvmTarget.JVM_1_8)
}

repositories {
    mavenCentral()
}

dependencies {
    api(rootLibs.slf4j)
    implementation(kotlin("stdlib"))
    implementation(libs.gson)
    implementation(rootLibs.kotlinx.coroutines.core)
}

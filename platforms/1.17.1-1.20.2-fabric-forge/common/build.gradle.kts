import dev.ms0503.mcserverautocloser.build.Constants.MOD_ID
import dev.ms0503.mcserverautocloser.build.Constants.MOD_NAME
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    alias(rootLibs.plugins.architectury)
    alias(rootLibs.plugins.architectury.loom)
    id("dev.ms0503.mcserverautocloser.build.base")
    id("dev.ms0503.mcserverautocloser.build.common-parts")
    id("dev.ms0503.mcserverautocloser.build.architectury-common-parts")
    id("dev.ms0503.mcserverautocloser.build.local-common-parts")
}

architectury {
    common("fabric", "forge")
}

loom {
}

repositories {
    mavenCentral()
}

dependencies {
    mappings(loom.officialMojangMappings())
    minecraft(libs.minecraft)
    modImplementation(libs.architectury)
    modImplementation(libs.fabric.loader)
    implementation("dev.ms0503:MCServerAutoCloser-core:${VERSION}")
}

tasks.register<Copy>("expandInfo") {
    val replaceProperties = mapOf(
        "mod_id" to MOD_ID,
        "mod_name" to MOD_NAME
    )
    doFirst {
        delete("src/main/kotlin/dev/ms0503/mcserverautocloser/MCSACInfo.kt")
    }
    expand(replaceProperties)
    from("MCSACInfo.kt")
    into("src/main/kotlin/dev/ms0503/mcserverautocloser")
}

tasks.withType<JavaCompile>().configureEach {
    dependsOn("expandInfo")
}

tasks.withType<KotlinCompile>().configureEach {
    dependsOn("expandInfo")
}

tasks.withType<SourceTask>().configureEach {
    dependsOn("expandInfo")
}

tasks.named("sourcesJar") {
    dependsOn("expandInfo")
}

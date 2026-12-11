import dev.ms0503.mcserverautocloser.build.Constants.MOD_ID
import dev.ms0503.mcserverautocloser.build.Constants.MOD_NAME
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    alias(rootLibs.plugins.architectury)
    alias(rootLibs.plugins.architectury.loom.no.remap)
    id("dev.ms0503.mcserverautocloser.build.base")
    id("dev.ms0503.mcserverautocloser.build.common-parts")
    id("dev.ms0503.mcserverautocloser.build.once-common-parts")
    id("dev.ms0503.mcserverautocloser.build.local-common-parts")
}

architectury {
    common("fabric", "neoforge")
}

loom {
    accessWidenerPath = file("src/main/resources/${MOD_ID}.accesswidener")
}

repositories {
    mavenCentral()
}

dependencies {
    minecraft(libs.minecraft)
    implementation(libs.architectury)
    implementation(libs.fabric.loader)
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

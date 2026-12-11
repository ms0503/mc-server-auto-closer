import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import com.gtnewhorizons.retrofuturagradle.ObfuscationAttribute
import com.gtnewhorizons.retrofuturagradle.minecraft.RunMinecraftTask
import dev.ms0503.mcserverautocloser.build.Constants.ARCHIVES_NAME
import dev.ms0503.mcserverautocloser.build.Constants.DESCRIPTION
import dev.ms0503.mcserverautocloser.build.Constants.MOD_ID
import dev.ms0503.mcserverautocloser.build.Constants.MOD_NAME
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `java-library`
    alias(libs.plugins.rfg)
    alias(rootLibs.plugins.dotenv)
    alias(rootLibs.plugins.idea.ext)
    alias(rootLibs.plugins.minotaur)
    id("dev.ms0503.mcserverautocloser.build.base")
    id("dev.ms0503.mcserverautocloser.build.common-parts")
    id("dev.ms0503.mcserverautocloser.build.final-common-parts")
    id("dev.ms0503.mcserverautocloser.build.once-common-parts")
    idea
}

configurations.core {
    attributes {
        attribute(
            ObfuscationAttribute.OBFUSCATION_ATTRIBUTE,
            objects.named(
                ObfuscationAttribute::class.java,
                ObfuscationAttribute.NO_MINECRAFT
            )
        )
    }
}

base {
    archivesName = ARCHIVES_NAME
}

idea {
    module {
        inheritOutputDirs = true
    }
}

tasks.withType<JavaCompile>().configureEach {
    sourceCompatibility = "1.8"
    targetCompatibility = "1.8"
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.jvmTarget = JvmTarget.JVM_1_8
}

minecraft {
    injectedTags.putAll(mapOf("MOD_ID" to MOD_ID, "MOD_NAME" to MOD_NAME))
    mcVersion = "1.7.10"
    mcpMappingChannel = "stable"
    mcpMappingVersion = "12"
}

dependencies {
    implementation("dev.ms0503:MCServerAutoCloser-core:${VERSION}")
    shadowBundle(rootLibs.slf4j)
}

tasks.injectTags {
    outputClassName = "dev.ms0503.mcserverautocloser.MCSACInfo"
}

tasks.processIdeaSettings {
    dependsOn(tasks.injectTags)
}

tasks.processResources {
    val replaceProperties = mapOf(
        "description" to DESCRIPTION.replace("\n", "\\n"),
        "mod_id" to MOD_ID,
        "mod_name" to MOD_NAME,
        "version" to VERSION
    )
    filesMatching("mcmod.info") {
        expand(replaceProperties)
    }
    inputs.properties(replaceProperties)
}

tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
    relocate("org.slf4j", "dev.ms0503.mcserverautocloser.internal.org.slf4j")
}

tasks.reobfJar {
    archiveClassifier.set(null as String?)
    dependsOn(tasks.named(SHADOW_JAR_TASK_NAME))
    inputJar.set(tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME).flatMap { it.archiveFile })
}

modrinth {
    changelog = file("../../CHANGELOG.md").readText()
    debugMode = false
    gameVersions.add("1.7.10")
    loaders.add("forge")
    projectId = providers.gradleProperty("modrinth_project_id")
    syncBodyFrom = file("../../README.md").readText()
    token = env.MODRINTH_TOKEN.value
    uploadFile.set(tasks.named("reobfJar"))
    versionName = "v${version} for Forge"
    versionNumber = version.toString()
    versionType = "release"
}

tasks.named("compileMcLauncherKotlin") {
    dependsOn("createMcLauncherFiles")
}

tasks.named("compilePatchedMcKotlin") {
    dependsOn("decompressDecompiledSources")
}

tasks.named("compileInjectedTagsKotlin") {
    dependsOn("injectTags")
}

tasks.named<RunMinecraftTask>("runServer") {
    dependsOn(SHADOW_JAR_TASK_NAME)
    extraJvmArgs.add("-Djava.awt.headless=true")
}

import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import dev.ms0503.mcserverautocloser.build.Constants.ARCHIVES_NAME
import dev.ms0503.mcserverautocloser.build.Constants.DESCRIPTION
import dev.ms0503.mcserverautocloser.build.Constants.MOD_ID
import dev.ms0503.mcserverautocloser.build.Constants.MOD_NAME
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import net.minecraftforge.renamer.gradle.RenameJar
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `java-library`
    alias(libs.plugins.forge.gradle)
    alias(libs.plugins.forge.renamer)
    alias(rootLibs.plugins.dotenv)
    alias(rootLibs.plugins.minotaur)
    id("dev.ms0503.mcserverautocloser.build.base")
    id("dev.ms0503.mcserverautocloser.build.common-parts")
    id("dev.ms0503.mcserverautocloser.build.final-common-parts")
    id("dev.ms0503.mcserverautocloser.build.once-common-parts")
    idea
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
    mappings("stable", "39-1.12")
}

repositories {
    maven(fg.forgeMaven)
    maven(fg.minecraftLibsMaven)
    mavenCentral()
    minecraft.mavenizer(this)
}

dependencies {
    implementation(minecraft.dependency(libs.forge))
    implementation("dev.ms0503:MCServerAutoCloser-core:${VERSION}")
    shadowBundle(rootLibs.slf4j)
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

renamer {
    classes(tasks.jar) {
        archiveClassifier = "dev-mapped"
    }
    classes(tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME)) {
        archiveClassifier = null
    }
    mappings(minecraft.dependency.toSrg)
}

tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME) {
    relocate("org.slf4j", "dev.ms0503.mcserverautocloser.internal.org.slf4j")
}

modrinth {
    changelog = file("../../CHANGELOG.md").readText()
    debugMode = false
    gameVersions.add("1.12.2")
    loaders.add("forge")
    projectId = providers.gradleProperty("modrinth_project_id")
    syncBodyFrom = file("../../README.md").readText()
    token = env.MODRINTH_TOKEN.value
    uploadFile.set(
        tasks.named<RenameJar>("rename${SHADOW_JAR_TASK_NAME.replaceFirstChar(Char::uppercase)}")
            .flatMap { it.output }
    )
    versionName = "v${version} for Forge"
    versionNumber = "${version}+forge"
    versionType = "release"
}

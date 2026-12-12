import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.SHADOW_JAR_TASK_NAME
import com.modrinth.minotaur.dependencies.DependencyType
import com.modrinth.minotaur.dependencies.ModDependency
import dev.ms0503.mcserverautocloser.build.Constants.ARCHIVES_NAME

plugins {
    `java-library`
    alias(rootLibs.plugins.architectury)
    alias(rootLibs.plugins.architectury.loom.no.remap) apply false
    alias(rootLibs.plugins.dotenv)
    alias(rootLibs.plugins.minotaur)
    alias(rootLibs.plugins.shadow) apply false
    id("dev.ms0503.mcserverautocloser.build.base")
    id("dev.ms0503.mcserverautocloser.build.common-parts") apply false
}

base {
    archivesName = ARCHIVES_NAME
}

architectury {
    minecraft = libs.versions.minecraft.get()
}

tasks.jar {
    val fabricJar = project(":fabric").tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME)
    val neoforgeJar = project(":neoforge").tasks.named<ShadowJar>(SHADOW_JAR_TASK_NAME)
    dependsOn(fabricJar, neoforgeJar)
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    exclude("architectury_inject_*/**/*")
    from(fabricJar.flatMap { it.archiveFile }.map(::zipTree))
    from(neoforgeJar.flatMap { it.archiveFile }.map(::zipTree))
}

tasks.build {
    dependsOn(listOf("common", "fabric", "neoforge").map { project(":${it}").tasks.build })
}

tasks.clean {
    dependsOn(listOf("common", "fabric", "neoforge").map { project(":${it}").tasks.clean })
}

tasks.modrinth {
    dependsOn(tasks.build)
}

modrinth {
    changelog = file("../../CHANGELOG.md").readText()
    debugMode = false
    dependencies.addAll(
        ModDependency("lhGA9TYQ", DependencyType.REQUIRED), // Architectury API
        // Fabric dependencies
        ModDependency("mOgUt4GM", DependencyType.OPTIONAL) // Modmenu (optional)
    )
    gameVersions.addAll("26.1", "26.1.1", "26.1.2", "26.2", "26.3", "26.4")
    loaders.addAll("fabric", "neoforge")
    projectId = providers.gradleProperty("modrinth_project_id")
    syncBodyFrom = file("../../README.md").readText()
    token = env.fetchOrNull("MODRINTH_TOKEN")
    uploadFile.set(tasks.jar)
    versionName = "v${version}"
    versionNumber = version.toString()
    versionType = "release"
}

tasks.register("publishMavenPublicationToBuildRepository") {
    dependsOn(
        listOf(
            "common",
            "fabric",
            "neoforge"
        ).map { project(":${it}").tasks.named("publishMavenPublicationToBuildRepository") }
    )
}

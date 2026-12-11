import dev.ms0503.mcserverautocloser.build.Constants.ARCHIVES_NAME

plugins {
    alias(rootLibs.plugins.architectury)
    alias(rootLibs.plugins.architectury.loom) apply false
    alias(rootLibs.plugins.dotenv)
    base
    id("dev.ms0503.mcserverautocloser.build.base")
    id("dev.ms0503.mcserverautocloser.build.common-parts") apply false
}

base {
    archivesName = ARCHIVES_NAME
}

architectury {
    minecraft = libs.versions.minecraft.get()
}

tasks.build {
    dependsOn(listOf("common", "fabric", "neoforge").map { project(":${it}").tasks.build })
}

tasks.clean {
    dependsOn(listOf("common", "fabric", "neoforge").map { project(":${it}").tasks.clean })
}

tasks.register("modrinth") {
    dependsOn(listOf("fabric", "neoforge").map { project(":${it}").tasks.named("modrinth") })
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

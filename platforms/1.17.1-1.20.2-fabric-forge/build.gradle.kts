import dev.ms0503.mcserverautocloser.build.Constants.ARCHIVES_NAME

plugins {
    alias(libs.plugins.architectury)
    alias(libs.plugins.architectury.loom) apply false
    alias(libs.plugins.dotenv)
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
    dependsOn(project(":fabric").tasks.build, project(":forge").tasks.build)
}

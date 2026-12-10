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
    dependsOn(project(":fabric").tasks.build, project(":neoforge").tasks.build)
}

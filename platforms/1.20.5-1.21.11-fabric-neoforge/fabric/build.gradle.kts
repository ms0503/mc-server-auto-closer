import com.modrinth.minotaur.dependencies.DependencyType
import com.modrinth.minotaur.dependencies.ModDependency
import dev.ms0503.mcserverautocloser.build.Constants.DESCRIPTION
import dev.ms0503.mcserverautocloser.build.Constants.MOD_ID
import dev.ms0503.mcserverautocloser.build.Constants.MOD_NAME
import dev.ms0503.mcserverautocloser.build.Constants.VERSION
import org.jetbrains.kotlin.gradle.utils.extendsFrom

plugins {
    id("dev.ms0503.mcserverautocloser.build.base")
    id("dev.ms0503.mcserverautocloser.build.common-parts")
    id("dev.ms0503.mcserverautocloser.build.final-common-parts")
    id("dev.ms0503.mcserverautocloser.build.architectury-common-parts")
    id("dev.ms0503.mcserverautocloser.build.local-common-parts")
    id("dev.ms0503.mcserverautocloser.build.platform-common-parts")
}

architectury {
    fabric()
    platformSetupLoomIde()
}

val common = configurations.named("common")
val developmentFabric = configurations.named("developmentFabric")

configurations {
    compileClasspath.extendsFrom(common)
    developmentFabric.extendsFrom(common)
    runtimeClasspath.extendsFrom(common)
}

dependencies {
    mappings(loom.officialMojangMappings())
    minecraft(libs.minecraft)
    modImplementation(libs.architectury.fabric)
    modImplementation(libs.fabric.loader)
    shadowBundle(project(configuration = "transformProductionFabric", path = ":common"))
}

tasks.processResources {
    val replaceProperties = mapOf(
        "description" to DESCRIPTION.replace("\n", "\\n"),
        "mod_id" to MOD_ID,
        "mod_name" to MOD_NAME,
        "version" to VERSION
    )
    filesMatching("fabric.mod.json") {
        expand(replaceProperties)
    }
    inputs.properties(replaceProperties)
}

modrinth {
    dependencies.addAll(
        ModDependency("lhGA9TYQ", DependencyType.REQUIRED), // Architectury API
        ModDependency("mOgUt4GM", DependencyType.OPTIONAL) // Modmenu (optional)
    )
    loaders.add("fabric")
    versionName = "v${version} for Fabric"
    versionNumber = "${version}+fabric"
}

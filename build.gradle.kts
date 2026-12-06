plugins {
    base
    idea
}

idea {
    module {
        isDownloadJavadoc = true
        isDownloadSources = true
    }
}

tasks.named("build") {
    dependsOn(file("platforms").list()!!.map {
        gradle.includedBuild(it).task(":build")
    })
}

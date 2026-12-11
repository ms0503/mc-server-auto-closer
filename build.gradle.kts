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

listOf("build", "clean", "modrinth", "publishMavenPublicationToBuildRepository").forEach { task ->
    (if(task in tasks.names) {
        tasks.named(task)
    } else {
        tasks.register(task)
    }) {
        dependsOn(file("platforms").list()!!.map {
            gradle.includedBuild(it).task(":${task}")
        })
    }
}

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.neoforged.net/releases")
        maven("https://maven.minecraftforge.net/")
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10.1"
}

stonecutter {
    create(rootProject) {
        fun mc(version: String, loaders: Iterable<String>) =
            loaders.forEach { vers("$version-$it", version) }

        mc("1.20.1", listOf("forge", "fabric"))
        mc("1.21.1", listOf("forge", "neoforge", "fabric"))
        // 26.1/26.1.1: NeoForge only has betas → Forge+Fabric only
        mc("26.1",   listOf("forge", "fabric"))
        mc("26.1.1", listOf("forge", "fabric"))
        // 26.1.2: first stable NeoForge of the 26.1 line → all three loaders
        mc("26.1.2", listOf("forge", "neoforge", "fabric"))

        branch("fabric")    { buildscript("build.fabric.gradle.kts") }
        branch("forge")     { buildscript("build.forge.gradle.kts") }
        branch("neoforge")  { buildscript("build.neoforge.gradle.kts") }

        vcsVersion = "26.1.2-neoforge"
    }
}

rootProject.name = "danucore"

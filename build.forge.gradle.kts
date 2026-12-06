plugins {
    id("net.minecraftforge.gradle") version "[6.0.36,6.2)"
}

val mc = stonecutter.current.project.substringBefore('-')
val scProps = stonecutter.properties

dependencies {
    minecraft("net.minecraftforge:forge:${mc}-${scProps.get("deps.forge")}")
}

// Java targets: 17 for 1.20.1, 21 for 1.21.1, 25 for 26.1.x
java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(when (mc) {
        "1.20.1" -> 17
        "1.21.1" -> 21
        else     -> 25
    }))
}

// SRG reobf on 1.20.1 / 1.21.1 only; 26.1+ is unobfuscated
if (mc == "1.20.1" || mc == "1.21.1") {
    tasks.named<net.minecraftforge.gradle.userdev.tasks.ReobfJar>("reobfJar") {
        output = tasks.jar.get().archiveFile
    }
}

tasks.processResources {
    val props = mapOf(
        "mod_id" to property("mod_id"),
        "mod_name" to property("mod_name"),
        "mod_version" to property("mod_version"),
        "mc_version" to mc,
    )
    inputs.properties(props)
    filesMatching(listOf("META-INF/mods.toml", "META-INF/neoforge.mods.toml")) {
        expand(props)
    }
}

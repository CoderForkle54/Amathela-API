plugins {
    id("net.neoforged.moddev") version "2.0.+"
}

val mc = stonecutter.current.project.substringBefore('-')
val scProps = stonecutter.properties

neoForge {
    version = scProps.get("deps.neoforge")
}

// 1.21.1 node → 21; 26.1.2 node → 25 (per NeoForge's own 26.1.2 docs)
java {
    toolchain.languageVersion.set(
        JavaLanguageVersion.of(if (mc == "1.21.1") 21 else 25)
    )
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

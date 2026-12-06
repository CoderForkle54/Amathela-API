plugins {
    id("fabric-loom") version "1.17.12"
}

val mc = stonecutter.current.project.substringBefore('-')
val scProps = stonecutter.properties

dependencies {
    minecraft("com.mojang:minecraft:${mc}")
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:${if (mc.startsWith("26.")) "0.20.+" else "0.17.+"}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${scProps.get("deps.fabric_api")}")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(when (mc) {
        "1.20.1" -> 17
        "1.21.1" -> 21
        else     -> 25
    }))
}

tasks.processResources {
    val props = mapOf(
        "mod_id" to property("mod_id"),
        "mod_name" to property("mod_name"),
        "mod_version" to property("mod_version"),
        "mc_version" to mc,
    )
    inputs.properties(props)
    filesMatching("fabric.mod.json") { expand(props) }
}

plugins { base }

allprojects {
    group = property("mod_group")!!
    version = property("mod_version")!!

    repositories {
        mavenCentral()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.neoforged.net/releases")
        maven("https://maven.minecraftforge.net/")
        maven("https://api.modrinth.com/maven")
        maven("https://cursemaven.com")
    }
}

## Reminders
**Stonecutter:** Runtime JDK 25 (Gradle + 26.x targets) vs targets 17/21 for legacy nodes — one JDK serves everything since Stonecutter 0.10 needs 25 anyway.
Gradle 9.7+ required — update the wrapper before first sync.

**Mod Loader Notes**
* 1.21.1 Forge = SRG/reobf; NeoForge = Mojmap/no-reobf; 26.1.x all unobf.
* mods.toml → neoforge.mods.toml rename in 26.x.
* Forge entrypoint constructor differs 1.20.1 vs 1.21+ — named replacement or //? split.
* sc.active (was sc.current), sc.targets (was sc.dependencies).
* NeoForge 26.1/26.1.1 = beta-only — matrix reflects this; use 26.1.0.19-beta / 26.1.1.15-beta only knowingly.
* Fabric 26.x mods need recompilation — 26.1 is the first unobfuscated MC; no 1.21.11-and-earlier jar runs on 26.x without a rebuild.
* 0.10.1 specifically, not 0.10 — fixed Gradle 10 parallel-config crashes, end-of-file replacements, line-scope comment capture.
* Forge 64.0.15 bumped ASM for Java 27 support — irrelevant to you now, but it confirms the 26.1.2-era toolchain is actively tracking new JVMs; don't pin ancient ASM/dependencies in a core mod.
10. 
**Renaming checklist**
* Global-replace danucore → <yourid> everywhere.
* Package dir dev/sword_sparks/danucore → dev/sword_sparks/<yourname>.
* Update mod_id, mod_name, mod_group in gradle.properties. Lock the mod id NOW — id renames after release break worlds/servers.

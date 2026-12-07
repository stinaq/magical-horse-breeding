# Research: mod loader and Minecraft version

Issue: [#2 Choose mod loader and Minecraft version](https://github.com/stinaq/magical-horse-breeding/issues/2)
Researched: 2026-12-07

## Question

Which mod loader (Fabric, NeoForge, or multi-loader via Architectury) and which
Minecraft Java Edition version should this mod target? The driver is an
experienced coder who is new to modding. The build is one Gradle multi-project
build with a pure-Java genetics engine module next to the mod module. Default
target: the latest stable version.

## Recommendation

**NeoForge on Minecraft 26.3, built with ModDevGradle, on Java 25. Single
loader, no Architectury.**

| Item | Version (as of 2026-12-07) |
| --- | --- |
| Minecraft Java Edition | **26.3** (released 2026-09-15; latest release) |
| NeoForge | **26.3.0.119** |
| Gradle plugin | **ModDevGradle `net.neoforged.moddev` 2.0.149** |
| Java | **25** (Mojang's `javaVersion.majorVersion` for 26.3) |
| Gradle | 9.x (the 26.3 MDK wrapper pins 9.2.1; current Gradle is 9.9.3) |

Reasons:

1. **Breeding hook with no Mixin.** NeoForge fires `BabyEntitySpawnEvent` from
   `Animal#spawnChildFromBreeding`. It carries both parents, the player who
   caused the breeding, and the proposed child, and the child can be replaced
   (`setChild`). That is exactly where foal genotypes get computed from the
   parents. Fabric API has no breeding event (a code search of
   `FabricMC/fabric-api` finds none), so on Fabric this hook means writing a
   Mixin into vanilla code. That is a harder first step for a newcomer.
2. **Custom data on vanilla horses is first-class on both loaders**, but
   NeoForge's attachments also have a `copyOnDeath` flag and a documented
   codec or `ValueIOSerializable` serializer. Fabric's Data Attachment API is
   just as capable (persistent, synced, codec-based). Neither choice blocks
   storing a genotype on a horse.
3. **The plain-Java engine module is easy.** On MDG, `implementation
   project(':engine')` plus `jarJar(project(':engine'))` ships it. Since
   Minecraft 1.21.9, MDG says external non-mod libraries need no special
   handling in runs (the old `additionalRuntimeClasspath` workaround is
   gone). Loom on 26.x is similar: non-remapping Loom depends on subprojects
   directly, and `include` jar-in-jars a non-mod library by generating a
   `fabric.mod.json` for it.
4. **The docs and toolchain suit a newcomer.** NeoForge has one official docs
   site (docs.neoforged.net) and a versioned MDK per Minecraft version
   (`NeoForgeMDKs/MDK-26.3-ModDevGradle`). MDG is a thin plugin that ships
   plain `java-library` builds, with gametest and JUnit support built in.
   Its event-bus model ("subscribe to `BabyEntitySpawnEvent`") is easier to
   pick up than Fabric's habit of reaching for Mixins whenever Fabric API
   lacks a hook.
5. **Architectury is not worth it here.** Architectury API and Loom do support
   26.3 (there is a `26.3` branch), but multi-loader means three source sets
   (common, fabric, neoforge) and a third-party abstraction layer to learn on
   top of a loader. Our portability goal is already met by keeping the genetics
   engine Minecraft-free. If a second loader is ever wanted, that engine ports
   as-is and only the thin mod layer would need a second implementation.

### On the version: 26.3 now, 26.4 soon

Mojang's manifest shows **26.4-rc-2 published today (2026-12-07)**, so 26.4
will likely be the latest stable version within days. Fabric API already has
`0.169.2+26.4` builds. NeoForge has no 26.4 builds on its Maven yet (NeoForge
usually ships a new version some days after Fabric). Start on **26.3**, which
is the latest stable version and fully supported by both loaders, and bump to
26.4 once a stable NeoForge 26.4 MDK exists. Both versions need Java 25. The
26.x series is unobfuscated, which removes the mapping layer that used to
confuse newcomers.

## Trade-offs

| Criterion | NeoForge (MDG) | Fabric (Loom) | Architectury |
| --- | --- | --- | --- |
| Docs | Official docs site, versioned; strong on events, attachments, gametests | Official docs site (docs.fabricmc.net) plus legacy wiki; good, with reference code per version | Thin docs; assumes you know both loaders |
| Newcomer-friendliness | Event bus, few Mixins needed | Lightweight, but vanilla hooks missing from Fabric API need Mixins | Hardest: two loaders plus an abstraction |
| Community | Large; most big content mods | Largest; most client/performance mods; fastest to update | Small, but popular with multi-loader authors |
| Toolchain | ModDevGradle 2.0.149, stable | Loom 1.19.x stable (example mod uses `1.19-SNAPSHOT`); 1.20 in alpha | Architectury Loom (a Loom fork) |
| Java | 25 | 25 | 25 |
| Custom data on vanilla entities | Data Attachments (`NeoForgeRegistries.ATTACHMENT_TYPES`, codec, `copyOnDeath`, sync) | Data Attachment API (`AttachmentRegistry`, persistent, synced via codecs) | Needs per-loader code or its own wrappers |
| Breeding hook | `BabyEntitySpawnEvent` (both parents and child, child replaceable) | None in Fabric API; needs a Mixin | Per loader |
| Game tests | Vanilla GameTest framework, documented; MDG gametest runs | Server and **client** game tests via Loom (`fabric-api` gametest module) | Per loader |
| Unit tests | MDG `unitTest { }` JUnit integration | Fabric Loader JUnit | Per loader |
| Plain-Java library module | `implementation` + `jarJar(project(...))`; no runtime workaround since 1.21.9 | Subproject dependency + `include` (auto-generates `fabric.mod.json`) | Works, but more subprojects |
| Speed to new MC versions | Days to weeks after release | Usually on release day | Waits on both |

Fabric would also work well. Its main advantages are faster updates and client
game tests. Pick it only if being on the newest version on day one matters
more than having a breeding event without a Mixin.

## Sources

- Mojang version manifest (latest release 26.3, snapshot 26.4-rc-2; Java 25):
  https://piston-meta.mojang.com/mc/game/version_manifest_v2.json
- NeoForge versions on Maven (latest 26.3.0.119, no 26.4 yet):
  https://maven.neoforged.net/api/maven/versions/releases/net/neoforged/neoforge
- NeoForge 26.3 MDK (MDG 2.0.149, neo_version 26.3.0.119, Gradle 9.2.1 wrapper):
  https://github.com/NeoForgeMDKs/MDK-26.3-ModDevGradle
- ModDevGradle README (jar-in-jar, external dependencies in runs since 1.21.9,
  JUnit): https://github.com/neoforged/ModDevGradle
- `BabyEntitySpawnEvent` source (branch 26.3.x):
  https://github.com/neoforged/NeoForge/blob/26.3.x/src/main/java/net/neoforged/neoforge/event/entity/living/BabyEntitySpawnEvent.java
- NeoForge Data Attachments: https://docs.neoforged.net/docs/datastorage/attachments
- NeoForge Game Tests: https://docs.neoforged.net/docs/misc/gametest
- Fabric meta (stable game versions, loader 0.20.1):
  https://meta.fabricmc.net/v2/versions/game,
  https://meta.fabricmc.net/v2/versions/loader
- Fabric API versions (0.169.0+26.3, 0.169.2+26.4):
  https://maven.fabricmc.net/net/fabricmc/fabric-api/fabric-api/maven-metadata.xml
- Fabric example mod (MC 26.3, loader 0.20.1, Loom 1.19-SNAPSHOT,
  `net.fabricmc.fabric-loom`, Java 25): https://github.com/FabricMC/fabric-example-mod
- Fabric Loom docs (plugin IDs for 26.1+, subprojects, `include`):
  https://docs.fabricmc.net/develop/loom/
- Fabric Data Attachments: https://docs.fabricmc.net/develop/serialization/data-attachments
- Fabric automatic testing (Loader JUnit, game tests):
  https://docs.fabricmc.net/develop/automatic-testing
- Architectury API (26.3 branch): https://github.com/architectury/architectury-api
- Gradle current version: https://services.gradle.org/versions/current

# The coat-colour genetics engine is a separate, Minecraft-free module

The Gradle build has two subprojects: `coat-colour-genetics-engine`, a plain Java library with no Minecraft or NeoForge on its classpath, and `mod`, the NeoForge mod that depends on it and bundles it via Jar-in-Jar. The dependency only runs `mod` → engine, and the build itself enforces it: a Minecraft import in the engine doesn't compile. We chose this over a single project because it keeps the genetics pure, deterministic and testable with plain JUnit, and because it survives Minecraft and loader upgrades unchanged.

The engine models **Coat Colour** only. Other heritable traits, such as magical features like horns or wings, are never Loci in this engine. If they're ever modelled genetically, they belong in a separate engine.

## Considered Options

- **Single project with source sets**: simpler build, but nothing stops engine code from importing Minecraft.
- **Horn and wings as Genes in this engine** (as some prior-art mods suggest): rejected to keep the engine about real equine coat genetics only.

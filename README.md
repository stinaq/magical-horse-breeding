# Magical Horse Breeding

A NeoForge mod for Minecraft Java Edition 26.3: breed horses with real equine coat-colour genetics.

## Build and run

Needs a JDK 25 (e.g. `brew install --cask temurin@25`).

- `./gradlew build`: build everything, run the engine tests and check that the mod loads. CI runs this on every push and pull request.
- `./gradlew :coat-colour-genetics-engine:test`: run only the genetics engine tests.
- `./gradlew :mod:test`: run only the mod tests, including a headless check that NeoForge loads the mod.
- `./gradlew :mod:runClient`: launch Minecraft with the mod loaded.

The mod jar is `mod/build/libs/magical-horse-breeding-<version>.jar`, with the engine bundled inside.

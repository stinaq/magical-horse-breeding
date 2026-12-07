# How vanilla horses work and where a mod can hook in

Research for [issue #3](https://github.com/stinaq/magical-horse-breeding/issues/3). Researched on 2026-12-07.

## Summary

- **Target version:** Minecraft Java **26.3** (released 2026-09-15) is the latest stable release. 26.4 is at release candidate 2 and is due on 2026-12-08, so re-check these findings once the loaders support it.
- **No more obfuscation:** Since 26.1 the game ships unobfuscated, so the class and method names below are Mojang's own names. Fabric dropped Yarn, its own set of names, and now uses Mojang's names, the same as NeoForge. Mixin targets are therefore the same on both loaders.
- **Colour model:** A vanilla horse stores one int, `Variant`, made from 7 colours and 5 markings. It is saved to disk and synced to the client automatically. If the server calls `Horse#setVariantAndMarkings(...)`, every client renders the new look with no client code from us. That is enough for the walking skeleton.
- **Breeding:** All foal creation runs through `Animal#spawnChildFromBreeding`. That method calls `Horse#getBreedOffspring`, which picks the foal's colour and markings from the parents with fixed odds. A mod can overwrite the result before the foal enters the world.
- **Storing the Genotype:** Both loaders have a first-party API for attaching data to an entity. Fabric has the Data Attachment API and NeoForge has data attachments. Both handle saving and optional client sync. They are separate APIs with no shared code, so an Architectury project needs a thin per-loader wrapper.
- **Hook points:** NeoForge has a ready-made breeding event, `BabyEntitySpawnEvent`. Fabric API has no breeding event, so on Fabric breeding needs a mixin. Both loaders have an "entity joined the world" event, which covers Wild Horses and horses from old saves.

## Background for new modders

- **Entity:** Anything that moves in the world, such as a horse, a player or an arrow. Each kind of entity is a Java class. A horse is `net.minecraft.world.entity.animal.equine.Horse`.
- **Logical server and client:** Game logic, including breeding, spawning and saving, runs on the **server**. This is true in single player too, where a built-in server runs alongside the client. The **client** only draws what the server tells it. So the Genotype has to live on the server, and the client sees it only if we sync it.
- **Synched entity data:** Vanilla's way to copy a small value from the server to every client that can see an entity. Horses use it for `Variant`.
- **Mixin:** A library that both loaders ship. It lets a mod inject code into a vanilla method, for example "run my code at the end of `Horse.finalizeSpawn`". Mixins are powerful but fragile: if Mojang renames or rewrites the target method, the mixin breaks. Prefer loader events when one exists.
- **Event:** A loader-provided callback, for example "a baby animal is about to spawn". Events are more stable than mixins across Minecraft updates.

## 1. The horse entity and its colour/marking model

### Class hierarchy (26.3)

`Entity` → `LivingEntity` → `Mob` → `PathfinderMob` → `AgeableMob` → `Animal` → `AbstractHorse` → `Horse`

These classes are in `net.minecraft.world.entity.animal.equine` and `net.minecraft.world.entity`. Donkeys, mules, llamas, and skeleton and zombie horses are sibling classes that also extend `AbstractHorse`. Only `Horse` has colours and markings.

### The `Variant` int

`Horse` packs colour and markings into one synched int, `DATA_ID_TYPE_VARIANT`:

```
typeVariant = (colour.id & 0xFF) | ((markings.id << 8) & 0xFF00)
```

| Colour enum `Variant` | id | serialized name | | Markings enum `Markings` | id | meaning |
|---|---|---|---|---|---|---|
| `WHITE` | 0 | `white` | | `NONE` | 0 | no markings |
| `CREAMY` | 1 | `creamy` | | `WHITE` | 1 | white stockings and blaze |
| `CHESTNUT` | 2 | `chestnut` | | `WHITE_FIELD` | 2 | large white patches |
| `BROWN` | 3 | `brown` | | `WHITE_DOTS` | 3 | white spots |
| `BLACK` | 4 | `black` | | `BLACK_DOTS` | 4 | black spots |
| `GRAY` | 5 | `gray` | | | | |
| `DARK_BROWN` | 6 | `dark_brown` | | | | |

That gives 7 × 5 = 35 combinations. In saved data the value is `Variant: colour + 256 × markings`, for example `260` for a black horse with white stockings and blaze.

Useful methods on `Horse`:

- `getVariant()` / `setVariant(Variant)` read and write the colour only.
- `getMarkings()` reads the markings.
- `setVariantAndMarkings(Variant, Markings)` writes both.
- `getTypeVariant()` / `setTypeVariant(int)` read and write the packed int.

Persistence uses the 26.x save API, `ValueOutput`/`ValueInput`: `addAdditionalSaveData` writes `Variant`, and `readAdditionalSaveData` reads it back with a default of 0. The colour, but not the markings, is also exposed as the data component `minecraft:horse/variant` (`DataComponents.HORSE_VARIANT`). This is how spawn eggs and similar items can carry a colour.

Both enums look up ids with `ByIdMap.continuous(..., OutOfBoundsStrategy.WRAP)`, so an out-of-range id wraps around. The wiki says unknown values give a white horse. That may describe older versions, and it doesn't matter as long as we only write valid ids.

**Meaning for the mod:** The 7 colours are the vanilla palette that Coat Colours map onto. The markings give 5 more white or dot patterns that can approximate white-pattern genes, such as white stockings and blaze, or appaloosa-like spots.

Sources: bytecode of `Horse`, `Variant` and `Markings` in the 26.3 client jar. The Minecraft Wiki [Horse](https://minecraft.wiki/w/Horse) page covers the same model, including the variant table and NBT.

## 2. Breeding: how a foal is made and what it inherits

### Flow

1. **Love mode:** A player feeds a tamed adult horse a golden carrot, golden apple or enchanted golden apple. `AbstractHorse#handleEating` then calls `Animal#setInLove(player)`. The `minecraft:horse_food` item tag also lists wheat, sugar, hay, apples and carrots, but those only heal the horse, grow a foal or raise its temper.
2. **Pairing:** `BreedGoal` walks two in-love horses together. `Horse#canMate(Animal)` requires that the partner is a `Horse` or `Donkey` and that both pass `canParent()`. `canParent()` requires the horse to be tamed, not a baby, not ridden and in love.
3. **`Animal#spawnChildFromBreeding(ServerLevel, Animal partner)`:**
   1. Calls `getBreedOffspring(level, partner)` to create the child entity. The child is not in the world yet.
   2. Calls `child.setBaby(true)` and positions the child at the parent.
   3. Calls `finalizeSpawnChildFromBreeding(level, partner, child)`. This awards the breed statistic and advancement, sets both parents' breeding cooldown to 6000 ticks (5 minutes), resets love mode and drops 1 to 7 XP.
   4. Calls `level.addFreshEntityWithPassengers(child)`, which puts the foal into the world.

### What `Horse#getBreedOffspring` does

- **Mule:** If the partner is a `Donkey`, the method creates a `Mule`, and no colour logic runs.
- **Horse foal:** Otherwise it creates a `Horse` with `EntitySpawnReason.BREEDING` and picks colour and markings:

| | from this parent | from partner | random |
|---|---|---|---|
| Colour (`random.nextInt(9)`) | 0–3 → 4/9 | 4–7 → 4/9 | 8 → 1/9, any of the 7 |
| Markings (`random.nextInt(5)`) | 0–1 → 2/5 | 2–3 → 2/5 | 4 → 1/5, any of the 5 |

  The "random" pick can land on a parent's value, so the effective chance of a new colour is a bit lower than 1/9.
- **Stats:** `AbstractHorse#setOffspringAttributes` then sets max health, jump strength and movement speed through `createOffspringAttribute(a, b, min, max, random)`. Per stat:
  - `spread = |a − b| + 0.3 × (max − min)`
  - `r = (rand + rand + rand) / 3 − 0.5`, a bell-ish value in [−0.5, 0.5]
  - `value = (a + b) / 2 + spread × r`
  - A value outside [min, max] is reflected back inside.

  The ranges are health 15–30, speed 0.1125–0.3375 and jump 0.4–1.0. The wiki describes the same algorithm, in place since 1.19.4.

**Meaning for the mod:** Vanilla colour inheritance is "copy a parent, or roll a random colour". It ignores genetics entirely. We replace it: after `getBreedOffspring` returns and before the foal joins the world, compute the foal's Genotype from both parents with the genetics engine, attach it, and call `setVariantAndMarkings` with the mapped Coat Colour. Stat inheritance can stay vanilla.

Sources: bytecode of `Horse`, `AbstractHorse` and `Animal` (26.3); NeoForge's patch to [`Animal.java`](https://github.com/neoforged/NeoForge/blob/26.3.x/patches/net/minecraft/world/entity/animal/Animal.java.patch), which shows the vanilla `spawnChildFromBreeding` source; the item tag `data/minecraft/tags/item/horse_food.json` in the jar; Minecraft Wiki [Horse § Breeding](https://minecraft.wiki/w/Horse#Breeding).

## 3. Natural spawning (Wild Horses)

### Where and how many

In 26.x, biome mob spawns are an environment attribute in the biome JSON: `attributes."minecraft:gameplay/natural_mob_spawns".spawns_by_category.creature`. Horses appear in these biomes:

| Biome | Herd size | Weight / total creature weight |
|---|---|---|
| `plains` | 2–6 (uniform) | 5 / 46 |
| `sunflower_plains` | 2–6 | 5 / 46 |
| `savanna` | 2–6 | 1 / 52 |
| `windswept_savanna` | 2–6 | 1 / 52 |
| `savanna_plateau` | 2–6 | 1 / 68 |

Horses also come from village structure pieces (`data/minecraft/structure/village/common/animals/horses_1..5.nbt`), spawn eggs and `/summon`.

### How a spawned horse gets its look

`Mob#finalizeSpawn(level, difficulty, EntitySpawnReason, SpawnGroupData)` runs once when the game creates a new mob, but not when it loads one from disk. It runs for natural spawns, chunk generation, structures (`EntitySpawnReason.STRUCTURE`), spawn eggs and commands. The `SpawnGroupData` object is shared by all members of one herd.

`Horse#finalizeSpawn` works like this:

- **Shared colour:** If the group data is already a `Horse.HorseGroupData`, the horse takes that colour. Otherwise it picks a random colour and creates a `HorseGroupData(colour)` for the rest of the herd. So **a herd shares one colour**.
- **Own markings:** Each horse rolls its own random markings.
- **Stats:** `AbstractHorse#finalizeSpawn` randomises health, speed and jump through `randomizeAttributes`.
- **Babies:** `AgeableMob#finalizeSpawn` may make a herd member a baby. The first horse of a group is never a baby. The wiki says 20% of spawned horses are foals. In the 26.3 bytecode, though, `HorseGroupData` uses the default baby chance of 0.05, while the 0.2 chance in `AbstractHorse` only applies when no group data exists yet. The exact chance is unverified, and it doesn't matter for the skeleton.

**Meaning for the mod:** A Wild Horse needs a random Genotype assigned when it first spawns. Its vanilla variant should then be overwritten with the mapped Coat Colour, and this has to happen **after** vanilla's `finalizeSpawn` or vanilla overwrites it again. The vanilla design has a herd sharing a colour. If we want herds to look related, the herd's `SpawnGroupData` is where a shared "herd gene pool" could live.

Sources: biome JSONs under `data/minecraft/worldgen/biome/` and bytecode of `Horse`, `AbstractHorse`, `AgeableMob` and `StructureTemplate` in the 26.3 jar; Minecraft Wiki [Horse § Spawning](https://minecraft.wiki/w/Horse#Spawning).

## 4. How textures are chosen and rendered

Since 1.21.2, rendering is split into two steps:

1. **Extract:** Copy what is needed from the entity into a plain **render state** object.
2. **Render:** Draw from that render state only.

For horses (client classes in `net.minecraft.client.renderer.entity`):

- **`HorseRenderer#extractRenderState(Horse, HorseRenderState, float)`** copies `horse.getVariant()`, `horse.getMarkings()` and the armour item into `HorseRenderState` (fields `variant` and `markings`).
- **`HorseRenderer#getTextureLocation(HorseRenderState)`** looks up `LOCATION_BY_VARIANT`, a `Map<Variant, HorseTextures(adult, baby)>`, and picks the adult or baby texture.
- **`HorseMarkingLayer`** is a render layer drawn on top of the base texture. It uses `LOCATION_BY_MARKINGS`, renders translucent, and `NONE` maps to an invisible texture.
- **Equipment:** Saddle and armour are further layers, under `textures/entity/equipment/horse_saddle/` and `textures/entity/equipment/horse_body/`.
- **Models:** `HorseModel` is the adult model and `BabyHorseModel` the foal model. Foals have had their own model and textures since 26.1.

Texture files, all under `assets/minecraft/textures/entity/horse/`:

- **Base coats:** `horse_{white,creamy,chestnut,brown,black,gray,darkbrown}.png`, each with a `_baby` version.
- **Markings:** `horse_markings_{white,whitefield,whitedots,blackdots}.png`, each with a `_baby` version.

**Meaning for the mod:**

- **Walking skeleton:** Map each Coat Colour to one of the 35 vanilla (colour, markings) pairs and call `setVariantAndMarkings` on the server. The vanilla renderer does the rest. No client code is needed, and the Genotype doesn't even need to be synced to the client.
- **Later, for real coat textures such as dun, roan, tobiano or grey-with-age:** The client needs the Coat Colour, so sync it. Then add a custom render layer, or mixin into `HorseRenderer#extractRenderState`/`getTextureLocation` and extend the render state.
  - Fabric registers extra layers with `LivingEntityRenderLayerRegistrationCallback` in the rendering API.
  - NeoForge uses `EntityRenderersEvent.AddLayers`.
  - A resource pack can only replace the 7 + 4 vanilla textures. It can't add new ones.

Sources: bytecode of `HorseRenderer`, `HorseRenderer$HorseTextures`, `HorseRenderState` and `HorseMarkingLayer`, and the asset listing of the 26.3 client jar.

## 5. Attaching, persisting and syncing a Genotype on a vanilla horse

There are three options. The loader APIs are the recommended route.

### Option A: Fabric Data Attachment API (`fabric-data-attachment-api-v1`)

```java
public static final AttachmentType<Genotype> GENOTYPE = AttachmentRegistry.create(
    Identifier.fromNamespaceAndPath(MOD_ID, "genotype"),
    b -> b.persistent(Genotype.CODEC)                          // save to disk
          .syncWith(Genotype.STREAM_CODEC, AttachmentSyncPredicate.all())  // optional: send to clients
);
// on any Entity:
horse.setAttached(GENOTYPE, genotype);
Genotype g = horse.getAttached(GENOTYPE);   // null if absent
horse.hasAttached(GENOTYPE);
```

- **Builder:** `persistent(Codec)`, `syncWith(StreamCodec, AttachmentSyncPredicate[, maxSyncSize])`, `initializer(Supplier)`, `copyOnDeath()`.
- **Mutation:** Values should be **immutable**. Replace them with `setAttached` or `modifyAttached` so that saving and syncing fire.
- **Registration:** The class holding the `AttachmentType` must be loaded from `ModInitializer#onInitialize`. Otherwise the attachment is never registered and saving breaks.
- **Version:** Available in Fabric API `0.169.0+26.3`, with Fabric Loader `0.20.1`.

### Option B: NeoForge data attachments

```java
static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
    DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MOD_ID);
static final Supplier<AttachmentType<Genotype>> GENOTYPE = ATTACHMENT_TYPES.register("genotype",
    () -> AttachmentType.builder(() -> Genotype.DEFAULT)
            .serialize(Genotype.MAP_CODEC)       // save to disk
            .sync(Genotype.STREAM_CODEC)         // optional: send to clients
            .build());
// on any Entity:
horse.setData(GENOTYPE, genotype);
horse.getData(GENOTYPE);   // NOTE: creates and attaches the default if absent
horse.hasData(GENOTYPE);
```

- **Saving:** Persistence needs a serializer (`serialize(MapCodec)`, `IAttachmentSerializer` or `ValueIOSerializable`). Without one, the data is lost on reload.
- **Syncing:** Client sync happens automatically on `setData` and `removeData` when `sync(...)` is configured. Use `syncData(type)` for manual syncs.
- **Watch out:** `getData` silently creates a default value. Use `hasData` to ask "does this horse have a Genotype yet?".
- **Version:** NeoForge for 26.3 is the `26.3.0.x` line (latest `26.3.0.119` on maven), and the docs site's newest version label is 26.1.

### Option C: Loader-neutral mixin (what vanilla itself does)

- **Save and load:** Mixin into `Horse#addAdditionalSaveData(ValueOutput)` and `readAdditionalSaveData(ValueInput)` to write and read a `Genotype` field.
- **Client sync:** Add a field to the horse via a mixin, or use an interface the mixin implements. For sync, register an extra `EntityDataAccessor` in `defineSynchedData`.
- **Trade-off:** This works the same on both loaders, but adding synched data ids to a vanilla entity is fragile when other mods do the same. Prefer A or B. With Architectury, write a common `GenotypeStorage` interface and implement it per platform with A or B.

### Do we need client sync?

Not for the walking skeleton, because the vanilla `Variant` already syncs. We need it later for custom textures, or for showing the Genotype in a client UI such as a tooltip or a breeding screen.

Sources: Fabric docs [Data Attachments (26.2)](https://docs.fabricmc.net/26.2/develop/serialization/data-attachments) and [`AttachmentRegistry.java` on the 26.3 branch](https://github.com/FabricMC/fabric-api/blob/26.3/fabric-data-attachment-api-v1/src/main/java/net/fabricmc/fabric/api/attachment/v1/AttachmentRegistry.java); NeoForge docs [Data Attachments](https://docs.neoforged.net/docs/datastorage/attachments); version metadata from [meta.fabricmc.net](https://meta.fabricmc.net/v2/versions/loader), [Fabric maven](https://maven.fabricmc.net/net/fabricmc/fabric-api/fabric-api/maven-metadata.xml) and [NeoForge maven](https://maven.neoforged.net/releases/net/neoforged/neoforge/maven-metadata.xml).

## 6. Concrete hook points per loader

| Need | NeoForge | Fabric | Mixin target (either loader) |
|---|---|---|---|
| **Foal Genotype from parents** | `BabyEntitySpawnEvent` (cancellable). Fired inside `Animal#spawnChildFromBreeding` right after `getBreedOffspring`, before the child is added. Gives `getParentA()`, `getParentB()`, `getChild()` and `getCausedByPlayer()`. | No breeding event in Fabric API, so use a mixin. | `@Inject(at = @At("RETURN"))` on `Horse#getBreedOffspring(ServerLevel, AgeableMob)`: `this` and `partner` are the parents and the return value is the foal. Alternatively, `@At("HEAD")` on `Animal#finalizeSpawnChildFromBreeding(ServerLevel, Animal, AgeableMob)`, which runs before the foal is added. |
| **Wild Horse Genotype on first spawn** | `EntityJoinLevelEvent`: on the server, if the entity is a `Horse` without a Genotype, assign one. Do not use `FinalizeSpawnEvent` alone, because it fires **before** `finalizeSpawn` and vanilla then overwrites the variant. | `ServerEntityEvents.ENTITY_LOAD` fires when an entity is in a `ServerLevel`, both newly spawned and loaded from disk. | `@Inject(at = @At("TAIL"))` on `Horse#finalizeSpawn(...)`. This has access to the herd's `SpawnGroupData` and the `EntitySpawnReason`. |
| **Horses from saves made before the mod** | `EntityJoinLevelEvent` with `loadedFromDisk()` and no Genotype: derive one consistent with the current vanilla variant. | `ServerEntityEvents.ENTITY_LOAD`, same logic. | n/a |
| **Persist and sync Genotype** | Data attachment (§5B) | Data Attachment API (§5A) | `add/readAdditionalSaveData` (§5C) |
| **Change biome spawns** (not needed now) | Biome modifiers (`neoforge:add_spawns`) | `BiomeModifications` (`fabric-biome-api-v1`) | n/a |
| **Custom coat rendering** (later) | `EntityRenderersEvent.AddLayers` | `LivingEntityRenderLayerRegistrationCallback` | `HorseRenderer#extractRenderState` / `getTextureLocation` |

Notes:

- **Same names on both loaders:** Since 26.1 both loaders use Mojang's names, so the mixin targets above are identical on Fabric and NeoForge. NeoForge supports mixins declared in `neoforge.mods.toml`, so with Architectury a mixin in the common module covers both loaders. That makes the mixin route attractive for breeding, the one place Fabric has no event.
- **Hook ordering for a foal:** `getBreedOffspring` sets a vanilla random variant first. Our hook runs afterwards and overwrites it. Only afterwards does the foal enter the world, where `EntityJoinLevelEvent`/`ENTITY_LOAD` fires. That handler must therefore **skip horses that already have a Genotype**, so the bred Genotype isn't replaced by a random one.
- **Mules:** `getBreedOffspring` returns a `Mule` for horse × donkey. Our breeding hook should check `child instanceof Horse`.
- **Spawn eggs carrying a colour:** Spawn eggs and other items with `minecraft:horse/variant` apply their colour through `applyImplicitComponent`. Decide whether a Genotype should be derived from that colour.

Sources: NeoForge 26.3.x sources for [`BabyEntitySpawnEvent`](https://github.com/neoforged/NeoForge/blob/26.3.x/src/main/java/net/neoforged/neoforge/event/entity/living/BabyEntitySpawnEvent.java), [`FinalizeSpawnEvent`](https://github.com/neoforged/NeoForge/blob/26.3.x/src/main/java/net/neoforged/neoforge/event/entity/living/FinalizeSpawnEvent.java) and [`EntityJoinLevelEvent`](https://github.com/neoforged/NeoForge/blob/26.3.x/src/main/java/net/neoforged/neoforge/event/entity/EntityJoinLevelEvent.java); Fabric API 26.3 [`ServerEntityEvents`](https://github.com/FabricMC/fabric-api/blob/26.3/fabric-lifecycle-events-v1/src/main/java/net/fabricmc/fabric/api/event/lifecycle/v1/ServerEntityEvents.java) and the [`fabric-biome-api-v1`](https://github.com/FabricMC/fabric-api/tree/26.3/fabric-biome-api-v1) module. The `fabric-entity-events-v1` module on 26.3 was checked and has no breeding event. The render-layer registration names come from prior knowledge of the loader APIs and were not re-checked against 26.3.

## Method and caveats

- **How the vanilla facts were checked:** They were read from the official **26.3 client jar**, downloaded through Mojang's [version manifest](https://piston-meta.mojang.com/mc/game/version_manifest_v2.json). Because 26.x is unobfuscated, class, method and field names are Mojang's own. No JDK was available, so I read class files with a small constant-pool and bytecode reference dumper rather than a decompiler.
  - Facts read that way: method names and signatures, constants, call order and the random thresholds.
  - Exact branch logic, such as `nextInt(9) < 4`, is inferred from the constants and call sequence. It agrees with the Minecraft Wiki and with the vanilla source quoted in NeoForge's patches.
- **Unconfirmed:** The baby-spawn chance for wild herds (5% vs the wiki's 20%), see §3.
- **Mappings:** Fabric announced in its [26.1 blog post](https://fabricmc.net/2026/03/14/261.html) that 26.1 is the first unobfuscated version, that Yarn is no longer officially supported, and that Fabric API was renamed to Mojang names. See also [Migrating Mappings](https://docs.fabricmc.net/26.2/develop/porting/mappings/).
- **Version timing:** 26.4 releases 2026-12-08. Class names in this area have been stable through 26.x, but re-verify the mixin targets when bumping versions.
- **Other sources:** [Java Edition version history](https://minecraft.wiki/w/Java_Edition_version_history) on the Minecraft Wiki.

# Prior art: horse genetics in existing Minecraft mods

Research for [#5](https://github.com/stinaq/magical-horse-breeding/issues/5). Checked on 2026-12-07.

**Question:** what prior art exists for horse Coat Colour genetics in Minecraft mods, and what can we learn from it? The aim is to learn from these mods, not to copy them. Most of them are LGPL, GPL or All Rights Reserved; see each licence below.

**Method:** I read the source of every mod that publishes it (cloned at the commit or branch named below). Everything else comes from the mod's Modrinth or CurseForge page and its issue tracker. Claims about source code cite a file path in that repo.

## Summary

| Mod | Loader / MC | Real coat genetics? | Rendering | Entity | Licence | Status |
|---|---|---|---|---|---|---|
| [Realistic Horse Genetics](#1-realistic-horse-genetics-rhg) (sekelsta) | Forge/NeoForge, 1.12.2 to 1.20.4 | **Yes**, about 60 colour and pattern loci plus about 100 stat loci | Textures layered and tinted at runtime | Own entities; optional conversion of vanilla horses | LGPL-3.0+ code, CC-BY 4.0 assets | Dormant: last release Oct 2024 |
| [Icy's Better Horses](#2-icys-better-horses) | Fabric/Forge/NeoForge, 1.20.1 to 26.3 | No. A coat is an index into a per-breed palette | Pre-made PNG per coat | Own entity types per breed (subclass `Horse`) | "Bare Minimum License" (custom) | Active |
| [Mo' Horses](#3-mo-horses-mo-creatures-heritage) | Fabric/Forge/NeoForge, 26.1.2 and 26.3 | No. Fixed kind-to-kind breeding table | Pre-made textures | Own entity types per kind | GPL-3.0 | Active |
| [Wings, Horns, and Hooves](#4-wings-horns-and-hooves-the-ultimate-unicorn-mod) | Forge, 1.18.2 and 1.20.x | Trait "DNA" (horn, wings and so on), not colour | Not documented | Own magical horse entities | ARR | Active, closed source |
| [Canterlands Genetics](#5-canterlands-genetics-swem-add-on) | Forge 1.20.1 (SWEM add-on) | Yes: base colours, dilutes and white patterns | Not documented | SWEM horses | ARR | Active, private-server only |
| [Genetic Animals](#6-genetic-animals-formerly-enhanced-animals) (mokiyoki) | Forge, up to 1.20.1 | Yes, but **no horses** (removed, "planned") | Runtime-layered (other species) | Replaces vanilla animals | ARR | Active |
| [BetterHorses plugin](#7-betterhorses-paper-plugin) | Paper 1.20.6+ | No. Only stat inheritance; vanilla colour enum | Vanilla | Vanilla horses + PDC tags | MIT | Active |

Only RHG models real coat-colour genetics for horses and publishes its source. It is the main prior art. The magical-horse mods all use **discrete kinds** (unicorn, pegasus and so on) with pre-made textures and table-driven breeding. None of them puts magic traits on top of a realistic colour Genotype. That combination looks unclaimed.

---

## 1. Realistic Horse Genetics (RHG)

- **Sources:** [GitHub sekelsta/horse-colors](https://github.com/sekelsta/horse-colors) (read at `master` [`a71f4b5`](https://github.com/sekelsta/horse-colors/tree/a71f4b52e2d2282b07f1839283e421daf2c749ae), 2025-05-25), [Modrinth](https://modrinth.com/mod/realistic-horse-genetics), [CurseForge](https://www.curseforge.com/minecraft/mc-mods/realistic-horse-genetics), [wiki](https://github.com/sekelsta/horse-colors/wiki).
- **Loader and versions:** Forge for 1.12.2 to 1.20.1, NeoForge for 1.20.1 to 1.20.4. Each MC version has its own git branch (`1.12.2` … `1.20.2`, `master` = 1.20.4). The latest release is `1.20.4-13.5` (2024-10-18; the last upload was a 1.18.2 backport on 2024-10-28) according to the [Modrinth version API](https://api.modrinth.com/v2/project/realistic-horse-genetics/version). There is no 1.20.5+ or 1.21 port. A Fabric port was declined: "that would involve a major rewrite which I simply don't have time for" ([#55](https://github.com/sekelsta/horse-colors/issues/55)). In [#90](https://github.com/sekelsta/horse-colors/issues/90) the author points users to her Vintage Story horse work, so treat the mod as **dormant**.
- **Licence:** `license.txt`: "Everything in src/main/resources/assets is licensed under CC-BY 4.0 or later. Everything else is licensed under LGPL 3 or later." Modrinth lists `LGPL-3.0-only`. Note that `gradle.properties` says `mod_license=MIT`, which contradicts both. Some textures come from third-party artists (`credits.txt`).

### Genes modelled

`EquineGenome.Gene` (in `src/main/java/horse_colors/entity/genetics/EquineGenome.java`) is one enum of 158 loci, covering horses, donkeys and mules:

- **Base colour:** `extension` (E/e), `agouti` (black, seal brown, bay), `liver`, `dark_red`, `liver_boost`, `rufous`, `dense`.
- **Dilutions:** `cream` (multi-allelic: wildtype, snowdrop, pearl, cream, plus a "lighter shade" allele), `champagne`, `silver`, `dun` (nd2, nd1, dun, donkey dun), `light_dun`, `cameo`, `ivory`, `mushroom`.
- **Modifiers:** `flaxen1/2`, `flaxen_boost`, `sooty1-3`, `dapple`, `light_belly` and `mealy1/2`, `gray_mane1/2`, `stripe_width`, `cross`, `reduced_points`, `light_legs`.
- **Gray:** `gray`, `slow_gray1-3`, `gray_suppression`, `gray_melanoma`.
- **White patterns:** `KIT` (tobiano, sabino, roan, W alleles, all on one multi-allelic locus), `MITF` (splash), `PAX3`, `frame` (overo, lethal white), `rabicano`, `white_star`, `white_forelegs/hindlegs`, `white_suppression`.
- **Leopard complex:** `leopard`, `PATN1-3`, `PATN_boost1/2`, `leopard_suppression1/2`, `marble`, `tyger`.
- **Non-colour loci:** eye colour (`blue_eye_shade*`, `brown_eye_shade*`, `tiger_eye`), size (`LCORL`, `HMGA2`, `size*`, `donkey_size*`), stats as polygenic sums (`speed0-11`, `jump0-11`, `health0-11`, `athletics0-7`), `immune*`, `mhc*`, `double_ovulation`.
- **Linkage:** `listLinkages()` models recombination between neighbouring loci. Extension and KIT are 3 cM apart, and agouti and light_belly are fully linked. `Genome.inheritGenes()` walks the loci and switches parental strand with probability `p`, then applies a configurable mutation chance.

Health effects are tied to genes: lethal white, deafness, MCOA (silver), melanoma (gray), ERU and CSNB (leopard). See `getBookContents()`.

### How a Genotype is represented and saved

- **In memory:** a single Java `String` in which **each `char` is one allele**. The index is `2 * gene.ordinal() + n` (n = 0/1 for the two chromosomes); see `Genome.getAllele/setAllele`. The string lives in a `SynchedEntityData` `STRING` field (`GENES` in `entity/AbstractHorseGenetic.java`), so it syncs to clients automatically.
- **On disk (NBT):** `compound.putString("Genes", getBase64())`, one base64 character per allele. Gene books and unborn foals use a different hex format (`genesToString()`: `M`/`F` sex prefix + two hex digits per allele).
- **Consequence:** the on-disk format depends on the **enum ordinal order**. Loci can only be appended, and retired loci must stay (see `DEPRECATED_donkey_dun`). `genesFromString` also has a legacy branch for strings saved before the sex prefix existed.
- **Wild populations:** breeds are data-driven JSON (`data/horse_colors/breeds/horse/*.json`, loaded by `BreedManager extends SimpleJsonResourceReloadListener`). Each locus lists cumulative allele frequencies, e.g. `"cream": [0.95, 0, 0, 0, 1]`. Different spawn biomes use different breeds.
- **Per-horse randomness:** an int seed (`HORSE_RANDOM`) feeds a `RandomSupplier` for non-genetic variation such as the exact white-marking shape (`leg_white`, `face_white`, `star_choice`, `roan_density`, `shade` …). The same Genotype can therefore look slightly different on two horses.

### How Coat Colours are rendered

All layering and tinting happens **at runtime, on the client**:

1. `HorseColorCalculator` turns the Genotype into pigment values (`Pigment(color, concentration, white)`) for eumelanin and pheomelanin. It does not pick a texture name.
2. `setTexturePaths()` builds a `TextureLayerGroup`: an ordered list of `TextureLayer`s, each with a greyscale or mask PNG, a blend `Type` (`NORMAL`, `MASK`, `SHADE`, `HIGHLIGHT`, `POWER`, `ROOT`, `NO_ALPHA`) and a tint colour.
3. `CustomLayeredTexture extends AbstractTexture` composites the layers pixel by pixel into a `NativeImage` and uploads it to the GPU.
4. `HorseGeneticRenderer.getTextureLocation()` caches one `ResourceLocation` per distinct `TextureLayerGroup` in a static `HashMap` (`LAYERED_LOCATION_CACHE`) and registers it with the `TextureManager`. The cache is never evicted (as read in the source).

The jar ships **about 150 horse PNG layers** (168 PNGs in total, including armour, GUI and items). For example: `gray/` 39, `socks/` 32, `pinto/` 17, `leopard/` 14, `face/` 13, `mealy/` 7. From these it composes a practically unbounded number of coats. The model is based on the 1.12 DrZhark (Mo' Creatures) horse model ([Modrinth page](https://modrinth.com/mod/realistic-horse-genetics)), with its own `HorseGeneticModel` (718 lines).

### How Genotypes are shown to players

- **Gene Book:** use a vanilla book on a tamed horse to get a `gene_book` item holding the hex Genotype string, species and entity UUID (`AbstractHorseGenetic.itemInteract`). The book screen (`client/GeneBookScreen.java`) shows pages of genes and judged traits ("health", "immune", and so on). Two configs control it: `bookShowsGenes` and `bookShowsTraits` (`HorseConfig.java`).
- **Horse GUI:** `client/HorseGui.java` adds height in hands and cm, plus a "miniature"/"large" label.
- Optionally, genetic stats replace vanilla stats (`useGeneticStats`).

### Vanilla horses: replace or new entity?

RHG uses **new entities**: `HorseGeneticEntity`, `DonkeyGeneticEntity` and `MuleGeneticEntity`, all extending `AbstractHorseGenetic extends AbstractChestedHorse`, so they are **not** `Horse` instances. Config:

- `blockVanillaHorseSpawns` / `blockVanillaDonkeySpawns` default to `true`.
- `convertVanillaHorses/Donkeys/Mules` default to `false`. When enabled, `world/HorseReplacer.java` listens on `EntityJoinLevelEvent`, copies the vanilla horse into a new genetic entity, marks the original `converted` and cancels the join.

### How breeding changes

- Sexes (`enableGenders`), with stallion jealousy and herding AI.
- Pregnancy: unborn foals are stored as NBT on the mare (`pregnant_since`, child Genotype strings) and born later. Twins are possible via `double_ovulation`.
- Fertility and infertility potions, a sex-change item, and optional autobreeding.
- Rebreed cooldowns depend on sex. Horse × donkey gives a mule, with a species-aware genome.
- Foals grow gradually (`foalsGrowGradually`). Gray horses whiten with age (`grayGradually`).

### Known pitfalls and issues

- **Not a `Horse`:** other mods that check `instanceof Horse` ignore RHG horses, for example a horse flute ([#54](https://github.com/sekelsta/horse-colors/issues/54)). RHG ships compat tags for Farmer's Delight and Horse Expert ([#69](https://github.com/sekelsta/horse-colors/issues/69), [#73](https://github.com/sekelsta/horse-colors/issues/73)).
- **Conversion is one-way and lossy:** converted horses got very different colours and stats, and disappeared when the mod was removed ([#90](https://github.com/sekelsta/horse-colors/issues/90)). That makes the mod hard to add to existing worlds.
- **Rendering incompatibilities:** with OptiFine, horses rendered as pigs ([#53](https://github.com/sekelsta/horse-colors/issues/53)) or as blank white textures ([#10](https://github.com/sekelsta/horse-colors/issues/10)). The custom entity also has a shorter render distance than vanilla, closed as "won't fix" ([#58](https://github.com/sekelsta/horse-colors/issues/58)).
- **Spawning:** horses failed to spawn on some versions and biomes ([#67](https://github.com/sekelsta/horse-colors/issues/67), [#68](https://github.com/sekelsta/horse-colors/issues/68)), and village horses ignored the world seed ([#8](https://github.com/sekelsta/horse-colors/issues/8)).
- **Porting cost:** the code is spread across one branch per MC version and is tightly bound to the loader API, e.g. `ItemStack.getTag()` for gene books, which 1.20.5 data components broke. That is why there is no Fabric port and no 1.21 version.
- **Ordinal-indexed storage:** see above. Fragile, but it works if loci are only ever appended.

---

## 2. Icy's Better Horses

- **Sources:** [Modrinth](https://modrinth.com/mod/icys-better-horses), [GitHub Icywhenhot/Icy-s-Better-Horses](https://github.com/Icywhenhot/Icy-s-Better-Horses) (read branch `26.3-neo`, pushed 2026-12-07).
- **Loader and versions:** Fabric, Forge and NeoForge across 1.20.1, 1.21.1, 1.21.11, 26.1.2, 26.2 and 26.3, with one git branch per loader and version. `mod_version=2.5.0` on 26.3.
- **Licence:** a custom "Bare Minimum License v1.0" (`LICENSE`). The code may be reused with attribution. The assets may **not** be extracted or reused, and there is an anti-reposting clause.
- **Genes:** no Mendelian loci. The page says "every horse carries persistent genetics for its gender, breed, coat, health, speed, and jump strength". In code, the coat is an **integer index** into a per-breed palette (`entity/BhBreedCoats.java`, e.g. Andalusian: `bay, gray, white, azabache, dark_bay, flaxen_chestnut, rose_grey, pearl`). Foals inherit one parent's coat index or, by chance, roll a different coat from the palette (`BhBreedHorse.bhInheritCoat`).
- **Saved as:** an `int` in NBT `BH_Coat`, synced via `EntityDataAccessor<Integer>`.
- **Rendering:** **pre-made PNGs**, one per breed and coat (about 15–25 per breed folder, e.g. `textures/entity/horse/shire/` has 24). Vanilla renderers are patched through mixins (`AbstractHorseRendererMixin`, `HorseMarkingLayerMixin`).
- **Shown to players:** a "Stable Handbook" GUI with portraits and a HUD.
- **Entity:** 15 breeds as their own entity types that subclass vanilla `Horse` (`BhBreedHorse extends Horse`), plus custom mules and donkeys. Subclassing `Horse` avoids RHG's `instanceof` compatibility problem.
- **Breeding:** mixed breeds and stat inheritance that can exceed both parents (`EquineBreedingMixin`).
- **Pitfalls:** the texture count grows linearly with every coat added. Coat inheritance is not genetic, so two chestnuts can produce a bay.

## 3. Mo' Horses (Mo' Creatures heritage)

- **Sources:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/mohorses), [GitHub dillasyx/MoHorses](https://github.com/dillasyx/MoHorses) (read `main`, pushed 2026-11-29).
- **Loader and versions:** a single multiloader codebase (`common/`, `fabric/`, `forge/`, `neoforge/`) for MC 26.1.2 and 26.3.
- **Licence:** GPL-3.0. Textures are based on the original Mo' Creatures art; the page credits BlockDaddy.
- **Genes:** none. `entity/HorseKind.java` is an enum of kinds (zebra, zorse, nightmare, bat horse, unicorn, pegasus, dark pegasus, fairy horse, undead and skeleton variants, ghosts). Each kind declares its shape (`HORSE`, `UNICORN`, `WINGED`, `FAIRY`), armour rule, flight, fire immunity and textures. Breeding is a fixed table (`offspringKind`) plus essence items. For example, nightmare + Essence of Light gives a unicorn, and unicorn + pegasus gives a fairy horse, which **consumes the parents** (`spawnChildFromBreeding`).
- **Rendering:** pre-made textures (154 entity PNGs), with horn and wing geometry added to the vanilla horse model.
- **Entity:** one class `MoHorse`, one entity type per kind. Vanilla horses are untouched, apart from essences applied to them (`VanillaHorseEssences`).
- **Relevance:** the best current open-source reference for **unicorn, pegasus and fairy (alicorn-like) shapes** as model variants on the vanilla horse, and for a multiloader layout.

## 4. Wings, Horns, and Hooves: The Ultimate Unicorn Mod

- **Sources:** [Modrinth](https://modrinth.com/mod/wings-horns-and-hooves-the-ultimate-unicorn-mod). No public source.
- **Loader and versions:** Forge, 1.18.2 and 1.20.1–1.20.2. The description claims a lineage back to 1.7.10.
- **Licence:** ARR.
- **Genes:** "these magical horses have DNA, and can pass on all or some of their traits to their children! Want a flying horse with a unicorn horn? Breed a pegasus and a unicorn!" Seven magical types (Unicorn, Pegasus, Nightmare, Destrier, Hippocamp, Kirin, Reindeer), a "DNA tester" item, and secret "mutant" breeds ("Ultimate Unicorns"). The traits are **magical features**, not coat colour.
- **Relevance:** the closest concept to our alicorn (unicorn × pegasus by inheritance rather than by recipe). We can't see the implementation.

## 5. Canterlands Genetics (SWEM add-on)

- **Sources:** [CurseForge (client)](https://www.curseforge.com/minecraft/mc-mods/canterlands-genetics-client). No public source.
- **Loader and versions:** Forge 1.20.1. An add-on to SWEM (Star Worm Equestrian Mod) for one private server; "not intended for public usage". Updated 2026-12-01.
- **Licence:** ARR.
- **Genes:** bay, chestnut and black bases, gray; cream, champagne and dun dilutes; tobiano, roan, leopard, splashed white (SW), PATN1, overo and sabino patterns; heterozygous and homozygous states. Planned: "dynamic textures" for progressive graying, genetic health and veterinary care.
- **Relevance:** shows that the equestrian roleplay community wants real genetics. Rendering approach unknown.

## 6. Genetic Animals (formerly Enhanced Animals)

- **Sources:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/genetic-animals), [Modrinth](https://modrinth.com/mod/genetic-animals). No public source found.
- **Loader and versions:** Forge only, up to 1.20.1 (0.11.21, 2026-11-20). Author mokiyoki.
- **Licence:** ARR.
- **Horses:** **not currently included**. The page lists horses as planned ("such as horses, bees, parrots…"). Older releases had genetic horses, donkeys and cats, which were removed "until I can get them working properly" (per the 0.5.12 release notes surfaced in search; I could not open the notes directly).
- **Design:** replaces vanilla animals with its own entities by default. Visible traits (colour, size, body shape) come from genes. The GUI shows sex, hunger, pregnancy, and sire/dam names.
- **Relevance:** a long-running multi-species genetics mod that tried horses and pulled them. That is a signal of how hard horses are, though the cause is not documented.

## 7. BetterHorses (Paper plugin)

- **Sources:** [GitHub Luis-GameDev/Minecraft-Better-Horses-Plugin](https://github.com/Luis-GameDev/Minecraft-Better-Horses-Plugin) (read 2026-11-13 commit).
- **Platform:** Paper API 1.20.6 (`build.gradle`). Server-only, no client mod.
- **Licence:** MIT.
- **Genes:** only stat inheritance (health, speed, jump) with a mutation factor, plus sex, neutering and "traits" (Hellmare, Feather Hooves …). Colour and markings are stored as the vanilla `Horse.Color`/`Horse.Style` enum in the entity's `PersistentDataContainer` (`api/BetterHorseKeys.java`: `COLOR`, `STYLE`).
- **Relevance:** shows the limit of a server-only approach. Without a client mod you are stuck with the 7 vanilla colours × 5 markings.

## Also seen, not relevant enough to detail

- [More Breeding Genetics](https://www.curseforge.com/minecraft/mc-mods/more-breeding-genetics): generic stat and trait mutations for any animal, including "Winged". Forge, ARR.
- [Flying Unicorns](https://modrinth.com/mod/flying-unicorns) and [Unicorns & Legends](https://modrinth.com/mod/unicorns-legends): magical horse entities with fixed skins. ARR, no genetics.
- [SWEM](https://modrinth.com/mod/swem): realistic equestrian model and tack with pre-made coats. Forge 1.16.5/1.18.2, ARR.
- Stat-only breeding tweaks ([Horse Stonks](https://modrinth.com/mod/horse-stonks), [Horse Breeding Fix](https://modrinth.com/mod/horse-breeding-fix), [Horse Expert](https://modrinth.com/mod/horse-expert) for viewing stats).

---

## Lessons for this project

1. **There is a real gap.** RHG is the only serious coat-genetics horse mod, and it is dormant at 1.20.4 with no Fabric port. Nobody combines realistic Genotypes with magical horses; the magic mods all use fixed kinds and recipe-style breeding.
2. **Keep the genetics engine loader-free.** RHG's genetics are tangled with NeoForge types (`@OnlyIn`, `HorseConfig`, `TextureLayerGroup` inside `Genome`), and that is what blocked porting. Our pure-Java engine should not know about textures or configs. Mo' Horses' `common/` multiloader layout is a working model for the Minecraft side.
3. **Use a versioned, keyed save format, not ordinal-indexed strings.** RHG's `char`-per-allele string, indexed by enum ordinal, can never reorder or remove a locus. Save Genotypes keyed by locus id (e.g. a map or Codec `{"extension": ["E","e"]}`) with a format version, and decide in an ADR how unknown or missing loci are handled.
4. **Runtime-layered textures scale; pre-made textures don't.** RHG gets effectively unlimited coats from about 150 layers. Icy's and Mo' Horses need one PNG per coat. If we layer at runtime, plan for cache eviction (RHG's cache never evicts), off-render-thread compositing, and testing with Sodium and Iris (RHG's OptiFine bugs are the cautionary tale). Computing colour as pigment numbers (RHG's `Pigment`) instead of picking files is what makes dilutions compose correctly.
5. **Separate the Genotype from per-horse noise.** RHG's `RandomSupplier` seed varies marking shapes without touching inheritance. That is a clean split between Genotype and phenotype, and worth copying as an idea.
6. **Decide the vanilla strategy deliberately.** Not subclassing `Horse` breaks compatibility with other mods (RHG #54). One-way conversion upsets existing worlds (RHG #90). Icy's subclasses `Horse`, which avoids the first problem. Attaching Genotype data to vanilla horses (data attachment) is the third option no one here uses; it is worth evaluating in an ADR.
7. **Make wild populations data-driven.** RHG's per-breed allele-frequency JSON is a good pattern for biome-specific wild herds and for datapack customisation.
8. **Plan how Genotypes are revealed.** RHG's "gene book from a book" is simple and configurable (show genes and/or traits). Wings, Horns and Hooves uses a "DNA tester" item. Genetic Animals shows only phenotype and pedigree. Pick one deliberately; it shapes the game loop.
9. **Model magic as loci, not kinds.** Treat horn and wings as genes (Wings, Horns and Hooves hints at this) rather than as entity kinds (Mo' Horses). Then alicorns fall out of inheritance, and magic horses still carry a real coat Genotype.
10. **Licences:** RHG code is LGPL-3.0+ and its assets CC-BY 4.0, so ideas are fine but copied code would carry obligations. Icy's assets are explicitly off-limits. Mo' Horses is GPL-3.0. Everything else is ARR. Learn from all of them; copy nothing.

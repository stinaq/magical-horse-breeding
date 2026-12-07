# Real equine coat-colour genetics: Loci, Alleles and interactions

Research for issue #4. This is the factual basis for picking the v1 subset of **Loci** to model. Terms follow `GLOSSARY.md`: a **Locus** holds two **Alleles**, the set of Allele pairs is the **Genotype**, and what you see is the **Coat Colour**.

## How to read this

- **Allele symbols** follow the notation used by the UC Davis Veterinary Genetics Laboratory (VGL) and the primary papers. `n` or `N` stands for "no variant detected" (the non-variant Allele).
- **Confidence markers:**
  - **[established]**: a causal variant is published in a peer-reviewed paper and used in commercial DNA tests.
  - **[uncertain]**: the phenotype is known but the causal variant is unknown, disputed or only associated.
  - **[hobby]**: a breeder or registry convention with no molecular confirmation. Do not treat it as fact.
- **Frequencies:** good population-wide Allele frequencies are rare in the literature. Most sources only say which breeds carry an Allele. Where a paper gives a number it is quoted with its source. Otherwise the frequency is described qualitatively and marked as such.
- **Source access:** the VGL test pages (vgl.ucdavis.edu) blocked automated fetching during this research. Every claim below is therefore sourced from the peer-reviewed papers themselves (abstracts read via Europe PMC/PubMed), from two 2024 reviews in *Animals*, or from OMIA. The VGL pages are linked for human follow-up.

## The pigment model in one paragraph

Melanocytes make two pigments: black/brown **eumelanin** and red/yellow **pheomelanin**. **Extension (MC1R)** decides whether eumelanin can be made at all. **Agouti (ASIP)** blocks MC1R signalling in the body coat, so with Agouti active, eumelanin is limited to the "points" (mane, tail, lower legs, ear rims). That gives the three **base Coat Colours**: chestnut, bay and black. **Dilution** Loci then lighten one or both pigments (Cream, Pearl, Dun, Silver, Champagne, Mushroom). **Grey** progressively whitens the hair over time. **White-spotting** Loci (Tobiano, Frame Overo, Sabino-1, Splash, Dominant White, Roan, Leopard complex) remove pigment from patches of skin and hair, and so act on top of any colour.

---

## 1. Base colour Loci

### 1.1 Extension (E): *MC1R*, ECA3 [established]

| Allele | Variant | Effect |
|---|---|---|
| `E` | wild type | Functional receptor; eumelanin can be made. |
| `e` | c.248C>T, p.Ser83Phe (Marklund et al. 1996) | Loss of function; only pheomelanin is made. |
| `e^a` | p.Asp84Asn (Wagner & Reissmann 2000) | A second loss-of-function Allele; behaves like `e`. **[uncertain]**: rare, with only a weakly characterised effect on chestnut shade. |

- **Dominance:** `E` is completely dominant over `e`/`e^a`.
- **Epistasis:** `e/e` is **epistatic to Agouti**. A chestnut horse looks the same whatever its Agouti Genotype, so chestnut horses can "hide" `A` or `a`.
- **Coat Colours:** `E/_` gives black-based colour (bay or black, depending on Agouti). `e/e` gives **chestnut** (called "sorrel" in some US breeds; the two terms mean the same genetic colour).
- **Health:** none known.
- **Frequency:** chestnut, bay and black are common in nearly all breeds (Reissmann et al., 1,093 horses from 55 breeds, as cited in Liu et al. 2024). Some breeds are fixed for `e/e` (e.g. Haflinger, Suffolk Punch). [breed facts are qualitative]

### 1.2 Agouti (A): *ASIP*, ECA22 [established for `a`; uncertain for the extra Alleles]

| Allele | Variant | Effect |
|---|---|---|
| `A` | wild type | Restricts eumelanin to the points; gives **bay** on `E/_`. |
| `a` | 11-bp deletion in exon 2 (now exon 3 in EquCab3) (Rieder et al. 2001) | Loss of function; gives uniform **black** on `E/_`. |
| `A+` (wild bay), `A^t` (seal brown) | — | **[uncertain]** No validated causal variant. Labs that once sold an `A^t` test withdrew it or no longer stand behind it. Corbin et al. 2020 mapped a separate "shade of bay" locus just upstream of *ASIP*/*RALY* that explains darker versus lighter bays. Treat seal brown as a shade, not as a proven Allele. |

- **Dominance:** `A` is dominant over `a`.
- **Visible only on `E/_`.**
- **Health interaction:** Grey horses that are `a/a` get **more melanoma** (Rosengren Pielberg et al. 2008).
- **Frequency:** `a` is found across many breeds (OMIA lists Arab, Thoroughbred, Quarter Horse, Icelandic, Shetland, Morgan, Clydesdale, Belgian, warmbloods and others). No pooled frequency is available.

### Base colour table

| Extension | Agouti | Coat Colour |
|---|---|---|
| `E/_` | `A/_` | Bay |
| `E/_` | `a/a` | Black |
| `e/e` | any | Chestnut |

Wild-type ancestor: **bay dun** (`E/_ A/_ D/_`). Coat-colour variation in domestic horses is first detected in ancient DNA from around the 3rd millennium BCE (Ludwig et al. 2009). Leopard complex `LP` is much older and is found in ~17,000-year-old samples (Bellone et al. 2013).

---

## 2. Dilution Loci

### 2.1 Cream (C, Cr): *SLC45A2* (formerly *MATP*), ECA21 [established]

The *SLC45A2* Locus carries **several Alleles**, so Cream, Pearl and Sunshine are one Locus, not three. A horse can carry at most two of them.

| Allele | Variant | Dominance and effect |
|---|---|---|
| `C` / `n` | wild type | No dilution. |
| `C^cr` (Cream) | c.457G>A, p.Asp153Asn in exon 2 (Mariat et al. 2003) | **Incompletely dominant.** One copy dilutes **red only**. Two copies dilute red and black strongly, with pink skin and blue eyes. |
| `C^prl` (Pearl) | c.985G>A, p.Ala329Thr (Holl et al. 2019) | **Recessive.** It dilutes red and black only when homozygous, or when paired with `C^cr`. |
| `C^sun` (Sunshine) | c.568G>A, p.Gly190Arg (Holl et al. 2019) | **Recessive**, a dilution similar to Pearl. Found in very few horses. |
| `C^sno` (Snowdrop) | c.305G>A (Bisbee et al. 2020, Gypsy horses) | **[uncertain]** Reported as recessive; heterozygotes may show no effect. Only a few horses described. |

**Dose effects, by Genotype and base colour:**

| SLC45A2 Genotype | on Chestnut | on Bay | on Black |
|---|---|---|---|
| `n/n` | chestnut | bay | black |
| `C^cr/n` | **palomino** | **buckskin** | **smoky black** (often looks black or slightly faded) |
| `C^cr/C^cr` | **cremello** | **perlino** | **smoky cream** |
| `C^prl/n` | chestnut (carrier, no visible effect) | bay | black |
| `C^prl/C^prl` | **apricot** / "pearl" (pale, even body colour; pale skin) | **bay pearl** | **black pearl** |
| `C^cr/C^prl` | **"pseudo-double dilute"**: looks close to cremello (called palomino pearl) | looks close to perlino (buckskin pearl) | looks close to smoky cream (smoky black pearl) |
| `C^sun/C^sun`, `C^cr/C^sun` | behaves like pearl (Holl et al. 2019) | — | — |

Holl et al. 2019 found the Sunshine variant in a "false double dilute" horse that looked homozygous cream but carried only one `C^cr`. This is how `C^cr/C^prl` and `C^cr/C^sun` horses are mistaken for `C^cr/C^cr`.

- **Health:** none proven. Double dilutes have pink skin and blue eyes, so sun sensitivity is a common husbandry concern. **[uncertain]**: no controlled study.
- **Frequency:** `C^cr` is common in Akhal-Teke, Quarter Horse, Paint, Connemara, Welsh, Shetland/Miniature, Lusitano and PRE. It is absent or near-absent in Thoroughbreds and Arabians. `C^prl` was historically called the "Barlink factor" in Quarter Horses and Paints and is also present in Iberian breeds. [qualitative; no pooled numbers found]

### 2.2 Dun (D): *TBX3* regulatory region, ECA8 [established]

| Allele | Variant | Effect |
|---|---|---|
| `D` (Dun) | wild type (ancestral) | Dilutes **red and black** in the body hair. TBX3 makes pigment form on only one side of each hair shaft. The **primitive markings** stay dark: dorsal stripe, leg barring, shoulder stripes. |
| `nd1` (non-dun 1) | SNP in the regulatory region (ancient; predates domestication) | No dilution, but **faint primitive markings** are possible (e.g. a faint dorsal stripe). |
| `nd2` (non-dun 2) | 1,617 bp deletion | Full, intense pigmentation; no primitive markings. Recently derived. |

Source: Imsland et al. 2016.

- **Dominance:** `D` is dominant over both non-dun Alleles. Its effect is the same in one or two copies (no visible dose effect). `nd1` versus `nd2` only matters on non-dun horses, and mainly affects whether faint markings show.
- **Coat Colours:**

| Base | + `D/_` |
|---|---|
| Chestnut | **red dun** |
| Bay | **bay dun** (classic "dun", "zebra dun") |
| Black | **grullo / grulla** ("mouse dun", "blue dun") |

- **Health:** none known.
- **Frequency:** dun is the wild type and is still found in Przewalski's horses. It is near-fixed in the Norwegian Fjord (whose colour names such as "brunblakk" are bay dun). It is common in Konik, Sorraia, Icelandic, Mongolian and Quarter Horse lines, and rare in Thoroughbreds and Arabians. [qualitative]

### 2.3 Silver (Z): *PMEL* (*PMEL17*, *SILV*), ECA6 [established]

| Allele | Variant | Effect |
|---|---|---|
| `Z` | missense c.1457C>T, p.Arg618Cys in exon 11 (Brunberg et al. 2006) | **Dominant.** Dilutes **black (eumelanin) only**; strongest effect on mane and tail (flaxen-grey/white) and a chocolate-to-grey body, often dappled. |
| `n` | wild type | — |

- **Epistasis:** no visible effect on `e/e` (chestnut), so chestnut horses can carry Silver hidden. Brunberg et al. confirmed this with a chestnut horse that carried Silver and sired Silver offspring.
- **Coat Colours:** **silver black** ("silver dapple", "chocolate"), **silver bay** (black points lightened; often "red silver" in Europe). With cream: silver buckskin, silver smoky black.
- **Health (pleiotropy):** **Multiple Congenital Ocular Anomalies (MCOA)**. This is linked to the same Allele and is **incompletely dominant**. `Z/n` horses usually have cysts of the iris, ciliary body or retina (the "Cyst phenotype"). `Z/Z` horses have the full MCOA syndrome: megaloglobus, iris hypoplasia, cataracts, and possible vision impairment (Andersson et al. 2011). Not lethal.
- **Frequency:** high in Rocky Mountain Horse, Kentucky Mountain Saddle Horse, Icelandic, Shetland, Miniature Horse and Comtois; present in Missouri Fox Trotters. Absent in Arabians and Thoroughbreds. [qualitative]

### 2.4 Champagne (Ch): *SLC36A1*, ECA14 [established]

| Allele | Variant | Effect |
|---|---|---|
| `Ch` | c.188C>G, p.Thr63Arg in exon 2 (Cook et al. 2008) | **Dominant.** Dilutes **red and black**. Also gives pinkish, freckled ("mottled") skin and hazel/amber eyes; foals are born with blue eyes that darken. |
| `n` | wild type | — |

Cook et al. 2008 found complete association: present in all 85 champagne horses, absent in all 97 non-champagne horses.

- **Dose:** `Ch/Ch` cannot reliably be told apart from `Ch/n` by eye. Some breeders claim homozygotes are slightly lighter **[hobby]**.
- **Coat Colours:**

| Base | + `Ch/_` | + `Ch/_` + `C^cr/n` | + `Ch/_` + `C^cr/C^cr` |
|---|---|---|---|
| Chestnut | **gold champagne** | gold cream | "ivory" (gold) champagne **[hobby name]** |
| Bay | **amber champagne** | amber cream | "ivory" (amber) champagne |
| Black | **classic champagne** | classic cream | "ivory" (classic) champagne |

- **Health:** none known.
- **Frequency:** almost entirely in **American breeds**: Tennessee Walking Horse, American Cream Draft, Missouri Fox Trotter, Quarter Horse, Paint, Appaloosa, Miniature Horse, Spotted Saddle Horse. It is not found in European or Asian breeds. [qualitative]

### 2.5 Mushroom (Mu): *MFSD12*, ECA7 [established, narrow]

- `mu`: frameshift p.Asp201fs (Tanaka et al. 2019). **Recessive.** Dilutes the red of **chestnut** to a sepia/"mushroom" tone. It has no reported effect on black pigment.
- **Frequency:** Shetland ponies; Allele frequency **0.02 in Miniature Horses** (Tanaka et al. 2019). Absent in 252 horses from seven other breeds.
- **Health:** none known.

### 2.6 Lavender Foal Syndrome: *MYO5A*, ECA1 (lethal; not a selectable colour) [established]

- A 1-bp deletion in exon 30 of *MYO5A* (Brooks et al. 2010). **Recessive.**
- Homozygous foals have a **dilute "lavender"/pewter coat** and severe neurological signs. They cannot stand and die or are euthanised within days. **Lethal.**
- **Frequency:** carriers at **10.3%** among unrelated Egyptian Arabians (Brooks et al. 2010). Allele frequency 0.08 (16% carriers) in an Egyptian Arabian farm population (AbouEl Ela et al. 2023).
- Include only for documentation: it is a coat-colour-linked lethal.

---

## 3. Grey (G): *STX17*, ECA25 [established]

| Allele | Variant | Effect |
|---|---|---|
| `g` / `G1` | one copy of a 4.6 kb intron-6 segment | Non-grey. |
| `G2` | two tandem copies | **Slow greying**, no clear rise in melanoma. Rare. |
| `G3` (the usual "G") | three tandem copies | **Fast greying**, high melanoma incidence. By far the most common grey Allele. |

Sources: Rosengren Pielberg et al. 2008 (duplication); Rubin et al. 2024 (G2/G3 copy number).

- **Dominance:** dominant. Foals are born in their underlying colour and the hair progressively whitens with age; the skin stays dark. Homozygotes grey faster than heterozygotes (Lipizzaner data cited in Liu et al. 2024). Many old greys develop "flea-bitten" flecks. **[uncertain]**: it is unsettled whether flea-bitten is linked to dose or to other modifiers.
- **Epistasis:** given enough time, grey **masks every other colour** and pattern Locus. A grey horse's base colour and dilutions are still inherited normally. Many registries record grey horses by their foal colour.
- **Health:** **melanoma** (dermal melanomas are very common in older greys; Liu et al. 2024 cites prevalence of up to 80% in grey horses aged 15 or older) and vitiligo-like skin depigmentation. Risk is higher in `G3`, in homozygotes, and in `a/a` Agouti greys. Melanomas are often benign at first but can become malignant.
- **Frequency:** very common in Lipizzaner, Arabian, Andalusian/PRE, Lusitano, Connemara and Percheron; uncommon in Quarter Horses; absent in some breeds (e.g. Haflinger, Fjord). [qualitative]

---

## 4. White-spotting and pattern Loci

General rule: **white-spotting Loci are epistatic to pigment in the areas they whiten**. Under white hair and pink skin, nothing else shows. Several white-spotting Alleles **add up**: horses with two or more patterns often show far more white, sometimes all-white.

### 4.1 KIT Locus (ECA3): Tobiano, Sabino-1, Dominant White, Roan

*KIT* is **one Locus with many Alleles** (KIT region). A horse carries at most two KIT-region haplotypes. Tobiano and Roan sit near *KIT* and are linked to it, but they are inherited as KIT-region haplotypes. **[uncertain for game modelling]**: Tobiano, Sabino-1 and Roan are usually treated as separate Loci in breeding calculators. In reality they are tightly linked (within a few Mb) and can even sit on the same haplotype (complex haplotypes such as SB1 with W20 are reported in McFadden et al. 2024).

#### Tobiano (TO) [established]
- **Variant:** a ~43 Mb **paracentric inversion** on ECA3 starting about 100 kb downstream of *KIT*. It probably disrupts *KIT* regulation (Brooks et al. 2007).
- **Dominant.** Pattern: white crossing the topline between withers and tail, smooth vertical borders, usually four white legs, and a head coloured like a solid horse.
- **Homozygous `TO/TO`:** viable, no health defects reported. Breeders claim homozygotes show small "ink spots" **[hobby]**.
- **Coat Colour names:** "tobiano" plus the base colour (bay tobiano, black-and-white "piebald", any other colour + white "skewbald" in British usage).
- **Frequency:** common in Paint, Pinto, Shetland, Miniature, Gypsy/Tinker, Icelandic and some warmbloods; rare in Thoroughbreds, Quarter Horses and Arabians. Ancient DNA shows tobiano was common in early domestic horses and declined in the Middle Ages (Wutke et al. 2016).

#### Sabino-1 (SB1) [established]
- **Variant:** T>A in *KIT* intron 16 (KI16+1037A), which makes exon 17 skip (Brooks & Bailey 2005).
- **Incompletely dominant.** `SB1/n`: jagged-edged white on legs, face and belly, plus roaning on the midsection. `SB1/SB1`: **nearly or fully white** (all five homozygotes in Brooks & Bailey 2005 were white).
- **Health:** none reported in either dose; pink skin under white areas.
- "Sabino" as a phenotype has many causes. **Only SB1 has a test**, and many "sabino" horses (e.g. Clydesdales, Arabians, Thoroughbreds) do not carry SB1. **[uncertain]**: those other "sabinos" are polygenic or caused by other W Alleles.
- **Frequency:** Tennessee Walking Horse, Miniature, Paint, Quarter Horse, Mustang, Spanish-origin breeds. Absent in Clydesdale, Thoroughbred and Arabian. [qualitative]

#### Dominant White (W1–W35+) [established; ~35 Alleles]
- Dozens of separate *KIT* variants (W1 to at least W35), most of them **private to one family or breed**.
- Most are **dominant**. Effects range from sabino-like white to a fully white horse with pink skin and dark eyes.
- **Lethal:** many `W/W` homozygotes are **thought to die in utero**. Pulos & Hutt 1969 found a 2:1 white-to-solid ratio in white × white matings. A few (e.g. W15, and the incompletely dominant ones such as W20) are viable as homozygotes.
- **W20** is common across many breeds (including Thoroughbreds and warmbloods), adds white markings on its own, and **amplifies other white** in combination.
- Source: McFadden et al. 2024 review.

#### Roan (Rn) [uncertain]
- Pattern: white hairs evenly mixed into the body coat. Head, lower legs, mane and tail stay solid. The pattern stays the same with age (unlike grey). Dark "corn marks" appear where the coat is injured.
- **Dominant** by pedigree analysis (Hintz & Van Vleck 1979).
- **Causal variant unknown.** Mapped to the *KIT* region of ECA3 (Marklund et al. 1999). Associated markers in *KIT* intron 13 and intron 17 (Voß et al., Grilz-Seger et al. 2020) do not explain every breed. For example, Shetland roans lack the intron-17 marker, and a second Locus on ECA8 was reported in Hokkaido horses (Tanaka et al. 2026). Commercial roan tests are **linked-marker** tests, not causal ones.
- **Homozygous lethality is disputed.** It was proposed from pedigree data (Hintz & Van Vleck 1979), but homozygous roans are reported in several breeds (Voß et al. 2022 review: "homozygous embryonic lethality in certain horse breeds"). **[uncertain]**
- **Coat Colours:** **red roan / strawberry roan** (chestnut), **bay roan**, **blue roan** (black).
- **Frequency:** common in Belgian draft, Brabant, Quarter Horse, Paso Fino, Welsh/Shetland ponies; absent in Thoroughbreds and Arabians. [qualitative]

### 4.2 Frame Overo (O): *EDNRB*, ECA17 [established]

- `O` (LWO): dinucleotide change at codon 118, p.Ile118Lys (Santschi et al. 1998, plus parallel papers by Metallinos et al. 1998 and Yang et al. 1998).
- `O/n`: **frame overo** pattern. White on the sides and neck that rarely crosses the back, a "frame" of colour around it, and often a bald face and blue eyes. Expression varies a lot; some `O/n` horses look solid. McFadden et al. 2024 cites 18% `O/n` among solid-coloured breeding stock in one population.
- **`O/O`: LETHAL.** **Overo Lethal White Syndrome (OLWS)**: all-white foals with **intestinal aganglionosis** (no gut nerve cells). They cannot pass faeces and die or are euthanised within days. All 22 affected foals in Santschi et al. 1998 were homozygous.
- **Dominance:** dominant for the pattern; recessive for the lethal syndrome.
- **Frequency:** American Paint Horse (highest), Quarter Horse, Thoroughbred (rare), Mustang, Miniature. [qualitative]

### 4.3 Splashed White (SW): *MITF* (ECA16) and *PAX3* (ECA6) [established]

Two different Loci that make the same "splash" pattern: extensive white on the head (often a wide blaze or bald face) and legs and the lower belly, crisp edges, often **blue eyes**. It looks as if the horse was dipped in white paint from below.

| Allele | Gene | Dominance and notes | Homozygote |
|---|---|---|---|
| `SW1` | *MITF* (promoter insertion) | Incompletely dominant; the **most widespread** SW Allele, found in many breeds (Quarter Horse, Paint, Icelandic, Morgan, Welsh, Connemara, warmbloods...) | Viable; more white |
| `SW3` | *MITF* (exon 5 deletion) | Dominant; Quarter Horse | Never observed |
| `SW5`, `SW6`, `SW7`, `SW8`, `SW9` | *MITF* | Dominant, rare, each found in a single family or breed | Not observed |
| `SW2` | *PAX3* | Incompletely dominant; Quarter Horse/Paint | **Predicted lethal** |
| `SW4` | *PAX3* | Appaloosa family | **Predicted lethal** |
| `SW10` | *PAX3* (stop-gain) | Two PRE horses | **Predicted lethal** |

Sources: Hauswirth et al. 2012, 2013; McFadden et al. 2024.

- **Interactions:** compounds such as `SW1/SW2`, `SW1/SW3`, `SW1/SW5` and `SW1/SW7` gave **all-white horses, often deaf**.
- **Health:** **deafness** risk, highest with the most white on the head and in compound Genotypes. Not lethal on its own, but deafness is a welfare issue.
- **Frequency:** `SW1` is fairly common; the others are rare (single families). PAX3 Alleles have "low" frequencies (McFadden et al. 2024). [qualitative]

### 4.4 Leopard Complex (LP): *TRPM1*, ECA1 + modifier PATN1: *RFWD3*, ECA3 [established]

| Allele | Variant | Effect |
|---|---|---|
| `LP` | 1,378 bp endogenous-retrovirus LTR insertion in *TRPM1* intron 1 (Bellone et al. 2013) | **Incompletely dominant.** Needed for any leopard pattern. On its own it gives the **"characteristics"**: mottled skin, white sclera, striped hooves, and varnish roaning that increases with age. |
| `lp` / `n` | wild type | — |
| `PATN1` | SNP in the *RFWD3* 3′UTR (Holl et al. 2016) | **Dominant modifier.** Increases white dramatically, but **is expressed only with at least one `LP`**. Without `LP` it is invisible. |

**Combined outcomes (typical; expression is highly variable):**

| TRPM1 | PATN1 | Typical Coat Colour (pattern) |
|---|---|---|
| `n/n` | any | solid (PATN1 hidden) |
| `LP/n` | `n/n` | varnish roan, snowflake, small blanket, or minimal characteristics only |
| `LP/n` | `PATN1/_` | **leopard** (white body with dark round spots) or large **spotted blanket** (spots inside the blanket) |
| `LP/LP` | `n/n` | **snowcap** / white blanket with few or no spots inside |
| `LP/LP` | `PATN1/_` | **few-spot leopard** (nearly white, very few spots) |

- **Dose effect:** `LP/LP` horses have **fewer spots** inside the white area than `LP/n` horses.
- **Other modifiers:** further modifiers (often called PATN2 etc.) are suspected but not identified. **[uncertain]**
- **Health:**
  - `LP/LP` gives **Congenital Stationary Night Blindness (CSNB)**: non-progressive and not lethal, but a night-time injury risk (Bellone et al. 2013). This is a recessive health effect of the same Allele.
  - **Equine Recurrent Uveitis (ERU)**: LP-carrying horses (Appaloosas) have far higher risk. Appaloosas are about 8× more likely than other breeds to develop ERU (cited in McFadden et al. 2024). The risk is highest in `LP/LP` with PATN1.
- **Frequency:** fixed or near-fixed in Appaloosa (registry-dependent), Knabstrupper, Pony of the Americas and Noriker (spotted lines). Present in Spotted Saddle Horse, Miniature Horse and British Spotted Pony. `LP` is ancient (≥17,000 years; Bellone et al. 2013) and appears in Palaeolithic cave paintings. [qualitative]

### 4.5 Other white-spotting Loci (brief, for completeness)

- **Eden White (*HPS5*, EDXW1–3):** sabino-like white, mostly in stock and heavy breeds. EDXW1 and EDXW3 show more white on `E/_` horses (McFadden et al. 2024). New; little data. **[uncertain]**
- **Macchiato (*MITF*):** a single Franches-Montagnes horse with dilution plus splash-like white, deaf (Hauswirth et al. 2013). Not worth modelling.
- **Rabicano:** white ticking at the flanks and a "skunk tail". **Causal variant unknown** **[uncertain]**.
- **White markings** (stars, blazes, socks): out of scope for this project. They are **polygenic**, with *KIT*, *MITF* and W20 as major contributors plus *MC1R* (chestnuts tend to have more white).

---

## 5. Modifiers without known causal variants (shade, not Allele)

Do not model these as Mendelian Loci without a design decision. Each is **[uncertain]**.

- **Flaxen** (light mane and tail on chestnut): probably recessive, possibly polygenic; no test.
- **Sooty / smutty** (dark hairs over the body): polygenic. The *ASIP* region shade locus (Corbin et al. 2020) explains part of the variation in bay shade.
- **Pangaré / mealy** (pale muzzle, belly and flanks): wild-type trait, inheritance unclear.
- **Dappling:** environmental, nutritional and polygenic.
- **Brindle 1 (BR1):** *MBTPS2*, **X-linked semidominant**, a single family (Murgiano et al. 2016). Real, but too rare to matter.

---

## 6. Combination table: base colour × dilutions → named Coat Colours

Rows assume no Grey, no white spotting. `_` means "any Allele". Cream column uses the *SLC45A2* Genotype.

### 6.1 Single dilutions

| Base (Ext/Agouti) | `C^cr/n` | `C^cr/C^cr` | `C^prl/C^prl` | `C^cr/C^prl` | `D/_` | `Z/_` | `Ch/_` | `mu/mu` |
|---|---|---|---|---|---|---|---|---|
| **Chestnut** `e/e` | palomino | cremello | apricot (chestnut pearl) | palomino pearl (≈cremello) | red dun | chestnut (silver hidden) | gold champagne | mushroom |
| **Bay** `E/_ A/_` | buckskin | perlino | bay pearl | buckskin pearl (≈perlino) | bay dun ("dun") | silver bay | amber champagne | bay (no effect reported) |
| **Black** `E/_ a/a` | smoky black | smoky cream | black pearl | smoky black pearl (≈smoky cream) | grullo | silver black / silver dapple | classic champagne | black (no effect reported) |

### 6.2 Common double dilutions

| Base | + Cream ×1 + Dun | + Cream ×1 + Silver | + Cream ×1 + Champagne | + Dun + Silver | + Dun + Champagne |
|---|---|---|---|---|---|
| Chestnut | dunalino | palomino (silver hidden) | gold cream champagne | red dun (silver hidden) | gold dun champagne |
| Bay | dunskin | silver buckskin | amber cream champagne | silver bay dun | amber dun champagne |
| Black | smoky grullo | silver smoky black | classic cream champagne | silver grullo | classic dun champagne |

The names in 6.2 are registry/breeder conventions. Exact names vary by registry, but the Genotype → appearance mapping is sound because each Allele's effect on red and black pigment is known. With `C^cr/C^cr` plus any other dilution the horse looks nearly cream-white, and the other dilution is hard to see.

### 6.3 Which pigment each dilution acts on

| Locus | Red (pheomelanin) | Black (eumelanin) | Dose |
|---|---|---|---|
| Cream `C^cr` | yes (1 copy) | only with 2 copies (or `C^cr` + `C^prl`/`C^sun`) | incomplete dominance |
| Pearl `C^prl` | only homozygous or with `C^cr` | same | recessive |
| Dun `D` | yes | yes (primitive markings stay dark) | dominant |
| Silver `Z` | **no** | yes (strongest on mane/tail) | dominant |
| Champagne `Ch` | yes | yes (+ skin and eye change) | dominant |
| Mushroom `mu` | yes | no (reported) | recessive |
| Grey `G` | progressive whitening of all hair | progressive whitening of all hair | dominant (homozygous greys faster) |

---

## 7. Lethal and health-linked combinations (document, do not model)

| Genotype | Locus / gene | Outcome | Confidence |
|---|---|---|---|
| `O/O` | Frame Overo / *EDNRB* | **Lethal** white foal (intestinal aganglionosis), dies within days | established |
| `lf/lf` | Lavender Foal / *MYO5A* | **Lethal**: dilute coat plus neurological failure in newborn foals | established |
| `W/W` (most W Alleles) | Dominant White / *KIT* | **Embryonic lethal** (presumed) | established for some, predicted for most |
| `SW2/SW2`, `SW4/SW4`, `SW10/SW10` | Splash / *PAX3* | **Predicted lethal** (never observed) | uncertain |
| `Rn/Rn` | Roan | Lethality claimed, then disputed | uncertain |
| `LP/LP` | Leopard / *TRPM1* | Night blindness (CSNB); higher ERU risk | established |
| `LP/_` (+ PATN1) | Leopard | Equine recurrent uveitis risk | established (association) |
| `Z/n`, `Z/Z` | Silver / *PMEL* | Eye cysts / MCOA (incompletely dominant) | established |
| `G/_` | Grey / *STX17* | Melanoma (higher with G3, `G/G`, `a/a`), vitiligo | established |
| `SW1`, SW compounds | Splash / *MITF*, *PAX3* | Deafness risk | established (association) |
| `C^cr/C^cr`, extensive white | Cream, white spotting | Sun sensitivity of pink skin | uncertain |

---

## 8. Notes for choosing a v1 subset

These are observations, not decisions:

- **Extension + Agouti** are the minimum; everything else names itself relative to chestnut/bay/black.
- **Cream, Pearl and Sunshine share one Locus.** Modelling Cream and Pearl means one Locus with three Alleles, not two Loci.
- **Tobiano, Sabino-1, Dominant White and Roan are all *KIT*-region.** Modelling them as independent Loci is a simplification (they are linked, not independently assorting). Real linkage is tight enough that recombination between them is rare.
- **Grey** masks everything over time, so it needs an age dimension, or the game must decide to show grey from birth.
- **Leopard** needs two Loci (`LP` + `PATN1`) to produce the classic leopard. `LP` alone mostly gives subtle characteristics.
- **Frame Overo** must be modelled with care. The lethal `O/O` will not be modelled, so the game must either prevent `O/O` Foals or treat them as something else.
- **Mushroom, Sunshine, Snowdrop, Eden White, Macchiato, Brindle and Lavender** are real but rare or narrowly described.
- **Seal brown, flaxen, sooty, rabicano and roan** lack confirmed causal variants.

---

## Sources

Primary papers:

- Andersson LS et al. (2011). Multiple congenital ocular anomalies in Icelandic horses. *BMC Vet Res* 7. https://doi.org/10.1186/1746-6148-7-21
- AbouEl Ela NH et al. (2023). Evidence for origin of lavender foal syndrome among Egyptian Arabian horses in Egypt. *Equine Vet J*. https://doi.org/10.1111/evj.13604
- Bellone RR et al. (2013). Evidence for a retroviral insertion in TRPM1 as the cause of congenital stationary night blindness and leopard complex spotting in the horse. *PLoS ONE* 8:e78280. https://doi.org/10.1371/journal.pone.0078280
- Brooks SA, Bailey E (2005). Exon skipping in the KIT gene causes a Sabino spotting pattern in horses. *Mamm Genome* 16. https://doi.org/10.1007/s00335-005-2472-y
- Brooks SA et al. (2007). A chromosome inversion near the KIT gene and the Tobiano spotting pattern in horses. *Cytogenet Genome Res* 119. https://doi.org/10.1159/000112065
- Brooks SA et al. (2010). Whole-genome SNP association in the horse: identification of a deletion in myosin Va responsible for Lavender Foal Syndrome. *PLoS Genet* 6:e1000909. https://doi.org/10.1371/journal.pgen.1000909
- Brunberg E et al. (2006). A missense mutation in PMEL17 is associated with the Silver coat color in the horse. *BMC Genet* 7. https://doi.org/10.1186/1471-2156-7-46
- Cook D et al. (2008). Missense mutation in exon 2 of SLC36A1 responsible for champagne dilution in horses. *PLoS Genet* 4:e1000195. https://doi.org/10.1371/journal.pgen.1000195
- Corbin LJ et al. (2020). An independent locus upstream of ASIP controls variation in the shade of the bay coat colour in horses. *Genes* 11. https://doi.org/10.3390/genes11060606
- Hauswirth R et al. (2012). Mutations in MITF and PAX3 cause "splashed white" and other white spotting phenotypes in horses. *PLoS Genet* 8:e1002653. https://doi.org/10.1371/journal.pgen.1002653
- Holl HM et al. (2016). Variant in the RFWD3 gene associated with PATN1, a modifier of leopard complex spotting. *Anim Genet* 47. https://doi.org/10.1111/age.12375
- Holl HM et al. (2019). A candidate gene approach identifies variants in SLC45A2 that explain dilute phenotypes, pearl and sunshine, in compound heterozygote horses. *Anim Genet* 50. https://doi.org/10.1111/age.12790
- Imsland F et al. (2016). Regulatory mutations in TBX3 disrupt asymmetric hair pigmentation that underlies Dun camouflage color in horses. *Nat Genet* 48. https://doi.org/10.1038/ng.3475
- Ludwig A et al. (2009). Coat color variation at the beginning of horse domestication. *Science* 324. https://doi.org/10.1126/science.1172750
- Mariat D, Taourit S, Guérin G (2003). A mutation in the MATP gene causes the cream coat colour in the horse. *Genet Sel Evol* 35. https://doi.org/10.1186/1297-9686-35-1-119
- Murgiano L et al. (2016). An intronic MBTPS2 variant results in a splicing defect in horses with brindle coat texture. *G3* 6. https://doi.org/10.1534/g3.116.032433
- Rieder S et al. (2001). Mutations in the agouti (ASIP), the extension (MC1R), and the brown (TYRP1) loci and their association to coat color phenotypes in horses. *Mamm Genome* 12. https://doi.org/10.1007/s003350020017
- Rosengren Pielberg G et al. (2008). A cis-acting regulatory mutation causes premature hair graying and susceptibility to melanoma in the horse. *Nat Genet* 40. https://doi.org/10.1038/ng.185
- Rubin CJ et al. (2024). An intronic copy number variation in Syntaxin 17 determines speed of greying and melanoma incidence in Grey horses. *Nat Commun* 15. https://doi.org/10.1038/s41467-024-51898-2
- Santschi EM et al. (1998). Endothelin receptor B polymorphism associated with lethal white foal syndrome in horses. *Mamm Genome* 9. https://doi.org/10.1007/s003359900754
- Tanaka J et al. (2019). Frameshift variant in MFSD12 explains the mushroom coat color dilution in Shetland Ponies. *Genes* 10. https://doi.org/10.3390/genes10100826
- Tanaka R et al. (2026). Genome-wide exploration of coat color-associated loci in Hokkaido Native Horses, with a novel locus implicated in the roan phenotype. *J Equine Sci* 37. https://doi.org/10.1294/jes.37.85
- Wutke S et al. (2016). Spotted phenotypes in horses lost attractiveness in the Middle Ages. *Sci Rep* 6. https://doi.org/10.1038/srep38548

Reviews and databases:

- McFadden A et al. (2024). Spotting the Pattern: A Review on White Coat Color in the Domestic Horse. *Animals* 14. https://doi.org/10.3390/ani14030451
- Liu X et al. (2024). Coloration in Equine: Overview of Candidate Genes Associated with Coat Color Phenotypes. *Animals* 14. https://doi.org/10.3390/ani14121802 (used for cross-checks only; its notation contains errors)
- Voß K et al. (2022). Roan coat color in livestock. *Anim Genet* 53. https://doi.org/10.1111/age.13240
- Andersson L (2024). White horses: non-coding sequences drive premature hair greying and predisposition to melanoma. *Ups J Med Sci* 129. https://doi.org/10.48101/ujms.v129.10626
- OMIA, Online Mendelian Inheritance in Animals: ASIP / recessive black in horse. https://omia.org/OMIA000201/9796/ (browse other horse entries at https://omia.org/)
- UC Davis Veterinary Genetics Laboratory, horse coat colour tests (blocked automated access during this research; for human verification): https://vgl.ucdavis.edu/resources/horse-coat-color

Sources named but not read directly (cited through the reviews above): Marklund et al. 1996 (MC1R chestnut), Wagner & Reissmann 2000 (`e^a`), Hintz & Van Vleck 1979 (roan lethality), Pulos & Hutt 1969 (dominant white lethality), Marklund et al. 1999 and Grilz-Seger et al. 2020 (roan markers), Bisbee et al. 2020 (snowdrop), Metallinos et al. 1998 and Yang et al. 1998 (LWO), Hauswirth et al. 2013 (PAX3/macchiato).

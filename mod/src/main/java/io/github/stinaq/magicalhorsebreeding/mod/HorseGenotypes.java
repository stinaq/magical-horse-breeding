package io.github.stinaq.magicalhorsebreeding.mod;

import io.github.stinaq.magicalhorsebreeding.coatcolour.Agouti;
import io.github.stinaq.magicalhorsebreeding.coatcolour.AllelePair;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Extension;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Genotype;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;
import net.minecraft.world.entity.animal.equine.Horse;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.BabyEntitySpawnEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/** The Genotype each vanilla horse carries. */
final class HorseGenotypes {
    /** Placeholder for every horse that wasn't bred: a bay that can pass on every Allele. */
    private static final Genotype UNBRED =
            new Genotype(new AllelePair<>(Extension.E, Extension.e), new AllelePair<>(Agouti.A, Agouti.a));

    private static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MagicalHorseBreeding.MOD_ID);

    private static final Supplier<AttachmentType<Genotype>> GENOTYPE = ATTACHMENT_TYPES.register(
            "genotype",
            () -> AttachmentType.builder(() -> UNBRED)
                    .serialize(GenotypeSaveFormat.CODEC)
                    .build());

    private HorseGenotypes() {}

    static void register(IEventBus modEventBus) {
        ATTACHMENT_TYPES.register(modEventBus);
        NeoForge.EVENT_BUS.addListener(HorseGenotypes::onFoalSpawn);
        NeoForge.EVENT_BUS.addListener(HorseGenotypes::onJoinLevel);
    }

    /** The horse's Genotype. Only the server knows it: it isn't sent to clients. */
    static Genotype of(Horse horse) {
        return horse.getData(GENOTYPE);
    }

    /** Gives the horse a Genotype and makes it show the matching Coat Colour. */
    static void set(Horse horse, Genotype genotype) {
        horse.setData(GENOTYPE, genotype);
        HorseCoatColours.show(horse, genotype.coatColour());
    }

    /** Fires once vanilla has made the Foal, before it joins the world. Mules aren't horses, so they get no Genotype. */
    private static void onFoalSpawn(BabyEntitySpawnEvent event) {
        if (event.getParentA() instanceof Horse parentA
                && event.getParentB() instanceof Horse parentB
                && event.getChild() instanceof Horse foal) {
            // Minecraft's RandomSource isn't a Java RandomGenerator, but can supply the bits for one.
            RandomGenerator random = parentA.getRandom()::nextLong;
            set(foal, of(parentA).breedWith(of(parentB), random));
        }
    }

    /**
     * Covers every horse that has no Genotype yet, including those saved before the mod was installed. Vanilla picks a
     * new horse's look before this event, so this is also where the Coat Colour replaces it.
     */
    private static void onJoinLevel(EntityJoinLevelEvent event) {
        if (!event.getLevel().isClientSide() && event.getEntity() instanceof Horse horse) {
            // Reading the Genotype attaches the default one if the horse has none.
            set(horse, of(horse));
        }
    }
}

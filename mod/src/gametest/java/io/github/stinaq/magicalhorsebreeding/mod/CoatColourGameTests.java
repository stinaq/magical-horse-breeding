package io.github.stinaq.magicalhorsebreeding.mod;

import io.github.stinaq.magicalhorsebreeding.coatcolour.Agouti;
import io.github.stinaq.magicalhorsebreeding.coatcolour.AllelePair;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Extension;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Genotype;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EntityProcessor;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Markings;
import net.minecraft.world.entity.animal.equine.Variant;
import net.minecraft.world.level.storage.TagValueOutput;

/** Horses in a live world show the Coat Colour their Genotype gives, using vanilla's horse colours. */
final class CoatColourGameTests {
    private static final Genotype BLACK = genotype(Extension.E, Extension.E, Agouti.a, Agouti.a);
    private static final Genotype BAY = genotype(Extension.E, Extension.E, Agouti.A, Agouti.A);
    private static final Genotype CHESTNUT = genotype(Extension.e, Extension.e, Agouti.A, Agouti.A);

    private CoatColourGameTests() {}

    static void horseShowsItsCoatColour(GameTestHelper helper) {
        var horse = helper.spawn(EntityTypes.HORSE, BlockPos.ZERO);

        HorseGenotypes.set(horse, BLACK);
        assertLooks(helper, horse, Variant.BLACK);
        HorseGenotypes.set(horse, BAY);
        assertLooks(helper, horse, Variant.BROWN);
        HorseGenotypes.set(horse, CHESTNUT);
        assertLooks(helper, horse, Variant.CHESTNUT);
        helper.succeed();
    }

    /** Vanilla gives a new horse a random look before it joins the world. An unbred horse is a bay. */
    static void newHorseShowsItsCoatColour(GameTestHelper helper) {
        var horse = EntityTypes.HORSE.create(helper.getLevel(), EntitySpawnReason.NATURAL);
        horse.setVariantAndMarkings(Variant.GRAY, Markings.WHITE_DOTS);

        helper.getLevel().addFreshEntity(horse);

        assertLooks(helper, horse, Variant.BROWN);
        helper.succeed();
    }

    /** Worlds saved before Coat Colours were shown have horses whose look doesn't match their Genotype. */
    static void horseSavedWithAVanillaLookShowsItsCoatColour(GameTestHelper helper) {
        var horse = helper.spawn(EntityTypes.HORSE, BlockPos.ZERO);
        HorseGenotypes.set(horse, CHESTNUT);
        horse.setVariantAndMarkings(Variant.GRAY, Markings.WHITE_DOTS);

        var output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, horse.registryAccess());
        horse.save(output);
        horse.discard();
        var reloaded = (Horse) EntityType.loadEntityRecursive(
                EntityTypes.HORSE,
                output.buildResult(),
                helper.getLevel(),
                EntitySpawnReason.LOAD,
                EntityProcessor.NOP);
        helper.getLevel().addFreshEntity(reloaded);

        assertLooks(helper, reloaded, Variant.CHESTNUT);
        helper.succeed();
    }

    private static void assertLooks(GameTestHelper helper, Horse horse, Variant colour) {
        helper.assertValueEqual(horse.getVariant(), colour, "the horse's vanilla colour");
        helper.assertValueEqual(horse.getMarkings(), Markings.NONE, "the horse's markings");
    }

    private static Genotype genotype(Extension extension1, Extension extension2, Agouti agouti1, Agouti agouti2) {
        return new Genotype(new AllelePair<>(extension1, extension2), new AllelePair<>(agouti1, agouti2));
    }
}

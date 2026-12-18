package io.github.stinaq.magicalhorsebreeding.mod;

import io.github.stinaq.magicalhorsebreeding.coatcolour.Agouti;
import io.github.stinaq.magicalhorsebreeding.coatcolour.AllelePair;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Extension;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Genotype;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityProcessor;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Mule;
import net.minecraft.world.level.storage.TagValueOutput;

/** Horses in a live world carry a Genotype. */
final class HorseGenotypeGameTests {
    private HorseGenotypeGameTests() {}

    static void newHorseIsSavedWithAGenotype(GameTestHelper helper) {
        var horse = helper.spawn(EntityTypes.HORSE, BlockPos.ZERO);

        var attachments = save(horse).getCompoundOrEmpty("neoforge:attachments");
        helper.assertTrue(
                attachments.contains("magicalhorsebreeding:genotype"), "a new horse should be saved with a Genotype");
        helper.succeed();
    }

    static void horseKeepsItsGenotypeWhenReloaded(GameTestHelper helper) {
        var chestnut = genotype(Extension.e, Extension.e, Agouti.a, Agouti.a);
        var horse = helper.spawn(EntityTypes.HORSE, BlockPos.ZERO);
        HorseGenotypes.set(horse, chestnut);

        var saved = save(horse);
        horse.discard();
        var reloaded = (Horse) EntityType.loadEntityRecursive(
                EntityTypes.HORSE, saved, helper.getLevel(), EntitySpawnReason.LOAD, EntityProcessor.NOP);
        helper.getLevel().addFreshEntity(reloaded);

        helper.assertValueEqual(HorseGenotypes.of(reloaded), chestnut, "the reloaded horse's Genotype");
        helper.succeed();
    }

    /** These parents can only have E/e A/A Foals, which matches neither parent nor an unbred horse. */
    static void foalInheritsFromBothParents(GameTestHelper helper) {
        var mare = helper.spawn(EntityTypes.HORSE, BlockPos.ZERO);
        var stallion = helper.spawn(EntityTypes.HORSE, BlockPos.ZERO);
        HorseGenotypes.set(mare, genotype(Extension.E, Extension.E, Agouti.A, Agouti.A));
        HorseGenotypes.set(stallion, genotype(Extension.e, Extension.e, Agouti.A, Agouti.A));

        mare.spawnChildFromBreeding(helper.getLevel(), stallion);

        var foals = helper.getLevel().getEntities(EntityTypes.HORSE, mare.getBoundingBox(), Horse::isBaby);
        helper.assertValueEqual(foals.size(), 1, "number of Foals");
        helper.assertValueEqual(
                HorseGenotypes.of(foals.getFirst()),
                genotype(Extension.E, Extension.e, Agouti.A, Agouti.A),
                "the Foal's Genotype");
        helper.succeed();
    }

    static void horseAndDonkeyStillHaveAMule(GameTestHelper helper) {
        var horse = helper.spawn(EntityTypes.HORSE, BlockPos.ZERO);
        var donkey = helper.spawn(EntityTypes.DONKEY, BlockPos.ZERO);

        horse.spawnChildFromBreeding(helper.getLevel(), donkey);

        var mules = helper.getLevel().getEntities(EntityTypes.MULE, horse.getBoundingBox(), Mule::isBaby);
        helper.assertValueEqual(mules.size(), 1, "number of mules");
        helper.succeed();
    }

    private static Genotype genotype(Extension extension1, Extension extension2, Agouti agouti1, Agouti agouti2) {
        return new Genotype(new AllelePair<>(extension1, extension2), new AllelePair<>(agouti1, agouti2));
    }

    private static CompoundTag save(Entity entity) {
        var output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, entity.registryAccess());
        entity.save(output);
        return output.buildResult();
    }
}

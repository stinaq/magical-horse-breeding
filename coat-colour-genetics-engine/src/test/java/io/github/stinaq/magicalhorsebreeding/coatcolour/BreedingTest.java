package io.github.stinaq.magicalhorsebreeding.coatcolour;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.assertj.core.data.Offset;
import org.junit.jupiter.api.Test;

class BreedingTest {
    private static final long SEED = 8;
    private static final int FOALS = 160_000;

    /** About eight standard deviations at this sample size, so only a real bias falls outside it. */
    private static final Offset<Double> TOLERANCE = Offset.offset(0.01);

    @Test
    void foalGetsOneAlleleFromEachParentAtEveryLocus() {
        var homozygousDominant = genotype(Extension.E, Extension.E, Agouti.A, Agouti.A);
        var homozygousRecessive = genotype(Extension.e, Extension.e, Agouti.a, Agouti.a);

        var foal = homozygousDominant.breedWith(homozygousRecessive, new Random(SEED));

        assertThat(foal).isEqualTo(genotype(Extension.E, Extension.e, Agouti.A, Agouti.a));
    }

    /** The 4x4 Punnett square for two parents that are heterozygous at both Loci, as sixteenths. */
    @Test
    void foalGenotypesFollowThePunnettSquare() {
        var odds = oddsOfBreedingTwoDoubleHeterozygotes(Function.identity());

        var sixteenths = Map.of(
                genotype(Extension.E, Extension.E, Agouti.A, Agouti.A), 1,
                genotype(Extension.E, Extension.E, Agouti.A, Agouti.a), 2,
                genotype(Extension.E, Extension.E, Agouti.a, Agouti.a), 1,
                genotype(Extension.E, Extension.e, Agouti.A, Agouti.A), 2,
                genotype(Extension.E, Extension.e, Agouti.A, Agouti.a), 4,
                genotype(Extension.E, Extension.e, Agouti.a, Agouti.a), 2,
                genotype(Extension.e, Extension.e, Agouti.A, Agouti.A), 1,
                genotype(Extension.e, Extension.e, Agouti.A, Agouti.a), 2,
                genotype(Extension.e, Extension.e, Agouti.a, Agouti.a), 1);
        assertThat(odds).containsOnlyKeys(sixteenths.keySet());
        sixteenths.forEach((genotype, share) ->
                assertThat(odds.get(genotype)).as("%s", genotype).isCloseTo(share / 16.0, TOLERANCE));
    }

    @Test
    void foalCoatColoursAreNineBayToThreeBlackToFourChestnut() {
        var odds = oddsOfBreedingTwoDoubleHeterozygotes(Genotype::coatColour);

        assertThat(odds).containsOnlyKeys(CoatColour.values());
        assertThat(odds.get(CoatColour.BAY)).isCloseTo(9 / 16.0, TOLERANCE);
        assertThat(odds.get(CoatColour.BLACK)).isCloseTo(3 / 16.0, TOLERANCE);
        assertThat(odds.get(CoatColour.CHESTNUT)).isCloseTo(4 / 16.0, TOLERANCE);
    }

    private static <T> Map<T, Double> oddsOfBreedingTwoDoubleHeterozygotes(Function<Genotype, T> outcome) {
        var parent = genotype(Extension.E, Extension.e, Agouti.A, Agouti.a);
        var random = new Random(SEED);
        return Stream.generate(() -> parent.breedWith(parent, random))
                .limit(FOALS)
                .collect(Collectors.groupingBy(outcome, Collectors.summingDouble(foal -> 1.0 / FOALS)));
    }

    private static Genotype genotype(Extension extension1, Extension extension2, Agouti agouti1, Agouti agouti2) {
        return new Genotype(new AllelePair<>(extension1, extension2), new AllelePair<>(agouti1, agouti2));
    }
}

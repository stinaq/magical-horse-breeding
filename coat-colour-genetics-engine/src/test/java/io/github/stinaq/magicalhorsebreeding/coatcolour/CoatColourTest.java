package io.github.stinaq.magicalhorsebreeding.coatcolour;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CoatColourTest {
    @ParameterizedTest(name = "{0}/{1} {2}/{3} is {4}")
    @CsvSource({
        "E, E, A, A, BAY",
        "E, E, A, a, BAY",
        "E, E, a, a, BLACK",
        "E, e, A, A, BAY",
        "E, e, A, a, BAY",
        "E, e, a, a, BLACK",
        "e, e, A, A, CHESTNUT",
        "e, e, A, a, CHESTNUT",
        "e, e, a, a, CHESTNUT",
    })
    void agoutiOnlyShowsWhenExtensionHasADominantAllele(
            Extension extension1, Extension extension2, Agouti agouti1, Agouti agouti2, CoatColour expected) {
        var genotype = new Genotype(new AllelePair<>(extension1, extension2), new AllelePair<>(agouti1, agouti2));

        assertThat(genotype.coatColour()).isEqualTo(expected);
    }
}

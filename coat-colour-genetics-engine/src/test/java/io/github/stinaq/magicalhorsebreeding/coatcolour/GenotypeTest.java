package io.github.stinaq.magicalhorsebreeding.coatcolour;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class GenotypeTest {
    @Test
    void isTheSameWhicheverOrderTheAllelesAreGivenIn() {
        var dominantFirst =
                new Genotype(new AllelePair<>(Extension.E, Extension.e), new AllelePair<>(Agouti.A, Agouti.a));
        var recessiveFirst =
                new Genotype(new AllelePair<>(Extension.e, Extension.E), new AllelePair<>(Agouti.a, Agouti.A));

        assertThat(recessiveFirst).isEqualTo(dominantFirst).hasSameHashCodeAs(dominantFirst);
    }
}

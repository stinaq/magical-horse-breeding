package io.github.stinaq.magicalhorsebreeding.coatcolour;

import java.util.random.RandomGenerator;

/**
 * The two Alleles a horse carries at one Locus. Order doesn't matter: {@code E/e} and {@code e/E} are equal,
 * and the dominant Allele is always {@link #first()}.
 *
 * @param <A> the Alleles of the Gene at that Locus
 */
public record AllelePair<A extends Enum<A>>(A first, A second) {
    public AllelePair {
        if (first.compareTo(second) > 0) {
            A recessive = first;
            first = second;
            second = recessive;
        }
    }

    /** Whether at least one of the two Alleles is {@code allele}. */
    public boolean has(A allele) {
        return first == allele || second == allele;
    }

    AllelePair<A> breedWith(AllelePair<A> other, RandomGenerator random) {
        return new AllelePair<>(pick(random), other.pick(random));
    }

    /** The Allele a parent passes on: either one, with equal odds. */
    private A pick(RandomGenerator random) {
        return random.nextBoolean() ? first : second;
    }
}

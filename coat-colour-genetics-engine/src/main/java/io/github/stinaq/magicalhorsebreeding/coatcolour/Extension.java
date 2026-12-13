package io.github.stinaq.magicalhorsebreeding.coatcolour;

/** The Alleles of the Extension Gene, which decides whether a horse can make black pigment. Dominant Allele first. */
public enum Extension {
    /** Dominant: black pigment is possible. */
    E,
    /** Recessive: {@code e/e} horses have only red pigment. */
    e
}

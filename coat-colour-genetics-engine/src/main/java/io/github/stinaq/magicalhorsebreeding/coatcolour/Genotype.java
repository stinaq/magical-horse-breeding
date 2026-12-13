package io.github.stinaq.magicalhorsebreeding.coatcolour;

import java.util.random.RandomGenerator;

/** The Allele pairs a horse carries at every modelled Locus. */
public record Genotype(AllelePair<Extension> extension, AllelePair<Agouti> agouti) {
    /** Breeds two horses: the Foal's Genotype gets one Allele from each parent at every Locus. */
    public Genotype breedWith(Genotype other, RandomGenerator random) {
        return new Genotype(
                extension.breedWith(other.extension, random),
                agouti.breedWith(other.agouti, random));
    }

    /** The Coat Colour this Genotype gives. Agouti only shows on horses that can make black pigment. */
    public CoatColour coatColour() {
        if (!extension.has(Extension.E)) {
            return CoatColour.CHESTNUT;
        }
        return agouti.has(Agouti.A) ? CoatColour.BAY : CoatColour.BLACK;
    }
}

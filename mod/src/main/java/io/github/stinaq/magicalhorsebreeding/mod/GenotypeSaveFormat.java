package io.github.stinaq.magicalhorsebreeding.mod;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Agouti;
import io.github.stinaq.magicalhorsebreeding.coatcolour.AllelePair;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Extension;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Genotype;
import java.util.List;

/**
 * How a {@link Genotype} is written to a world save: a version, then the two Alleles of each Locus under the Locus's
 * name. A codec is Minecraft's two-way mapping between an object and saved data.
 */
final class GenotypeSaveFormat {
    private static final int VERSION = 1;

    static final MapCodec<Genotype> CODEC = RecordCodecBuilder.mapCodec(fields -> fields.group(
                    Codec.INT.validate(GenotypeSaveFormat::checkVersion)
                            .fieldOf("version")
                            .forGetter(genotype -> VERSION),
                    allelePair(Extension.class).fieldOf("extension").forGetter(Genotype::extension),
                    allelePair(Agouti.class).fieldOf("agouti").forGetter(Genotype::agouti))
            .apply(fields, (version, extension, agouti) -> new Genotype(extension, agouti)));

    private GenotypeSaveFormat() {}

    private static DataResult<Integer> checkVersion(int version) {
        return version == VERSION
                ? DataResult.success(version)
                : DataResult.error(() -> "Unknown Genotype save version " + version);
    }

    private static <A extends Enum<A>> Codec<AllelePair<A>> allelePair(Class<A> gene) {
        return allele(gene)
                .listOf(2, 2)
                .xmap(
                        alleles -> new AllelePair<>(alleles.get(0), alleles.get(1)),
                        pair -> List.of(pair.first(), pair.second()));
    }

    private static <A extends Enum<A>> Codec<A> allele(Class<A> gene) {
        return Codec.STRING.comapFlatMap(
                name -> {
                    try {
                        return DataResult.success(Enum.valueOf(gene, name));
                    } catch (IllegalArgumentException e) {
                        return DataResult.error(() -> "Unknown " + gene.getSimpleName() + " Allele " + name);
                    }
                },
                Enum::name);
    }
}

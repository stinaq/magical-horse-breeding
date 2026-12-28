package io.github.stinaq.magicalhorsebreeding.mod;

import static org.assertj.core.api.Assertions.assertThat;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Agouti;
import io.github.stinaq.magicalhorsebreeding.coatcolour.AllelePair;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Extension;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Genotype;
import org.junit.jupiter.api.Test;

/**
 * Pins how a Genotype is written to a world save. Players' worlds hold this format, so if a test here fails, old worlds
 * no longer load: add a new version instead of changing the expected data.
 */
class GenotypeSaveFormatTest {
    private static final Genotype GENOTYPE =
            new Genotype(new AllelePair<>(Extension.E, Extension.e), new AllelePair<>(Agouti.a, Agouti.a));
    private static final JsonElement VERSION_1 =
            JsonParser.parseString("""
                    {"version": 1, "extension": ["E", "e"], "agouti": ["a", "a"]}""");

    @Test
    void writesTheVersionAndTheAllelesOfEachLocus() {
        var saved = GenotypeSaveFormat.CODEC.codec().encodeStart(JsonOps.INSTANCE, GENOTYPE);

        assertThat(saved.getOrThrow()).isEqualTo(VERSION_1);
    }

    @Test
    void readsVersion1() {
        var loaded = GenotypeSaveFormat.CODEC.codec().parse(JsonOps.INSTANCE, VERSION_1);

        assertThat(loaded.getOrThrow()).isEqualTo(GENOTYPE);
    }

    @Test
    void rejectsAVersionItDoesNotKnow() {
        var fromTheFuture = JsonParser.parseString("""
                {"version": 2, "extension": ["E", "e"], "agouti": ["a", "a"]}""");

        assertThat(GenotypeSaveFormat.CODEC.codec().parse(JsonOps.INSTANCE, fromTheFuture).isError()).isTrue();
    }

    @Test
    void rejectsAnAlleleItDoesNotKnow() {
        var unknownAllele = JsonParser.parseString("""
                {"version": 1, "extension": ["E", "x"], "agouti": ["a", "a"]}""");

        assertThat(GenotypeSaveFormat.CODEC.codec().parse(JsonOps.INSTANCE, unknownAllele).isError()).isTrue();
    }
}

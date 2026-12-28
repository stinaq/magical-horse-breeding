package io.github.stinaq.magicalhorsebreeding.mod;

import io.github.stinaq.magicalhorsebreeding.coatcolour.CoatColour;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Markings;
import net.minecraft.world.entity.animal.equine.Variant;

/** Shows Coat Colours with vanilla's horse colours, which Minecraft already saves and sends to clients. */
final class HorseCoatColours {
    private HorseCoatColours() {}

    /** Replaces the look vanilla gave the horse, including its random white markings. */
    static void show(Horse horse, CoatColour coatColour) {
        horse.setVariantAndMarkings(vanillaColour(coatColour), Markings.NONE);
    }

    private static Variant vanillaColour(CoatColour coatColour) {
        return switch (coatColour) {
            case BLACK -> Variant.BLACK;
            case BAY -> Variant.BROWN;
            case CHESTNUT -> Variant.CHESTNUT;
        };
    }
}

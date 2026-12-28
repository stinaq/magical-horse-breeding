package io.github.stinaq.magicalhorsebreeding.mod;

import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * Registers the mod's game tests: tests that run in a live world on a headless server. This source set is only loaded
 * by the test runs and is never part of the mod jar.
 */
@EventBusSubscriber(modid = MagicalHorseBreeding.MOD_ID)
final class ModGameTests {
    private static final Map<String, Consumer<GameTestHelper>> TESTS = Map.of(
            "new_horse_is_saved_with_a_genotype", HorseGenotypeGameTests::newHorseIsSavedWithAGenotype,
            "horse_keeps_its_genotype_when_reloaded", HorseGenotypeGameTests::horseKeepsItsGenotypeWhenReloaded,
            "foal_inherits_from_both_parents", HorseGenotypeGameTests::foalInheritsFromBothParents,
            "horse_and_donkey_still_have_a_mule", HorseGenotypeGameTests::horseAndDonkeyStillHaveAMule,
            "horse_shows_its_coat_colour", CoatColourGameTests::horseShowsItsCoatColour,
            "new_horse_shows_its_coat_colour", CoatColourGameTests::newHorseShowsItsCoatColour,
            "horse_saved_with_a_vanilla_look_shows_its_coat_colour",
                    CoatColourGameTests::horseSavedWithAVanillaLookShowsItsCoatColour,
            "genotype_command_prints_a_horses_genotype", GenotypeCommandGameTests::printsAHorsesGenotype,
            "genotype_command_rejects_other_animals", GenotypeCommandGameTests::rejectsOtherAnimals,
            "genotype_command_needs_an_operator", GenotypeCommandGameTests::needsAnOperator);

    /** One block of empty space, which ships with Minecraft. */
    private static final Identifier EMPTY_STRUCTURE = Identifier.withDefaultNamespace("empty");

    private static final int MAX_TICKS = 100;

    private ModGameTests() {}

    @SubscribeEvent
    static void registerTestFunctions(RegisterEvent event) {
        TESTS.forEach((name, test) -> event.register(Registries.TEST_FUNCTION, id(name), () -> test));
    }

    @SubscribeEvent
    static void registerTests(RegisterGameTestsEvent event) {
        var environment = event.registerEnvironment(id("default"));
        TESTS.keySet().forEach(name -> event.registerTest(
                id(name),
                new FunctionGameTestInstance(
                        ResourceKey.create(Registries.TEST_FUNCTION, id(name)),
                        new TestData<>(environment, EMPTY_STRUCTURE, MAX_TICKS, 0, true))));
    }

    private static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(MagicalHorseBreeding.MOD_ID, name);
    }
}

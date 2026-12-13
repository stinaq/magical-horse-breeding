package io.github.stinaq.magicalhorsebreeding.mod;

import static org.assertj.core.api.Assertions.assertThat;

import net.neoforged.fml.ModList;
import org.junit.jupiter.api.Test;

/**
 * Headless check that NeoForge loads the mod. ModDevGradle's JUnit support starts Minecraft's server side and loads
 * every mod before the first test, so a mod that fails to load fails the test run.
 */
class ModLoadsTest {
    @Test
    void neoForgeLoadsTheMod() {
        assertThat(ModList.get().getModContainerById(MagicalHorseBreeding.MOD_ID))
                .hasValueSatisfying(container ->
                        assertThat(container.getModInfo().getDisplayName()).isEqualTo("Magical Horse Breeding"));
    }
}

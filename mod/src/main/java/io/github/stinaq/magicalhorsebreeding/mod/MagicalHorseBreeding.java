package io.github.stinaq.magicalhorsebreeding.mod;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/** Entry point: NeoForge constructs this class once when it loads the mod. */
@Mod(MagicalHorseBreeding.MOD_ID)
public final class MagicalHorseBreeding {
    /** Must match {@code mod_id} in gradle.properties. */
    public static final String MOD_ID = "magicalhorsebreeding";

    private static final Logger LOGGER = LogUtils.getLogger();

    public MagicalHorseBreeding(IEventBus modEventBus) {
        HorseGenotypes.register(modEventBus);
        GenotypeCommand.register();
        LOGGER.info("Magical Horse Breeding loaded");
    }
}

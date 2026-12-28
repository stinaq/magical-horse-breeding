package io.github.stinaq.magicalhorsebreeding.mod;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import io.github.stinaq.magicalhorsebreeding.coatcolour.AllelePair;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Genotype;
import java.util.Locale;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.animal.equine.Horse;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

/** The debug command {@code /genotype <horse>}, for operators: prints a horse's Genotype and Coat Colour. */
final class GenotypeCommand {
    private static final String HORSE = "horse";

    private static final SimpleCommandExceptionType NOT_A_HORSE =
            new SimpleCommandExceptionType(Component.literal("Only horses have a Genotype"));

    private GenotypeCommand() {}

    static void register() {
        NeoForge.EVENT_BUS.addListener(GenotypeCommand::onRegisterCommands);
    }

    private static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher()
                .register(Commands.literal("genotype")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.argument(HORSE, EntityArgument.entity()).executes(GenotypeCommand::print)));
    }

    private static int print(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if (!(EntityArgument.getEntity(context, HORSE) instanceof Horse horse)) {
            throw NOT_A_HORSE.create();
        }
        var message = Component.empty()
                .append(horse.getDisplayName())
                .append(": " + describe(HorseGenotypes.of(horse)));
        context.getSource().sendSuccess(() -> message, false);
        return 1;
    }

    private static String describe(Genotype genotype) {
        return "%s %s (%s)"
                .formatted(
                        describe(genotype.extension()),
                        describe(genotype.agouti()),
                        genotype.coatColour().name().toLowerCase(Locale.ROOT));
    }

    private static String describe(AllelePair<?> pair) {
        return pair.first() + "/" + pair.second();
    }
}

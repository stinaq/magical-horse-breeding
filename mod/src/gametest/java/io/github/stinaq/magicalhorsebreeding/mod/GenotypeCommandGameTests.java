package io.github.stinaq.magicalhorsebreeding.mod;

import io.github.stinaq.magicalhorsebreeding.coatcolour.Agouti;
import io.github.stinaq.magicalhorsebreeding.coatcolour.AllelePair;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Extension;
import io.github.stinaq.magicalhorsebreeding.coatcolour.Genotype;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.commands.CommandSource;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;

/** The debug command {@code /genotype <horse>}. */
final class GenotypeCommandGameTests {
    private GenotypeCommandGameTests() {}

    static void printsAHorsesGenotype(GameTestHelper helper) {
        var horse = helper.spawn(EntityTypes.HORSE, BlockPos.ZERO);
        HorseGenotypes.set(
                horse,
                new Genotype(new AllelePair<>(Extension.E, Extension.e), new AllelePair<>(Agouti.a, Agouti.a)));

        var reply = runGenotypeCommand(helper, horse, PermissionSet.ALL_PERMISSIONS);

        helper.assertValueEqual(reply, List.of("Horse: E/e a/a (black)"), "the command's reply");
        helper.succeed();
    }

    static void rejectsOtherAnimals(GameTestHelper helper) {
        var donkey = helper.spawn(EntityTypes.DONKEY, BlockPos.ZERO);

        var reply = runGenotypeCommand(helper, donkey, PermissionSet.ALL_PERMISSIONS);

        helper.assertValueEqual(reply, List.of("Only horses have a Genotype"), "the command's reply");
        helper.succeed();
    }

    static void needsAnOperator(GameTestHelper helper) {
        var horse = helper.spawn(EntityTypes.HORSE, BlockPos.ZERO);

        var reply = runGenotypeCommand(helper, horse, PermissionSet.NO_PERMISSIONS);

        helper.assertTrue(
                reply.getFirst().startsWith("Unknown or incomplete command"),
                "players who aren't operators shouldn't have the command, but got " + reply);
        helper.succeed();
    }

    /** Runs the command the way the game does and returns the messages it sends back. */
    private static List<String> runGenotypeCommand(GameTestHelper helper, Entity target, PermissionSet permissions) {
        var reply = new ArrayList<String>();
        var server = helper.getLevel().getServer();
        // Players can use selectors like @n; a UUID picks exactly this test's animal.
        server.getCommands()
                .performPrefixedCommand(
                        server.createCommandSourceStack()
                                .withSource(new ReplyRecorder(reply))
                                .withPermission(permissions),
                        "genotype " + target.getUUID());
        return reply;
    }

    private record ReplyRecorder(List<String> reply) implements CommandSource {
        @Override
        public void sendSystemMessage(Component message) {
            reply.add(message.getString());
        }

        @Override
        public boolean acceptsSuccess() {
            return true;
        }

        @Override
        public boolean acceptsFailure() {
            return true;
        }

        @Override
        public boolean shouldInformAdmins() {
            return false;
        }
    }
}

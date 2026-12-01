package com.meakaandre.quicksilver.bench;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

/**
 * {@code /quicksilver bench [scene] [seconds]}. Beta (2026-12-01): with no scene it explains the standard set and asks
 * for {@code /qs bench confirm}, which plays it in a temporary world ({@link BenchSuite}); {@code /qs bench leave}
 * leaves that world (and it is deleted). "here" measures where the player stands.
 */
public final class BenchCommand {
    public static final int DEFAULT_SECONDS = 60;

    private BenchCommand() {
    }

    /** {@code /quicksilver bench ...}, and the same under the short alias {@code /qs}. */
    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        for (String name : new String[] {"quicksilver", "qs"}) register(dispatcher, name);
    }

    private static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, String name) {
        dispatcher.register(ClientCommands.literal(name)
            .then(ClientCommands.literal("bench")
                .executes(BenchCommand::explain)
                .then(ClientCommands.literal("confirm").executes(BenchCommand::startSet))
                .then(ClientCommands.literal("leave").executes(c -> {
                    if (!BenchSuite.leave()) {
                        c.getSource().sendError(Component.literal("[Quicksilver] You're not in the bench's temporary world."));
                        return 0;
                    }
                    return 1;
                }))
                .then(ClientCommands.argument("scene", StringArgumentType.word())
                    .suggests((c, b) -> {
                        List<String> ids = new ArrayList<>(Scenes.ids());
                        ids.add("here");
                        return SharedSuggestionProvider.suggest(ids, b);
                    })
                    .executes(c -> run(c, StringArgumentType.getString(c, "scene"), DEFAULT_SECONDS, false))
                    .then(ClientCommands.literal("confirm")
                        .executes(c -> run(c, StringArgumentType.getString(c, "scene"), DEFAULT_SECONDS, true)))
                    .then(ClientCommands.argument("seconds", IntegerArgumentType.integer(5, 1800))
                        .executes(c -> run(c, StringArgumentType.getString(c, "scene"), IntegerArgumentType.getInteger(c, "seconds"), false))
                        .then(ClientCommands.literal("confirm")
                            .executes(c -> run(c, StringArgumentType.getString(c, "scene"), IntegerArgumentType.getInteger(c, "seconds"), true)))))));
    }

    /** {@code /qs bench}: what the standard set does, how long it takes, and how to start it. */
    private static int explain(CommandContext<FabricClientCommandSource> c) {
        String why = BenchSuite.unavailable();
        if (why != null) {
            c.getSource().sendError(Component.literal("[Quicksilver] The bench can't run here: " + why));
            return 0;
        }
        String text = "[Quicksilver] Bench: plays " + String.join(", ", BenchSuite.SCENES) + " (" + BenchSuite.SECONDS
            + " s of measuring each) in a new temporary world, so your own worlds aren't changed. It saves and leaves this"
            + " world (or server) first. About " + BenchSuite.minutes() + " minutes; don't touch the mouse or keyboard"
            + " meanwhile. At the end it writes one summary file (FPS, your PC's CPU, GPU, RAM, OS, settings and mod list;"
            + " no names or addresses) and shows a Copy button. Nothing is uploaded. To start: /qs bench confirm";
        c.getSource().sendFeedback(Component.literal(text));
        com.meakaandre.quicksilver.QuicksilverClient.LOG.info("QUICKSILVER BENCH SUITE ASKED {}", text);
        return 1;
    }

    /** {@code /qs bench confirm}: plays the standard set. */
    private static int startSet(CommandContext<FabricClientCommandSource> c) {
        if (BenchRun.running() || BenchSuite.running()) {
            c.getSource().sendError(Component.literal("[Quicksilver] A bench is already running."));
            return 0;
        }
        String why = BenchSuite.unavailable();
        if (why != null) {
            c.getSource().sendError(Component.literal("[Quicksilver] The bench can't run here: " + why));
            return 0;
        }
        BenchSuite.start();
        return 1;
    }

    private static int run(CommandContext<FabricClientCommandSource> c, String id, int seconds, boolean confirmed) {
        if (BenchRun.running() || BenchSuite.running()) {
            c.getSource().sendError(Component.literal("[Quicksilver] A bench is already running."));
            return 0;
        }
        Scenes.Scene scene = null;
        if (!id.equals("here")) {
            scene = Scenes.find(id);
            if (scene == null) {
                c.getSource().sendError(Component.literal("[Quicksilver] No scene '" + id + "' here. Scenes: " + String.join(", ", Scenes.ids()) + ", here"));
                return 0;
            }
            String why = Scenes.unavailable(scene);
            if (why != null) {
                c.getSource().sendError(Component.literal("[Quicksilver] Scene '" + id + "' can't run here: " + why));
                return 0;
            }
            if (!confirmed) {
                c.getSource().sendFeedback(Component.literal("[Quicksilver] Scene '" + id + "' changes this world: it sets the gamerules"
                    + " advance_time, advance_weather and send_command_feedback to false (they stay that way), sets the time and"
                    + " weather, changes your game mode, teleports you, and runs its setup commands (they can place blocks and"
                    + " summon mobs). It also sets your render distance to " + scene.renderDistance + " while it runs."
                    + " Use a world you don't play in. To go ahead: /quicksilver bench " + id + (seconds == DEFAULT_SECONDS ? "" : " " + seconds) + " confirm"));
                return 0;
            }
        }
        BenchRun.start(scene, seconds);
        return 1;
    }
}

package com.meakaandre.quicksilver.bench;

import com.meakaandre.quicksilver.QuicksilverClient;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraft.world.level.storage.LevelStorageSource;

/**
 * Beta (2026-12-01): {@code /qs bench} with no scene. Plays the standard set (flythrough, spawn, water_glass, nether,
 * mobs) in a new temporary world, so a player's own worlds are never touched: it saves and leaves the world (or server)
 * the player is in, makes the world {@value #WORLD} (seed 12345, creative, peaceful, commands on: the scenes' setup and
 * CI's core world), plays each scene with the bench, writes one summary file ({@link BenchSummary}) and says where it is
 * in chat with a "Copy to clipboard" button. The player stays in the temporary world to read it; leaving it (Save and
 * Quit, or {@code /qs bench leave}) deletes it. A temporary world left behind by a crash is deleted at the next start.
 * Nothing is uploaded. Lives in the bench package, so the bench-only jar has it too (to compare vanilla and Sodium).
 */
public final class BenchSuite {
    /** The temporary world's folder name (under saves/); only a folder of exactly this name is ever deleted. */
    public static final String WORLD = "quicksilver-bench-temporary";
    public static final long SEED = 12345L;
    public static final List<String> SCENES = List.of("flythrough", "spawn", "water_glass", "nether", "mobs");
    public static final int SECONDS = BenchCommand.DEFAULT_SECONDS;

    private enum Phase { LEAVE, WAIT_LEFT, CREATE, WAIT_JOIN, SETTLE_WORLD, SCENE, WAIT_SCENE, SUMMARY, DONE, LEAVE_TEMP }

    private static BenchSuite current;
    /** Set when the temporary world should be deleted as soon as the game has let go of it. */
    private static boolean deletePending;

    private Phase phase = Phase.LEAVE;
    private long until;
    private int sceneIndex;
    private final List<BenchSummary.SceneResult> results = new ArrayList<>();
    private Boolean previousPauseOnLostFocus;
    private long createdAt;

    private BenchSuite() {
    }

    public static boolean running() {
        return current != null && current.phase != Phase.DONE;
    }

    /** About how long the set takes, in minutes (each scene's setup waits, settle time and measuring; the world). */
    public static int minutes() {
        double s = 45; // making the world and leaving one
        for (String id : SCENES) {
            Scenes.Scene sc = Scenes.find(id);
            if (sc == null) continue;
            s += sc.settleSeconds + SECONDS + 10;
            for (String c : sc.preamble()) if (c.startsWith("#wait ")) s += parse(c);
            for (String c : sc.setup) if (c.startsWith("#wait ")) s += parse(c);
        }
        return (int) Math.ceil(s / 60.0);
    }

    private static double parse(String waitStep) {
        try {
            return Double.parseDouble(waitStep.substring(6).trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /** Which of the set's scenes this game can't play (a scene needing a mod that isn't there), or null. */
    static String unavailable() {
        for (String id : SCENES) {
            Scenes.Scene sc = Scenes.find(id);
            if (sc == null) return "scene " + id + " is missing";
            String why = Scenes.unavailable(sc);
            if (why != null) return "scene " + id + ": " + why;
        }
        return null;
    }

    /** {@code /qs bench confirm}: starts the set. */
    static void start() {
        BenchSuite s = new BenchSuite();
        current = s;
        Minecraft mc = Minecraft.getInstance();
        s.previousPauseOnLostFocus = setPauseOnLostFocus(false);
        QuicksilverClient.LOG.info("QUICKSILVER BENCH SUITE START scenes={} world={} (the world or server the player is in is saved and left)", SCENES, WORLD);
        BenchRun.say("Bench: saving and leaving this world, then playing " + SCENES.size() + " scenes in a new temporary world (about "
            + minutes() + " minutes). Please don't touch the mouse or keyboard until it says it's done.");
        s.phase = mc.level == null ? Phase.CREATE : Phase.LEAVE;
        s.until = System.nanoTime() + 2_000_000_000L; // the chat line is read before the world goes
    }

    /** {@code /qs bench leave}: leaves the temporary world (which is then deleted). */
    static boolean leave() {
        Minecraft mc = Minecraft.getInstance();
        if (!inTemporaryWorld(mc)) return false;
        if (current != null) current.phase = Phase.LEAVE_TEMP;
        else {
            current = new BenchSuite();
            current.phase = Phase.LEAVE_TEMP;
        }
        return true;
    }

    /** Whether the player is in the bench's temporary world now. */
    public static boolean inTemporaryWorld(Minecraft mc) {
        var server = mc.getSingleplayerServer();
        if (server == null) return false;
        try {
            return worldFolder(server).equals(WORLD);
        } catch (Throwable t) {
            return false;
        }
    }

    private static String worldFolder(net.minecraft.server.MinecraftServer server) {
        Path p = server.getWorldPath(net.minecraft.world.level.storage.LevelResource.ROOT).toAbsolutePath().normalize();
        Path name = p.getFileName();
        if (name != null && name.toString().equals(".")) name = p.getParent() == null ? null : p.getParent().getFileName();
        return name == null ? "" : name.toString();
    }

    /**
     * Leaves the world as the pause screen's Save and Quit does: the level says it is leaving (a server sees a clean quit),
     * then the game disconnects behind its saving screen (single player) or progress screen (a server).
     */
    private static void leaveWorld(Minecraft mc) {
        boolean local = mc.isLocalServer();
        if (mc.level != null) mc.level.disconnect(net.minecraft.client.multiplayer.ClientLevel.DEFAULT_QUIT_MESSAGE);
        if (local) mc.disconnectWithSavingScreen();
        else mc.disconnectWithProgressScreen();
    }

    /** Client tick: the set's steps; and the temporary world's deletion once the game has let go of it. */
    public static void tick(Minecraft mc) {
        if (current != null) {
            try {
                current.step(mc);
            } catch (Throwable t) {
                QuicksilverClient.LOG.error("Quicksilver bench set failed", t);
                current.fail(mc, "error: " + t);
            }
        }
        if (deletePending && mc.level == null && mc.getSingleplayerServer() == null) {
            deletePending = false;
            deleteTemporaryWorld("left");
        }
    }

    /** The game is closing: the options the set changed go back first (so they are never saved changed). */
    public static void stopping() {
        if (current != null) current.restoreOptions();
    }

    /** At start-up: a temporary world a crash left behind goes. */
    public static void cleanLeftovers() {
        deleteTemporaryWorld("left behind by an earlier session");
    }

    private void step(Minecraft mc) {
        long now = System.nanoTime();
        switch (phase) {
            case LEAVE -> {
                if (now < until) return;
                QuicksilverClient.LOG.info("QUICKSILVER BENCH SUITE leaving the player's world (saved as the game's own Save and Quit does)");
                // the next phase first: the disconnect may run client ticks while it waits for the server
                phase = Phase.WAIT_LEFT;
                until = now + 120_000_000_000L;
                leaveWorld(mc);
            }
            case WAIT_LEFT -> {
                if (mc.level == null && mc.getSingleplayerServer() == null) {
                    phase = Phase.CREATE;
                    until = now;
                } else if (now > until) {
                    fail(mc, "the world didn't close within 2 minutes");
                }
            }
            case CREATE -> {
                if (now < until) return;
                if (!deleteTemporaryWorld("before a new bench")) {
                    fail(mc, "saves/" + WORLD + " is there and isn't the bench's own (or couldn't be deleted); remove it to bench");
                    return;
                }
                LevelSettings settings = levelSettings();
                WorldOptions options = new WorldOptions(SEED, true, false);
                QuicksilverClient.LOG.info("QUICKSILVER BENCH SUITE creating the temporary world {} (seed {})", WORLD, SEED);
                phase = Phase.WAIT_JOIN;
                until = now + 300_000_000_000L;
                createdAt = now;
                mc.createWorldOpenFlows().createFreshLevel(WORLD, settings, options, WorldPresets::createNormalWorldDimensions, new TitleScreen());
            }
            case WAIT_JOIN -> {
                if (mc.player != null && mc.level != null && inTemporaryWorld(mc)) {
                    writeMarker(mc);
                    QuicksilverClient.LOG.info("QUICKSILVER BENCH SUITE joined the temporary world");
                    phase = Phase.SETTLE_WORLD;
                    until = now + 10_000_000_000L;
                } else if (now > until || (now - createdAt > 20_000_000_000L && mc.level == null && mc.getSingleplayerServer() == null
                    && mc.gui.screen() instanceof TitleScreen)) {
                    fail(mc, "the temporary world didn't open");
                }
            }
            case SETTLE_WORLD -> {
                if (now >= until) phase = Phase.SCENE;
            }
            case SCENE -> {
                if (mc.player == null) {
                    fail(mc, "left the temporary world");
                    return;
                }
                if (sceneIndex >= SCENES.size()) {
                    phase = Phase.SUMMARY;
                    return;
                }
                Scenes.Scene sc = Scenes.find(SCENES.get(sceneIndex));
                BenchRun.lastReport = null;
                BenchRun.say("Bench scene " + (sceneIndex + 1) + " of " + SCENES.size() + ": " + sc.id + ".");
                BenchRun.start(sc, SECONDS);
                phase = Phase.WAIT_SCENE;
            }
            case WAIT_SCENE -> {
                if (BenchRun.running()) return;
                String id = SCENES.get(sceneIndex);
                if (BenchRun.lastReport == null) {
                    fail(mc, "scene " + id + " stopped");
                    return;
                }
                results.add(BenchSummary.SceneResult.of(BenchRun.lastReport));
                sceneIndex++;
                phase = Phase.SCENE;
            }
            case SUMMARY -> {
                restoreOptions();
                Path file;
                String text;
                try {
                    text = BenchSummary.text(results);
                    file = BenchSummary.write(text);
                } catch (Exception e) {
                    fail(mc, "couldn't write the summary: " + e);
                    return;
                }
                QuicksilverClient.LOG.info("QUICKSILVER BENCH SUITE END summary={}", file);
                announce(mc, file, text);
                phase = Phase.DONE;
                current = this;
            }
            case DONE -> {
                // the player reads the chat line here; leaving deletes the world (below)
                if (mc.level == null) {
                    deletePending = true;
                    current = null;
                }
            }
            case LEAVE_TEMP -> {
                restoreOptions();
                QuicksilverClient.LOG.info("QUICKSILVER BENCH SUITE leaving the temporary world (it is deleted)");
                deletePending = true;
                current = null;
                leaveWorld(mc);
                mc.gui.setScreen(new TitleScreen());
            }
        }
    }

    private void fail(Minecraft mc, String why) {
        restoreOptions();
        QuicksilverClient.LOG.warn("QUICKSILVER BENCH SUITE ABORTED: {}", why);
        BenchRun.say("Bench stopped: " + why + ". Nothing was written." + (inTemporaryWorld(mc)
            ? " This is the bench's temporary world: leaving it (Save and Quit, or /qs bench leave) deletes it." : " Your own worlds weren't changed."));
        phase = Phase.DONE;
        if (mc.level == null) {
            deletePending = true;
            current = null;
        }
    }

    private void restoreOptions() {
        if (previousPauseOnLostFocus != null) setPauseOnLostFocus(previousPauseOnLostFocus);
        previousPauseOnLostFocus = null;
    }

    /** The chat message: where the file is, a button that copies the whole summary, and the issue form's link. */
    private static void announce(Minecraft mc, Path file, String text) {
        Component copy = Component.literal("[Copy to clipboard]").withStyle(s -> s
            .withClickEvent(new ClickEvent.CopyToClipboard(text))
            .withHoverEvent(new HoverEvent.ShowText(Component.literal("Copies the whole summary; paste it into a \"Bench result\" issue")))
            .withColor(net.minecraft.ChatFormatting.GREEN)
            .withUnderlined(true));
        Component form = Component.literal("Bench result form").withStyle(s -> s
            .withClickEvent(new ClickEvent.OpenUrl(java.net.URI.create(BenchSummary.ISSUES)))
            .withHoverEvent(new HoverEvent.ShowText(Component.literal(BenchSummary.ISSUES)))
            .withColor(net.minecraft.ChatFormatting.AQUA)
            .withUnderlined(true));
        Component first = Component.literal("[Quicksilver] Bench done. Summary: " + file.toAbsolutePath());
        Component second = Component.literal("").append(copy).append(Component.literal(", then paste it into the ")).append(form)
            .append(Component.literal(" on GitHub. Nothing was uploaded. Leave this temporary world (Save and Quit, or /qs bench leave) and it is deleted."));
        if (mc.player != null) {
            mc.gui.hud.getChat().addClientSystemMessage(first);
            mc.gui.hud.getChat().addClientSystemMessage(second);
        }
        QuicksilverClient.LOG.info("QUICKSILVER BENCH SUITE CHAT {} {}", first.getString(), second.getString());
    }

    /** Creative, peaceful, commands allowed (the scenes set themselves up with commands; CI's core world is the same). */
    private static LevelSettings levelSettings() {
        return new LevelSettings("Quicksilver bench (temporary)", GameType.CREATIVE,
            new LevelSettings.DifficultySettings(Difficulty.PEACEFUL, false, false), true, WorldDataConfiguration.DEFAULT);
    }

    /** The file that marks the folder as the bench's own: only a folder holding it is ever deleted. */
    static final String MARKER = "quicksilver-bench-temporary.txt";

    private static void writeMarker(Minecraft mc) {
        try {
            var server = mc.getSingleplayerServer();
            if (server == null) return;
            Path root = server.getWorldPath(net.minecraft.world.level.storage.LevelResource.ROOT).toAbsolutePath().normalize();
            Files.writeString(root.resolve(MARKER), "Made by Quicksilver's /qs bench; deleted when you leave this world.\n");
        } catch (Exception e) {
            QuicksilverClient.LOG.warn("Quicksilver bench: could not mark the temporary world: {}", e.toString());
        }
    }

    /**
     * Deletes saves/{@value #WORLD} if it is the bench's own (it holds {@link #MARKER}); never any other folder. True when
     * the folder is gone (or never was), false when it is still there.
     */
    private static boolean deleteTemporaryWorld(String why) {
        Minecraft mc = Minecraft.getInstance();
        LevelStorageSource source = mc.getLevelSource();
        Path dir = source.getBaseDir().resolve(WORLD);
        if (!Files.exists(dir)) return true;
        if (!Files.isRegularFile(dir.resolve(MARKER))) {
            QuicksilverClient.LOG.warn("Quicksilver bench: saves/{} isn't the bench's own (no {}); not deleted", WORLD, MARKER);
            return false;
        }
        try {
            try (LevelStorageSource.LevelStorageAccess access = source.createAccess(WORLD)) {
                access.deleteLevel();
            }
            QuicksilverClient.LOG.info("QUICKSILVER BENCH SUITE deleted the temporary world {} ({})", WORLD, why);
        } catch (Exception e) {
            QuicksilverClient.LOG.warn("Quicksilver bench: could not delete the temporary world {} ({}): {}", WORLD, why, e.toString());
        }
        return !Files.exists(dir);
    }

    /** The game's "pause when the window loses focus" (the bench gives no input; a pause would stop it); the old value. */
    private static Boolean setPauseOnLostFocus(boolean value) {
        var opts = Minecraft.getInstance().options;
        boolean old = opts.pauseOnLostFocus;
        opts.pauseOnLostFocus = value;
        return old;
    }
}

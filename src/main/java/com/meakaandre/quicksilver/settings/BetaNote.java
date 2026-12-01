package com.meakaandre.quicksilver.settings;

import com.meakaandre.quicksilver.QuicksilverClient;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;

/**
 * Beta (2026-12-01): on the first start of a beta (or alpha) build, one chat line once the player is in a world:
 * "Quicksilver beta: thanks for testing! Run /qs bench and share the result: <issues link>". Shown once per version
 * ({@code beta-note-shown} in the config); the settings screen's "Beta note" switch ({@code beta-note=off}) turns it off.
 * Never in CI's measure runs (their config is never written) nor while a bench runs.
 */
public final class BetaNote {
    public static final String KEY = "beta-note", SHOWN = "beta-note-shown";
    public static final String LINK = "https://github.com/meakaandre-tech/Quicksilver/issues/new?template=bench-result.yml";
    private static boolean done, checked;
    private static long joinedAt;

    private BetaNote() {
    }

    /** This build's version ("1.0.0-beta.1+26.3"). */
    public static String version() {
        return FabricLoader.getInstance().getModContainer("quicksilver").map(m -> m.getMetadata().getVersion().getFriendlyString()).orElse("?");
    }

    /** Whether this build is a beta or alpha. */
    public static boolean isBeta() {
        String v = version();
        return v.contains("-beta") || v.contains("-alpha");
    }

    public static boolean on() {
        return !"off".equals(Settings.extra(KEY, "on"));
    }

    public static void setOn(boolean on) {
        Settings.setExtra(KEY, on ? "on" : "off");
    }

    /** Client tick: once in a world for 3 s, the line (if this beta build hasn't shown it yet and the note is on). */
    public static void tick(Minecraft mc) {
        if (done) return;
        if (mc.player == null) {
            joinedAt = 0;
            return;
        }
        if (com.meakaandre.quicksilver.bench.BenchSuite.running()) return;
        if (!checked) {
            // the config is read once (not every tick)
            checked = true;
            if (Boolean.getBoolean("quicksilver.ci.measureOnly") || Boolean.getBoolean("quicksilver.ci.noBetaNote") || !isBeta() || !on()
                || version().equals(Settings.extra(SHOWN, ""))) {
                done = true;
                return;
            }
        }
        long now = System.nanoTime();
        if (joinedAt == 0) joinedAt = now;
        if (now - joinedAt < 3_000_000_000L) return;
        done = true;
        Settings.setExtra(SHOWN, version());
        Component link = Component.literal(LINK).withStyle(s -> s
            .withClickEvent(new ClickEvent.OpenUrl(java.net.URI.create(LINK)))
            .withHoverEvent(new HoverEvent.ShowText(Component.literal("Opens the \"Bench result\" form on GitHub")))
            .withUnderlined(true));
        Component msg = Component.literal("Quicksilver beta: thanks for testing! Run /qs bench and share the result: ").append(link)
            .append(Component.literal(" (turn this note off in Video Settings > Quicksilver > Beta)"));
        mc.gui.hud.getChat().addClientSystemMessage(msg);
        QuicksilverClient.LOG.info("QUICKSILVER BETA NOTE {}", msg.getString());
    }
}

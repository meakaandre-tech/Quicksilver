package com.meakaandre.quicksilver.bench;

import com.google.gson.JsonObject;
import com.meakaandre.quicksilver.QuicksilverClient;
import com.meakaandre.quicksilver.probe.Capabilities;
import com.meakaandre.quicksilver.probe.Machine;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.Minecraft;

/**
 * Beta (2026-12-01): the no-scene bench's one summary file, plain text to paste into a "Bench result" issue. It holds
 * exactly what README.md lists ("What the bench summary contains") and nothing else: no username, no world or server
 * name, no address, no path. Written to {@code <game dir>/quicksilver/bench/summary-<time>.txt}.
 */
public final class BenchSummary {
    public static final String ISSUES = "https://github.com/meakaandre-tech/Quicksilver/issues/new?template=bench-result.yml";
    public static final String FIRST_LINE = "Quicksilver bench summary (format 1)";

    /** The full jar's settings line (preset, Shader, Look, Far terrain, Lighting); null in the bench-only jar. */
    public static volatile Supplier<String> settings;

    /** Mods that are the game, its loader or Java (not "other mods"). */
    private static final Set<String> BUILT_IN = Set.of("minecraft", "java", "fabricloader", "mixinextras");

    private BenchSummary() {
    }

    /** One scene's numbers. */
    public record SceneResult(String id, double fpsAverage, double low1pct, long over50ms, int frames) {
        static SceneResult of(JsonObject report) {
            JsonObject fps = report.getAsJsonObject("fps"), ft = report.getAsJsonObject("frameTime");
            return new SceneResult(report.get("scene").getAsString(), fps.get("average").getAsDouble(), fps.get("low1pct").getAsDouble(),
                ft.get("over50ms").getAsLong(), fps.get("frames").getAsInt());
        }
    }

    static String text(List<SceneResult> results) {
        Minecraft mc = Minecraft.getInstance();
        Capabilities caps = QuicksilverClient.capabilities();
        StringBuilder b = new StringBuilder();
        b.append(FIRST_LINE).append('\n');
        boolean full = BenchModules.jar.equals("quicksilver");
        b.append("quicksilver: ").append(full ? version("quicksilver") : "not installed (bench jar " + version("quicksilver_bench") + ")").append('\n');
        b.append("minecraft: ").append(version("minecraft")).append('\n');
        Supplier<String> s = settings;
        b.append("settings: ").append(full && s != null ? s.get() : "none (no Quicksilver)").append('\n');
        b.append("os: ").append(caps == null ? System.getProperty("os.name") + " " + System.getProperty("os.version") : caps.os()).append('\n');
        b.append("cpu: ").append(Machine.cpuName()).append(" (").append(Runtime.getRuntime().availableProcessors()).append(" threads)").append('\n');
        if (caps != null) {
            b.append("gpu: ").append(caps.renderer()).append(" (").append(caps.gpuVendor()).append(")").append('\n');
            b.append("driver: ").append(caps.driverVersion()).append(", ").append(caps.backend())
                .append(caps.isOpenGl() ? " " + caps.glVersion() : "").append('\n');
        } else {
            b.append("gpu: unknown\ndriver: unknown\n");
        }
        long ram = Machine.ramBytes();
        b.append("ram: ").append(ram > 0 ? String.format(Locale.ROOT, "%.1f GB", ram / 1073741824.0) : "unknown")
            .append(", max heap ").append(Runtime.getRuntime().maxMemory() / 1048576).append(" MB").append('\n');
        b.append("window: ").append(mc.getWindow().getWidth()).append("x").append(mc.getWindow().getHeight()).append('\n');
        b.append("scenes (").append(BenchSuite.SECONDS).append(" s each): fps average | 1% low | frames over 50 ms\n");
        for (SceneResult r : results) {
            b.append(String.format(Locale.ROOT, "  %s: %.1f | %.1f | %d (of %d frames)%n", r.id(), r.fpsAverage(), r.low1pct(), r.over50ms(), r.frames()));
        }
        b.append("other mods: ").append(otherMods()).append('\n');
        return b.toString().replace(System.lineSeparator(), "\n");
    }

    static Path write(String text) throws Exception {
        Path dir = FabricLoader.getInstance().getGameDir().resolve("quicksilver").resolve("bench");
        Files.createDirectories(dir);
        Path f = dir.resolve("summary-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt");
        Files.writeString(f, text, StandardCharsets.UTF_8);
        return f;
    }

    /** Every mod but the game, its loader, Java, Quicksilver and the mods inside another mod's jar or Fabric API's parts: id version. */
    static String otherMods() {
        StringBuilder b = new StringBuilder();
        FabricLoader.getInstance().getAllMods().stream()
            .filter(m -> m.getContainingMod().isEmpty())
            // Fabric API's own modules (one jar to a player; separate in a development run): fabric-api stands for them
            .filter(m -> !m.getMetadata().containsCustomValue("fabric-api:module-lifecycle"))
            .filter(m -> !BUILT_IN.contains(m.getMetadata().getId()))
            .filter(m -> !m.getMetadata().getId().equals("quicksilver") && !m.getMetadata().getId().equals("quicksilver_bench"))
            .map(m -> m.getMetadata().getId() + " " + m.getMetadata().getVersion().getFriendlyString())
            .sorted()
            .forEach(x -> b.append(b.isEmpty() ? "" : ", ").append(x));
        return b.isEmpty() ? "none" : b.toString();
    }

    private static String version(String id) {
        return FabricLoader.getInstance().getModContainer(id).map(ModContainer::getMetadata)
            .map(m -> m.getVersion().getFriendlyString()).orElse("?");
    }
}

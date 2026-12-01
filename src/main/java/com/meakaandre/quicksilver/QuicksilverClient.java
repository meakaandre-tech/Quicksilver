package com.meakaandre.quicksilver;

import com.meakaandre.quicksilver.bench.BenchCommand;
import com.meakaandre.quicksilver.bench.BenchRun;
import com.meakaandre.quicksilver.probe.Capabilities;
import com.meakaandre.quicksilver.probe.CapabilityProbe;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client entrypoint. Package 0 only measures: the capability probe, the counters and the bench. Later modules read
 * {@link #capabilities()} to pick their fast path or fallback; nothing does yet. On a dedicated server nothing here
 * runs and no mixin applies (they are all client mixins).
 */
public final class QuicksilverClient implements ClientModInitializer {
    public static final Logger LOG = LoggerFactory.getLogger("Quicksilver");

    private static volatile Capabilities capabilities;

    /** What the device offers, read once at start-up; null until then. Read-only. */
    public static Capabilities capabilities() {
        return capabilities;
    }

    @Override
    public void onInitializeClient() {
        // release prep: next to Sodium or Iris, Quicksilver registers nothing and says so once (bench/StandDown)
        if (com.meakaandre.quicksilver.bench.StandDown.active()) {
            com.meakaandre.quicksilver.compat.StandDownMessage.init();
            return;
        }
        // what each module reports in the bench (package 4b: the bench-only jar has the bench without them)
        BenchSections.register();
        init();
        // phase 2, P2-1: a client's later rebuilds of the states' caches (a server's tags arriving) leave no shape tables
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(
            mc -> com.meakaandre.quicksilver.memory.ShapeDedup.dropTables());
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STARTED.register(
            mc -> com.meakaandre.quicksilver.memory.Memory.report());
        // package 6: a reloaded entity texture empties the entity atlas between frames
        ClientTickEvents.START_CLIENT_TICK.register(mc -> com.meakaandre.quicksilver.entity.EntityAtlas.tick());
        // package 6: far entity LOD's command (/quicksilver lod on|off|distance N)
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> com.meakaandre.quicksilver.entity.EntityLod.register(dispatcher));
        // package A: approximations and speed options (config, /quicksilver speed)
        com.meakaandre.quicksilver.speed.Speed.load();
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> com.meakaandre.quicksilver.speed.Speed.register(dispatcher));
        // package 9: the options screen (Video Settings > Quicksilver..., Mod Menu, /qs settings), presets, the config file
        com.meakaandre.quicksilver.settings.Settings.load();
        com.meakaandre.quicksilver.settings.VideoSettingsButton.register();
        // beta: the bench summary's settings line, and the first start's note asking for a bench result
        com.meakaandre.quicksilver.bench.BenchSummary.settings = com.meakaandre.quicksilver.settings.Settings::summaryLine;
        ClientTickEvents.END_CLIENT_TICK.register(com.meakaandre.quicksilver.settings.BetaNote::tick);
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> {
            for (String name : new String[] {"quicksilver", "qs"}) {
                dispatcher.register(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal(name).then(
                    net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("settings").executes(c -> {
                        com.meakaandre.quicksilver.settings.VideoSettingsButton.openNextTick = true;
                        return 1;
                    })));
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(com.meakaandre.quicksilver.settings.VideoSettingsButton::tick);
        ClientTickEvents.END_CLIENT_TICK.register(com.meakaandre.quicksilver.look.PixelArt::tick);
        // package 11: the pixel art look's CI resize test (/quicksilver pixelart resizetest)
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> {
            for (String name : new String[] {"quicksilver", "qs"}) {
                dispatcher.register(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal(name).then(
                    net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("pixelart").then(
                        net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("resizetest").executes(c -> {
                            com.meakaandre.quicksilver.look.PixelArt.resizeTest();
                            return 1;
                        }))));
            }
        });
        // main fix 2 (2026-12-01): CI's Quicksilver runs log every change of an armor stand's client-side pose (lights.all_fast
        // flaked twice on the stand's outline only: is its rotation or position changing after it was summoned?)
        if (Boolean.getBoolean("quicksilver.debug.logUploadQueue")) {
            java.util.Map<Integer, String> seen = new java.util.HashMap<>();
            ClientTickEvents.END_CLIENT_TICK.register(mc -> {
                if (mc.level == null) {
                    seen.clear();
                    return;
                }
                for (net.minecraft.world.entity.Entity e : mc.level.entitiesForRendering()) {
                    if (!e.getClass().getSimpleName().equals("ArmorStand") || !(e instanceof net.minecraft.world.entity.LivingEntity le)) continue;
                    String st = String.format(java.util.Locale.ROOT, "yRot %.5f yRotO %.5f body %.5f bodyO %.5f head %.5f pos %.6f %.6f %.6f old %.6f %.6f %.6f",
                        e.getYRot(), e.yRotO, le.yBodyRot, le.yBodyRotO, e.getYHeadRot(), e.getX(), e.getY(), e.getZ(), e.xo, e.yo, e.zo);
                    if (!st.equals(seen.put(e.getId(), st))) LOG.info("QUICKSILVER CI ARMOR STAND {} {}", e.getId(), st);
                }
            });
        }
        // package 12: far terrain (off by default) and its command (/quicksilver far status | probe <x> <z>)
        com.meakaandre.quicksilver.far.FarTerrain.init();
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> {
            for (String name : new String[] {"quicksilver", "qs"}) {
                dispatcher.register(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal(name).then(
                    net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("far")
                        .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("status").executes(c -> {
                            String line = com.meakaandre.quicksilver.far.FarTerrain.status();
                            LOG.info("Quicksilver far terrain status: {}", line);
                            c.getSource().sendFeedback(net.minecraft.network.chat.Component.literal("[Quicksilver] far terrain: " + line));
                            return 1;
                        }))
                        .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("mark")
                            .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("on").executes(c -> {
                                com.meakaandre.quicksilver.terrain.FarLayer.mark(true);
                                return 1;
                            }))
                            .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("off").executes(c -> {
                                com.meakaandre.quicksilver.terrain.FarLayer.mark(false);
                                return 1;
                            })))
                        .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("wait").executes(c -> {
                            com.meakaandre.quicksilver.far.FarTerrain.waitSettled();
                            return 1;
                        }))
                        .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("probe")
                            .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument("x", com.mojang.brigadier.arguments.IntegerArgumentType.integer())
                                .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument("z", com.mojang.brigadier.arguments.IntegerArgumentType.integer()).executes(c -> {
                                    int x = com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(c, "x");
                                    int z = com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(c, "z");
                                    String line = com.meakaandre.quicksilver.far.FarTerrain.probe(x, z);
                                    LOG.info("Quicksilver far terrain probe {} {}: {}", x, z, line);
                                    c.getSource().sendFeedback(net.minecraft.network.chat.Component.literal("[Quicksilver] far terrain at " + x + " " + z + ": " + line));
                                    return 1;
                                }))))));
            }
        });
        // package 12c: CI's far suite sets the render distance from a step (the cliff seam's view with real terrain past the band)
        if (Boolean.getBoolean("quicksilver.ci.farCommands")) {
            ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> dispatcher.register(
                net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("quicksilver").then(
                    net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("far").then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("find")
                        .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument("kind", com.mojang.brigadier.arguments.StringArgumentType.word()).executes(c -> {
                            com.meakaandre.quicksilver.far.FarTerrain.find(com.mojang.brigadier.arguments.StringArgumentType.getString(c, "kind"));
                            return 1;
                        })))).then(
                    net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal("cirenderdistance")
                        .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument("chunks", com.mojang.brigadier.arguments.IntegerArgumentType.integer(2, 32)).executes(c -> {
                            int n = com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(c, "chunks");
                            net.minecraft.client.Minecraft.getInstance().options.renderDistance().set(n);
                            LOG.info("Quicksilver CI: render distance {}", n);
                            return 1;
                        })))));
        }
        if (Boolean.getBoolean("quicksilver.ci.screenTest")) {
            ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> com.meakaandre.quicksilver.settings.ScreenTest.register(dispatcher));
            ClientTickEvents.END_CLIENT_TICK.register(com.meakaandre.quicksilver.settings.ScreenTest::tick);
        }
        // package 4c: server-aware meshing threads (listens to the integrated server's ticks)
        com.meakaandre.quicksilver.mesher.ServerAware.init();
        // CI: the renderer's self-test, once in a world (package 4)
        if (Boolean.getBoolean("quicksilver.debug.verifyRenderer")) {
            ClientTickEvents.END_CLIENT_TICK.register(com.meakaandre.quicksilver.frapi.RendererSelfTest::tick);
        }
    }

    /** The probe, the bench command and its tick: everything the bench-only jar runs too. */
    public static void init() {
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            try {
                capabilities = CapabilityProbe.run();
                LOG.info("Quicksilver capabilities: {}", capabilities.describe());
            } catch (Throwable t) {
                LOG.error("Quicksilver capability probe failed", t);
            }
        });
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> BenchCommand.register(dispatcher));
        ClientTickEvents.END_CLIENT_TICK.register(BenchRun::tick);
        // beta: the no-scene bench's set and its temporary world (and one a crash left behind goes at start-up)
        ClientTickEvents.END_CLIENT_TICK.register(com.meakaandre.quicksilver.bench.BenchSuite::tick);
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> com.meakaandre.quicksilver.bench.BenchSuite.cleanLeftovers());
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> com.meakaandre.quicksilver.bench.BenchSuite.stopping());
    }
}

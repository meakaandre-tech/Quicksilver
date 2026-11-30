package com.meakaandre.quicksilver.look;

import com.meakaandre.quicksilver.speed.Speed;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.lwjgl.system.MemoryUtil;

/**
 * Package 14: light glow ({@code option.light-glow}, in the Lighting section, off by default and in every preset; it
 * works with dynamic lights on or off): a soft glow around torches, lanterns, lava, glowstone and the other blocks that
 * give light. The light blocks near the camera ({@link #REACH}) are found once per section mesh (a block change makes a
 * new mesh: the terrain module's entry) on the render thread, a few sections a frame; each frame the {@link #MAX} nearest
 * are drawn as soft discs added over the picture, hidden where something nearer covers the block. Render thread.
 */
public final class LightGlow {
    private LightGlow() {
    }

    static final int MAX = 64;
    /** Blocks from the camera within which light blocks glow. */
    static final double REACH = 40.0;
    static final int PER_FRAME = 6;
    static final BindGroupLayout GLOW = BindGroupLayout.builder().withUniform("QsGlow", UniformType.UNIFORM_BUFFER).build();
    static final int UBO_BYTES = 16 + MAX * 32;

    public static boolean on() {
        return Speed.LIGHT_GLOW.on() && !ShaderLook.isBroken();
    }

    private static int budget;
    private static final float[] POS = new float[MAX * 4], COL = new float[MAX * 4];
    private static final double[] DIST = new double[MAX];
    private static int count, lastCount;
    static long frames;
    private static final ConcurrentHashMap<Block, float[]> COLOURS = new ConcurrentHashMap<>();

    /** Once a frame, before the sections are walked. */
    public static void beginFrame() {
        budget = PER_FRAME;
        lastCount = count;
        count = 0;
    }

    /**
     * The terrain module's walk over the visible sections: a section near enough adds its light blocks (worked out once
     * per mesh: {@code cache} is the entry's slot; null means not known yet). Returns the slot's value.
     */
    public static int[] section(int[] cache, int originX, int originY, int originZ, double camX, double camY, double camZ) {
        double dx = Math.max(0, Math.max(originX - camX, camX - originX - 16)), dy = Math.max(0, Math.max(originY - camY, camY - originY - 16)),
            dz = Math.max(0, Math.max(originZ - camZ, camZ - originZ - 16));
        if (dx * dx + dy * dy + dz * dz > REACH * REACH) return cache;
        if (cache == null) {
            if (budget <= 0) return null;
            budget--;
            cache = scan(originX >> 4, originY >> 4, originZ >> 4);
        }
        for (int i = 0; i + 1 < cache.length; i += 2) {
            int packed = cache[i];
            int x = originX + (packed & 15), y = originY + ((packed >> 4) & 15), z = originZ + ((packed >> 8) & 15);
            int level = cache[i + 1] & 15, colour = cache[i + 1] >>> 8;
            add(x + 0.5 - camX, y + 0.5 - camY, z + 0.5 - camZ, level, colour);
        }
        return cache;
    }

    private static final int[] NONE = new int[0];

    /** The light blocks of a section: (x | y << 4 | z << 8, level | colour index << 8) pairs. */
    private static int[] scan(int sx, int sy, int sz) {
        var level = Minecraft.getInstance().level;
        if (level == null) return NONE;
        LevelChunk chunk = level.getChunkSource().getChunk(sx, sz, false);
        if (chunk == null) return NONE;
        int idx = level.getSectionIndexFromSectionY(sy);
        LevelChunkSection[] sections = chunk.getSections();
        if (idx < 0 || idx >= sections.length || sections[idx] == null || sections[idx].hasOnlyAir()) return NONE;
        LevelChunkSection s = sections[idx];
        it.unimi.dsi.fastutil.ints.IntArrayList out = new it.unimi.dsi.fastutil.ints.IntArrayList();
        for (int y = 0; y < 16; y++) {
            for (int z = 0; z < 16; z++) {
                for (int x = 0; x < 16; x++) {
                    BlockState st = s.getBlockState(x, y, z);
                    int light = st.getLightEmission();
                    if (light < 6) continue;
                    out.add(x | y << 4 | z << 8);
                    out.add(light | colourIndex(st.getBlock()) << 8);
                }
            }
        }
        return out.isEmpty() ? NONE : out.toIntArray();
    }

    private static final float[][] PALETTE = {
        {1.0f, 0.72f, 0.38f}, // warm: torches, lanterns, fire, glowstone
        {1.0f, 0.45f, 0.15f}, // lava, magma
        {0.45f, 0.75f, 1.0f}, // soul fire
        {1.0f, 0.25f, 0.2f},  // redstone
        {0.75f, 0.9f, 1.0f},  // sea lantern, end rod, beacon
        {0.8f, 0.55f, 1.0f},  // amethyst, crying obsidian
        {0.7f, 1.0f, 0.55f},  // froglights (pearlescent is near white), glow lichen
    };

    private static int colourIndex(Block b) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(b);
        String p = id == null ? "" : id.getPath();
        if (p.contains("soul")) return 2;
        if (p.contains("redstone")) return 3;
        if (p.contains("lava") || p.contains("magma")) return 1;
        if (p.contains("sea_lantern") || p.contains("end_rod") || p.contains("beacon") || p.contains("conduit")) return 4;
        if (p.contains("amethyst") || p.contains("crying")) return 5;
        if (p.contains("froglight") || p.contains("lichen") || p.contains("sea_pickle")) return 6;
        return 0;
    }

    private static void add(double x, double y, double z, int level, int colour) {
        double d = Math.sqrt(x * x + y * y + z * z);
        if (d > REACH) return;
        int slot;
        if (count < MAX) {
            slot = count++;
        } else {
            // full: replace the farthest if this one is nearer
            slot = 0;
            for (int i = 1; i < MAX; i++) if (DIST[i] > DIST[slot]) slot = i;
            if (DIST[slot] <= d) return;
        }
        DIST[slot] = d;
        POS[slot * 4] = (float) x;
        POS[slot * 4 + 1] = (float) y;
        POS[slot * 4 + 2] = (float) z;
        POS[slot * 4 + 3] = level;
        float[] c = PALETTE[Math.max(0, Math.min(PALETTE.length - 1, colour))];
        COL[slot * 4] = c[0];
        COL[slot * 4 + 1] = c[1];
        COL[slot * 4 + 2] = c[2];
        COL[slot * 4 + 3] = 1f;
    }

    private static GpuBuffer ubo;
    private static ByteBuffer scratch;
    private static RenderPipeline pipe;
    private static GpuFormat pipeFormat;
    private static boolean pipeReversed, pipeZeroToOne;

    /** After the world (and the shader look's passes, if on): the frame's glows over the picture. */
    static void draw(GpuDevice device, CommandEncoder enc, RenderTarget main, GpuFormat colour, GpuBuffer look, boolean reversed, boolean zeroToOne) {
        int n = count;
        if (n == 0 || look == null) return;
        if (pipe == null || pipeFormat != colour || pipeReversed != reversed || pipeZeroToOne != zeroToOne) {
            RenderPipeline.Builder b = RenderPipeline.builder()
                .withLocation(Identifier.fromNamespaceAndPath("quicksilver", "pipeline/qs_glow"))
                .withVertexShader(Identifier.fromNamespaceAndPath("quicksilver", "core/qs_glow"))
                .withFragmentShader(Identifier.fromNamespaceAndPath("quicksilver", "core/qs_glow"))
                .withBindGroupLayout(ShaderLook.LOOK)
                .withBindGroupLayout(GLOW)
                .withBindGroupLayout(BindGroupLayouts.SAMPLER2)
                .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
                .withDepthStencilState(Optional.empty())
                .withColorTargetState(new ColorTargetState(Optional.of(BlendFunction.ADDITIVE), colour, ColorTargetState.WRITE_COLOR));
            if (reversed) b.withShaderDefine("QS_REVERSED_DEPTH");
            if (zeroToOne) b.withShaderDefine("QS_ZERO_TO_ONE");
            pipe = b.build();
            pipeFormat = colour;
            pipeReversed = reversed;
            pipeZeroToOne = zeroToOne;
        }
        CompiledRenderPipeline c = RenderSystem.getCompiledPipelineNullable(pipe);
        if (c == null) throw new IllegalStateException("pipeline " + pipe.getLocation() + " did not compile");
        if (ubo == null) ubo = device.createBuffer(() -> "Quicksilver light glow", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UBO_BYTES);
        if (scratch == null) scratch = MemoryUtil.memAlloc(UBO_BYTES);
        ByteBuffer b = scratch;
        b.putFloat(0, n).putFloat(4, 0f).putFloat(8, 0f).putFloat(12, 0f);
        for (int i = 0; i < MAX; i++) {
            for (int k = 0; k < 4; k++) {
                b.putFloat(16 + i * 32 + k * 4, i < n ? POS[i * 4 + k] : 0f);
                b.putFloat(16 + i * 32 + 16 + k * 4, i < n ? COL[i * 4 + k] : 0f);
            }
        }
        b.position(0).limit(UBO_BYTES);
        enc.writeToBuffer(ubo.slice(), b);
        var nearest = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        try (RenderPass pass = enc.createRenderPass(() -> "Quicksilver light glow", main.getColorTextureView(), Optional.empty(), null, OptionalDouble.empty())) {
            pass.setPipeline(c);
            pass.setUniform("QsLook", look);
            pass.setUniform("QsGlow", ubo);
            pass.setUniform("Sampler2", main.getDepthTextureView(), nearest);
            pass.draw(6, n, 0, 0);
        }
        frames++;
    }

    public static int lastCount() {
        return lastCount;
    }
}

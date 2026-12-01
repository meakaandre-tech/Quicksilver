package com.meakaandre.quicksilver.look;

import com.google.gson.JsonObject;
import com.meakaandre.quicksilver.QuicksilverClient;
import com.meakaandre.quicksilver.speed.Speed;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryUtil;

/**
 * Package 14: the shader look (design: "a built-in shader-ish look", since Quicksilver doesn't run Iris shader packs).
 * Pixel-locked: every effect is worked out once per texture pixel (16 a block), so it stays blocky. {@code option.shader}
 * 0 off (the default, in every preset), 1 Fast, 2 Fancy; each effect has its own switch ({@code option.shader-*}, on by
 * default, in no preset).
 *
 * <p>Shared by every effect: the look's uniform block ({@code QsLook}, once a frame: the camera, the frame's projection
 * and rotation, the time, the sun and moon, the sky's and fog's colours, the weather) and the look mask, one texel per
 * 16-pixel tile of the block atlas holding what the tile's sprite is (water, a plant and how it sways), built from the
 * sprites' names when the atlas is (re)loaded. With the look off nothing here runs and nothing is drawn differently.
 *
 * <p>Clean room: the ideas are the usual ones (ripples, a Fresnel sky reflection, a glint, sway, a shadow map,
 * screen-space reflections); the code is Quicksilver's own, no shader pack's. Render thread.
 */
public final class ShaderLook {
    private ShaderLook() {
    }

    /** The look mask's classes (one byte a tile). */
    public static final int NONE = 0, GROUND_PLANT = 1, LEAVES = 2, HANGING = 3, TALL_TOP = 4, WATER = 5, FIELD = 6;

    // ---- settings

    /** 0 off, 1 Fast, 2 Fancy (0 while the look failed this session). */
    public static int level() {
        return broken ? 0 : Speed.SHADER.value();
    }

    public static boolean water() {
        return level() > 0 && Speed.SHADER_WATER.on();
    }

    public static boolean plants() {
        return level() > 0 && Speed.SHADER_PLANTS.on();
    }

    public static boolean sky() {
        return level() > 0 && Speed.SHADER_SKY.on();
    }

    public static boolean reflections() {
        return level() > 1 && Speed.SHADER_REFLECTIONS.on();
    }

    public static boolean shadows() {
        return level() > 1 && Speed.SHADER_SHADOWS.on();
    }

    public static boolean rays() {
        return level() > 1 && Speed.SHADER_RAYS.on();
    }

    private static boolean broken;
    private static String lastLog = "";

    /** A failure elsewhere (the terrain module's part): the look stays off for the session. */
    public static void failed(String where, Throwable t) {
        fail(where, t);
    }

    static void fail(String where, Throwable t) {
        broken = true;
        QuicksilverClient.LOG.error("Quicksilver shader look failed ({}); it stays off for this session", where, t);
    }

    // ---- the frame's camera (hooks)

    private static final Matrix4f VIEW = new Matrix4f(), PROJ = new Matrix4f();
    private static boolean viewSeen, projSeen;

    /** Mixin (the level renderer's prepare): the camera's rotation this frame. */
    public static void view(Matrix4fc rotation) {
        VIEW.set(rotation);
        viewSeen = true;
    }

    /** Whether the projection hook should hand over its matrix (only while the look is on). */
    public static boolean wantsProjection() {
        return level() > 0 || LightGlow.on();
    }

    /** Mixin (the projection buffer): a perspective projection, the latest kept (the world's, before the level renders). */
    public static void projection(Matrix4fc m) {
        if (m == null || m.m23() == 0.0f) return;
        PROJ.set(m);
        projSeen = true;
    }

    // ---- the frame's sky (SkyRenderer's state)

    private static float sunAngle = 0f, moonAngle = (float) Math.PI;
    private static float[] skyColour, sunsetColour;
    private static float rainBrightness = 1f;
    private static String skyboxName;

    /** Mixin (the sky renderer's state for the frame): the sun's and moon's angles (radians), the sky's and sunset's colours. */
    public static void sky(float sun, float moon, org.joml.Vector3fc sky, org.joml.Vector4fc sunset, float rain, String skybox) {
        if (Float.isFinite(sun)) sunAngle = sun;
        if (Float.isFinite(moon)) moonAngle = moon;
        if (sky != null) skyColour = new float[] {sky.x(), sky.y(), sky.z()};
        sunsetColour = sunset == null ? null : new float[] {sunset.x(), sunset.y(), sunset.z(), sunset.w()};
        rainBrightness = rain;
        skyboxName = skybox;
    }

    // ---- the look mask

    private static GpuTexture mask;
    private static GpuTextureView maskView;
    private static int tilesX, tilesY, maskGen, waterTiles, plantTiles;

    private static TextureAtlas maskAtlas;
    private static int maskAtlasW, maskAtlasH;
    private static boolean maskDirty;

    /**
     * Render thread: the block atlas has new contents (Animation's hook). The mask is made again from its sprites the
     * next frame the look or light glow is on (the review of package 14: with both off nothing is read or made).
     */
    public static void atlasUploaded(TextureAtlas atlas, int width, int height) {
        if (!TextureAtlas.LOCATION_BLOCKS.equals(atlas.location())) return;
        maskAtlas = atlas;
        maskAtlasW = width;
        maskAtlasH = height;
        maskDirty = true;
        closeMask();
        mask = null;
        maskView = null;
    }

    private static void buildMask() {
        maskDirty = false;
        TextureAtlas atlas = maskAtlas;
        int width = maskAtlasW, height = maskAtlasH;
        if (atlas == null) return;
        try {
            Map<?, ?> sprites = spriteMap(atlas);
            if (sprites == null) throw new IllegalStateException("the block atlas holds no sprite map Quicksilver can read");
            int tx = Math.max(1, width / 16), ty = Math.max(1, height / 16);
            ByteBuffer data = MemoryUtil.memCalloc(tx * ty * 4);
            int water = 0, plants = 0;
            // reading a sprite's UVs here is not a use outside terrain (package 14's first run: the water, kelp and
            // seagrass sprites counted as used elsewhere from then on, so their animations were always drawn)
            com.meakaandre.quicksilver.animation.Animation.notAUseEnter();
            try {
                for (Object o : sprites.values()) {
                    if (!(o instanceof TextureAtlasSprite sp)) continue;
                    int cls = classify(sp.contents().name().getPath());
                    if (cls == NONE) continue;
                    int x0 = (int) Math.floor(sp.getU0() * tx + 1e-4), x1 = (int) Math.ceil(sp.getU1() * tx - 1e-4);
                    int y0 = (int) Math.floor(sp.getV0() * ty + 1e-4), y1 = (int) Math.ceil(sp.getV1() * ty - 1e-4);
                    for (int y = Math.max(0, y0); y < Math.min(ty, y1); y++) {
                        for (int x = Math.max(0, x0); x < Math.min(tx, x1); x++) data.put((y * tx + x) * 4, (byte) cls);
                    }
                    if (cls == WATER) water++;
                    else plants++;
                }
                closeMask();
                GpuDevice device = RenderSystem.getDevice();
                mask = device.createTexture(() -> "Quicksilver shader look mask", GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING,
                    GpuFormat.RGBA8_UNORM, tx, ty, 1, 1);
                maskView = device.createTextureView(mask);
                device.createCommandEncoder().writeToTexture(mask, data, 0, 0, 0, 0, tx, ty);
            } finally {
                com.meakaandre.quicksilver.animation.Animation.notAUseExit();
                MemoryUtil.memFree(data);
            }
            tilesX = tx;
            tilesY = ty;
            waterTiles = water;
            plantTiles = plants;
            maskGen++;
            QuicksilverClient.LOG.info("Quicksilver shader look: mask {}x{} tiles, {} water sprites, {} plant sprites", tx, ty, water, plants);
        } catch (Throwable t) {
            fail("reading the block atlas", t);
        }
    }

    private static java.lang.reflect.Field spriteField;

    /** The atlas's sprites by name (its own map, found by type once: a field holding a map of sprites). */
    private static Map<?, ?> spriteMap(TextureAtlas atlas) throws IllegalAccessException {
        if (spriteField == null) {
            for (Class<?> c = atlas.getClass(); c != null && spriteField == null; c = c.getSuperclass()) {
                for (java.lang.reflect.Field f : c.getDeclaredFields()) {
                    if (!Map.class.isAssignableFrom(f.getType()) || java.lang.reflect.Modifier.isStatic(f.getModifiers())) continue;
                    f.setAccessible(true);
                    Object v = f.get(atlas);
                    if (v instanceof Map<?, ?> m && !m.isEmpty() && m.values().iterator().next() instanceof TextureAtlasSprite) {
                        spriteField = f;
                        break;
                    }
                }
            }
            if (spriteField == null) return null;
        }
        return (Map<?, ?>) spriteField.get(atlas);
    }

    /** A sprite's class from its name (vanilla's block textures; a mod's own plants and water stay still). */
    static int classify(String path) {
        String p = path.startsWith("block/") ? path.substring(6) : path;
        if (p.equals("water_still") || p.equals("water_flow") || p.equals("water_overlay")) return WATER;
        if (p.endsWith("_leaves") || p.equals("azalea_leaves") || p.equals("flowering_azalea_leaves")) return LEAVES;
        if (p.equals("vine") || p.endsWith("_vines") || p.endsWith("_vines_plant") || p.equals("cave_vines_lit") || p.equals("cave_vines_plant_lit")
            || p.equals("hanging_roots") || p.equals("pale_hanging_moss") || p.equals("pale_hanging_moss_tip")) return HANGING;
        if (p.equals("sugar_cane") || p.startsWith("kelp") || p.startsWith("bamboo_stalk")) return FIELD;
        if (p.endsWith("_top") && (p.startsWith("tall_grass") || p.startsWith("large_fern") || p.startsWith("sunflower") || p.startsWith("lilac")
            || p.startsWith("rose_bush") || p.startsWith("peony") || p.startsWith("tall_seagrass") || p.startsWith("tall_dry_grass"))) return TALL_TOP;
        if (p.equals("short_grass") || p.equals("grass") || p.equals("fern") || p.equals("dead_bush") || p.equals("short_dry_grass")
            || p.equals("tall_dry_grass") || p.equals("bush") || p.equals("firefly_bush") || p.equals("seagrass")
            || p.endsWith("_bottom") && (p.startsWith("tall_grass") || p.startsWith("large_fern") || p.startsWith("sunflower") || p.startsWith("lilac")
                || p.startsWith("rose_bush") || p.startsWith("peony") || p.startsWith("tall_seagrass"))
            || p.startsWith("wheat_stage") || p.startsWith("carrots_stage") || p.startsWith("potatoes_stage") || p.startsWith("beetroots_stage")
            || p.endsWith("_sapling") || p.equals("dandelion") || p.equals("poppy") || p.equals("blue_orchid") || p.equals("allium")
            || p.equals("azure_bluet") || p.endsWith("_tulip") || p.equals("oxeye_daisy") || p.equals("cornflower") || p.equals("lily_of_the_valley")
            || p.equals("wither_rose") || p.equals("torchflower") || p.startsWith("torchflower_crop") || p.equals("sweet_berry_bush_stage0")
            || p.startsWith("sweet_berry_bush") || p.equals("crimson_roots") || p.equals("warped_roots") || p.equals("nether_sprouts")
            || p.equals("open_eyeblossom") || p.equals("closed_eyeblossom") || p.startsWith("pitcher_crop")) return GROUND_PLANT;
        return NONE;
    }

    private static void closeMask() {
        if (maskView != null) maskView.close();
        if (mask != null) mask.close();
        mask = null;
        maskView = null;
    }

    public static GpuTextureView maskView() {
        return maskView;
    }

    // ---- the uniform block

    /** std140: mat4, nine vec4, then the inverse mat4 (see qs_look_water.vsh). */
    public static final int UBO_BYTES = 64 + 9 * 16 + 64;
    private static GpuBuffer ubo;
    private static ByteBuffer scratch;
    private static boolean uboFresh;
    private static boolean zeroToOne, reversed, conventionKnown;
    private static float[] shadowLight = {0f, 1f, 0f};
    private static float shadowStrength;
    private static double frameCamX, frameCamY, frameCamZ;
    private static int screenW, screenH;

    /** The look's block this frame, or null (look off, or not written yet). */
    public static GpuBuffer ubo() {
        return uboFresh ? ubo : null;
    }

    /**
     * Once a frame, before the terrain draws (the terrain module's prepare): writes the look's block. Waving plants read it
     * in the terrain pass, the water and the other passes after the world.
     */
    public static void prepareFrame(GpuDevice device, double camX, double camY, double camZ, float partialTick) {
        uboFresh = false;
        if ((level() > 0 || LightGlow.on()) && maskDirty) buildMask();
        // the block is shared with light glow (in the Lighting section, without the look too)
        if ((level() == 0 && !LightGlow.on()) || maskView == null || !viewSeen || !projSeen) return;
        try {
            Minecraft mc = Minecraft.getInstance();
            var level = mc.level;
            if (level == null) return;
            if (!conventionKnown) {
                reversed = String.valueOf(DepthStencilState.DEFAULT.depthTest()).toUpperCase(Locale.ROOT).contains("GREATER");
                zeroToOne = device.getDeviceInfo().isZZeroToOne();
                conventionKnown = true;
            }
            if (ubo == null) ubo = device.createBuffer(() -> "Quicksilver shader look", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UBO_BYTES);
            if (scratch == null) scratch = MemoryUtil.memAlloc(UBO_BYTES);
            ByteBuffer b = scratch;
            Matrix4f vp = new Matrix4f(PROJ).mul(VIEW);
            vp.get(0, b);
            int bx = (int) Math.floor(camX), by = (int) Math.floor(camY), bz = (int) Math.floor(camZ);
            b.putInt(64, bx).putInt(68, by).putInt(72, bz).putInt(76, Speed.CI_SHADER_DEBUG.on() ? 1 : 0);
            double ticks = Speed.CI_SHADER_STILL.on() ? 0.0 : (level.getGameTime() % 240000L) + partialTick;
            b.putFloat(80, (float) (bx - camX)).putFloat(84, (float) (by - camY)).putFloat(88, (float) (bz - camZ)).putFloat(92, (float) ticks);
            // a sky with a sun and moon: the dimension's own (the overworld's; not the nether's or the End's)
            boolean skyDim = level.dimensionType().hasSkyLight() && (skyboxName == null || skyboxName.toUpperCase(Locale.ROOT).contains("OVERWORLD"));
            float rain = level.getRainLevel(partialTick), thunder = level.getThunderLevel(partialTick);
            // the sun's direction as the game's sky draws it: rotated -90 degrees about y, then by its angle about x
            // (overhead at angle 0, setting in the west, -x, at a quarter turn); the moon likewise by its own angle
            float sx = (float) -Math.sin(sunAngle), sy = (float) Math.cos(sunAngle);
            float mx = (float) -Math.sin(moonAngle), my = (float) Math.cos(moonAngle);
            float sunUp = Math.max(0f, Math.min(1f, sy * 4f + 0.2f));
            float moonUp = Math.max(0f, Math.min(1f, my * 4f + 0.2f));
            float weather = 1.0f - 0.8f * Math.max(rain, thunder);
            b.putFloat(96, sx).putFloat(100, sy).putFloat(104, 0f).putFloat(108, skyDim ? sunUp * weather : 0f);
            // the shadows' light: the sun while it is up, else the moon (weaker)
            if (skyDim && sunUp > 0.05f) {
                shadowLight = new float[] {sx, sy, 0f};
                shadowStrength = 0.45f * sunUp * weather;
            } else if (skyDim && moonUp > 0.05f) {
                shadowLight = new float[] {mx, my, 0f};
                shadowStrength = 0.22f * moonUp * weather;
            } else {
                shadowStrength = 0f;
            }
            frameCamX = camX;
            frameCamY = camY;
            frameCamZ = camZ;
            float[] skyC = skyColour != null ? skyColour : PixelArt.skyColourNow();
            float[] fogC = com.meakaandre.quicksilver.speed.SpeedTerrain.fogColour();
            if (fogC == null) fogC = skyC;
            b.putFloat(112, skyC[0]).putFloat(116, skyC[1]).putFloat(120, skyC[2]).putFloat(124, rain);
            b.putFloat(128, fogC[0]).putFloat(132, fogC[1]).putFloat(136, fogC[2]).putFloat(140, thunder);
            float[] fog = com.meakaandre.quicksilver.speed.SpeedTerrain.fogForLook();
            b.putFloat(144, fog != null ? fog[0] : 1e6f).putFloat(148, fog != null ? fog[1] : 2e6f).putFloat(152, tilesX).putFloat(156, tilesY);
            boolean under = mc.player != null && mc.player.isEyeInFluid(net.minecraft.tags.FluidTags.WATER);
            b.putFloat(160, level()).putFloat(164, water() ? 1f : 0f).putFloat(168, plants() ? 1f : 0f).putFloat(172, under ? 1f : 0f);
            b.putFloat(176, mx).putFloat(180, my).putFloat(184, 0f).putFloat(188, skyDim ? moonUp * weather * 0.6f : 0f);
            RenderTarget main = mc.gameRenderer.mainRenderTarget();
            screenW = main.width;
            screenH = main.height;
            b.putFloat(192, skyDim ? 1f : 0f).putFloat(196, screenW).putFloat(200, screenH).putFloat(204, reflections() ? 1f : 0f);
            // the inverse, once here rather than per pixel (the screen passes turn depth back into positions)
            new Matrix4f(vp).invert().get(208, b);
            b.position(0).limit(UBO_BYTES);
            device.createCommandEncoder().writeToBuffer(ubo.slice(), b);
            uboFresh = true;
            if (level() == 0) return;
            String log = "level " + (level() == 1 ? "fast" : "fancy") + ", water " + water() + ", plants " + plants() + ", sky " + sky()
                + (level() > 1 ? ", shadows " + shadows() + ", reflections " + reflections() + ", rays " + rays() : "");
            if (!log.equals(lastLog)) {
                lastLog = log;
                QuicksilverClient.LOG.info("Quicksilver shader look: on, {}", log);
            }
            frames++;
        } catch (Throwable t) {
            fail("preparing the frame", t);
        }
    }

    // ---- after the world: the water, then the screen passes

    private static RenderPipeline[] waterPipes;
    private static GpuFormat pipesFormat;
    private static long frames, waterFrames, windowFrames, windowNanos;

    private static synchronized void buildPipelines(GpuFormat colour) {
        if (waterPipes != null && colour == pipesFormat) return;
        waterPipes = new RenderPipeline[4];
        for (int plain = 0; plain < 2; plain++) {
            for (int refl = 0; refl < 2; refl++) {
                RenderPipeline.Builder b = RenderPipeline.builder()
                    .withLocation(net.minecraft.resources.Identifier.fromNamespaceAndPath("quicksilver", "pipeline/qs_look_water" + (plain == 1 ? "_plain" : "_instanced") + (refl == 1 ? "_reflect" : "")))
                    .withVertexShader(net.minecraft.resources.Identifier.fromNamespaceAndPath("quicksilver", "core/qs_look_water"))
                    .withFragmentShader(net.minecraft.resources.Identifier.fromNamespaceAndPath("quicksilver", "core/qs_look_water"))
                    .withBindGroupLayout(LOOK)
                    .withBindGroupLayout(net.minecraft.client.renderer.BindGroupLayouts.SAMPLER1)
                    .withVertexBinding(0, com.meakaandre.quicksilver.terrain.TerrainHooks.compactFormat())
                    .withPrimitiveTopology(com.mojang.renderpearl.api.pipeline.PrimitiveTopology.QUADS)
                    // without reflections the frame's depth tests the overlay before its shader runs (hidden water costs
                    // nothing); reflections read the depth, so there the test is by hand in the shader
                    .withDepthStencilState(refl == 1 ? Optional.empty() : Optional.of(new DepthStencilState(
                        reversed ? com.mojang.renderpearl.api.pipeline.CompareOp.valueOf("GREATER_THAN_OR_EQUAL")
                            : com.mojang.renderpearl.api.pipeline.CompareOp.LESS_THAN_OR_EQUAL, false, 0.0f, 0.0f)))
                    .withColorTargetState(new com.mojang.renderpearl.api.pipeline.ColorTargetState(
                        Optional.of(com.mojang.renderpearl.api.pipeline.BlendFunction.TRANSLUCENT), colour,
                        com.mojang.renderpearl.api.pipeline.ColorTargetState.DEFAULT.writeMask()));
                if (plain == 1) {
                    b.withShaderDefine("QUICKSILVER_PLAIN").withBindGroupLayout(com.meakaandre.quicksilver.terrain.TerrainHooks.regionLayout());
                } else {
                    b.withVertexBinding(1, com.mojang.blaze3d.vertex.DefaultVertexFormat.CHUNK_DATA_INSTANCED);
                }
                if (refl == 1) b.withShaderDefine("QS_REFLECT").withBindGroupLayout(net.minecraft.client.renderer.BindGroupLayouts.SAMPLER0)
                    .withBindGroupLayout(net.minecraft.client.renderer.BindGroupLayouts.SAMPLER2);
                else b.withShaderDefine("QS_DEPTH_TESTED");
                if (reversed) b.withShaderDefine("QS_REVERSED_DEPTH");
                if (zeroToOne) b.withShaderDefine("QS_ZERO_TO_ONE");
                waterPipes[plain * 2 + refl] = b.build();
            }
        }
        pipesFormat = colour;
    }

    /** The look's uniform block's layout (bound by name). */
    public static final BindGroupLayout LOOK = BindGroupLayout.builder().withUniform("QsLook", UniformType.UNIFORM_BUFFER).build();

    private static CompiledRenderPipeline compiled(RenderPipeline p) {
        CompiledRenderPipeline c = RenderSystem.getCompiledPipelineNullable(p);
        if (c == null) throw new IllegalStateException("pipeline " + p.getLocation() + " did not compile");
        return c;
    }

    /** Fancy's reflections: the frame's picture copied before the water pass (it reads it while drawing over it). */
    private static GpuTexture copy;
    private static GpuTextureView copyView;
    private static int copyW, copyH;

    /**
     * Mixin, the level renderer's render, at its end (before pixel art's passes, so pixel art runs over the look): the
     * water's colour over the frame, then the screen passes.
     */
    /** Whether the look failed this session (light glow stays off with it). */
    public static boolean isBroken() {
        return broken;
    }

    public static void afterLevel() {
        // the review of package 14: the shadow map and the frame copy are let go when their effect is off
        if (!shadows()) ShadowMap.release();
        if (!reflections() && copy != null) {
            copyView.close();
            copy.close();
            copyView = null;
            copy = null;
        }
        if ((level() == 0 && !LightGlow.on()) || ubo() == null) return;
        long t0 = System.nanoTime();
        try {
            Minecraft mc = Minecraft.getInstance();
            RenderTarget main = mc.gameRenderer.mainRenderTarget();
            GpuDevice device = RenderSystem.getDevice();
            CommandEncoder enc = device.createCommandEncoder();
            GpuFormat colour = ((com.meakaandre.quicksilver.mixin.look.RenderTargetAccessor) main).quicksilver$colorFormat();
            if (!conventionKnown) return;
            buildPipelines(colour);
            var nearest = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            // Fancy: the shadows first (the water and its reflections over them)
            // main fix (2026-12-01): each pass a stage of the speed bench's profile (Fancy's cost by pass)
            if (shadows()) {
                com.meakaandre.quicksilver.bench.StageProfile.push("look.shadows");
                ShadowMap.draw(device, enc, main, colour, ubo, reversed, zeroToOne, shadowLight, shadowStrength, frameCamX, frameCamY, frameCamZ);
                com.meakaandre.quicksilver.bench.StageProfile.pop("look.shadows");
            }
            if (water() && waterPipes != null) {
                boolean refl = reflections();
                int r = refl ? 1 : 0;
                // compiled before the pass opens (no pipeline may compile inside a pass)
                CompiledRenderPipeline plainPipe = compiled(waterPipes[2 + r]), instancedPipe = compiled(waterPipes[r]);
                if (refl) {
                    com.meakaandre.quicksilver.bench.StageProfile.push("look.frame-copy");
                    copyFrame(device, enc, main, colour);
                    com.meakaandre.quicksilver.bench.StageProfile.pop("look.frame-copy");
                }
                com.meakaandre.quicksilver.bench.StageProfile.push("look.water");
                try (RenderPass pass = enc.createRenderPass(() -> "Quicksilver shader look: water", main.getColorTextureView(), Optional.empty(),
                    refl ? null : main.getDepthTextureView(), OptionalDouble.empty())) {
                    pass.setUniform("QsLook", ubo);
                    pass.setUniform("Sampler1", maskView, nearest);
                    if (refl) pass.setUniform("Sampler2", main.getDepthTextureView(), nearest);
                    if (refl) pass.setUniform("Sampler0", copyView, nearest);
                    if (com.meakaandre.quicksilver.terrain.TerrainHooks.drawTranslucentAgain(pass, plainPipe, instancedPipe)) waterFrames++;
                }
                com.meakaandre.quicksilver.bench.StageProfile.pop("look.water");
            }
            com.meakaandre.quicksilver.bench.StageProfile.push("look.sky-rays");
            ScreenPasses.afterWater(device, enc, main, colour, ubo, reversed, zeroToOne);
            com.meakaandre.quicksilver.bench.StageProfile.pop("look.sky-rays");
            // light glow (the Lighting section's), over everything the look drew
            if (LightGlow.on()) {
                com.meakaandre.quicksilver.bench.StageProfile.push("look.glow");
                LightGlow.draw(device, enc, main, colour, ubo, reversed, zeroToOne);
                com.meakaandre.quicksilver.bench.StageProfile.pop("look.glow");
            }
            windowFrames++;
            windowNanos += System.nanoTime() - t0;
        } catch (Throwable t) {
            fail("drawing", t);
        }
    }

    /**
     * Main fix (2026-12-01): the frame is copied with the device's own texture copy (a memory copy; on the software
     * rasteriser CI's old-GPU profile uses, far cheaper than drawing it with a shader over the whole screen); where that
     * copy isn't allowed (the frame's texture not made for copying), the shader copy as before, for the session.
     */
    private static boolean copyByShader, copyLogged;

    private static void copyFrame(GpuDevice device, CommandEncoder enc, RenderTarget main, GpuFormat colour) {
        if (copy == null || copyW != main.width || copyH != main.height) {
            if (copyView != null) copyView.close();
            if (copy != null) copy.close();
            copy = device.createTexture(() -> "Quicksilver shader look: frame copy",
                GpuTexture.USAGE_RENDER_ATTACHMENT | GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_COPY_DST,
                colour, main.width, main.height, 1, 1);
            copyView = device.createTextureView(copy);
            copyW = main.width;
            copyH = main.height;
        }
        if (!copyByShader) {
            try {
                GpuTexture src = main.getColorTextureView().texture();
                if ((src.usage() & GpuTexture.USAGE_COPY_SRC) == 0) throw new IllegalStateException("the frame can't be copied (usage " + src.usage() + ")");
                enc.copyTextureToTexture(src, copy, 0, 0, 0, 0, 0, main.width, main.height);
                if (!copyLogged) {
                    copyLogged = true;
                    QuicksilverClient.LOG.info("Quicksilver shader look: the frame copy for reflections is a texture copy");
                }
                return;
            } catch (RuntimeException e) {
                copyByShader = true;
                QuicksilverClient.LOG.info("Quicksilver shader look: the frame copy is drawn with a shader ({})", e.toString());
            }
        }
        ScreenPasses.blit(enc, main.getColorTextureView(), copyView, colour);
    }

    // ---- bench

    public static void startWindow() {
        windowFrames = windowNanos = 0;
    }

    public static JsonObject json() {
        JsonObject o = new JsonObject();
        o.addProperty("state", broken ? "failed (off for the session)" : level() == 0 ? "off" : level() == 1 ? "fast" : "fancy");
        o.addProperty("water", water());
        o.addProperty("plants", plants());
        o.addProperty("sky", sky());
        o.addProperty("shadows", shadows());
        o.addProperty("reflections", reflections());
        o.addProperty("rays", rays());
        o.addProperty("maskTiles", tilesX + "x" + tilesY);
        o.addProperty("waterSprites", waterTiles);
        o.addProperty("plantSprites", plantTiles);
        o.addProperty("frames", frames);
        o.addProperty("waterFrames", waterFrames);
        o.addProperty("shadowFrames", ShadowMap.frames);
        o.addProperty("skyFrames", ScreenPasses.skyFrames);
        o.addProperty("rayFrames", ScreenPasses.rayFrames);
        o.addProperty("passesMsAvg", Math.round(windowNanos / 1e4 / Math.max(1, windowFrames)) / 100.0);
        o.addProperty("lightGlow", LightGlow.on());
        o.addProperty("glowLights", LightGlow.lastCount());
        o.addProperty("glowFrames", LightGlow.frames);
        return o;
    }

    public static String line(JsonObject o) {
        return o.get("state").getAsString() + ", water " + o.get("water") + ", plants " + o.get("plants") + ", sky " + o.get("sky") + ", shadows "
            + o.get("shadows") + ", reflections " + o.get("reflections") + ", rays " + o.get("rays") + ", mask " + o.get("maskTiles").getAsString()
            + " (" + o.get("waterSprites") + " water, " + o.get("plantSprites") + " plant sprites), frames " + o.get("frames") + ", water frames "
            + o.get("waterFrames") + ", shadow frames " + o.get("shadowFrames") + ", CPU ms in its passes avg " + o.get("passesMsAvg")
            + ", light glow " + o.get("lightGlow") + " (" + o.get("glowLights") + " lights)";
    }
}

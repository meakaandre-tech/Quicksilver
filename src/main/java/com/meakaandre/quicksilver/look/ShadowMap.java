package com.meakaandre.quicksilver.look;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFactor;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4d;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.lwjgl.system.MemoryUtil;

/**
 * Package 14: the shader look's sun and moon shadows (Fancy). Each frame solid and cutout terrain is drawn again from the
 * light (the sun, or the moon at night) into a square depth image around the camera ({@link #SIZE} texels over twice
 * the shadow distance), its grid kept still in the world (snapped to whole texels) so shadows don't crawl as the camera
 * moves; then one full-screen pass multiplies the picture by each pixel's shade, looked up at its texture-pixel centre
 * (blocky shadow edges). Terrain casts (the sections the camera draws this frame: what is behind the camera casts
 * nothing; see docs/progress.md, package 14's decisions); terrain, entities and block entities receive. Render thread.
 */
final class ShadowMap {
    private ShadowMap() {
    }

    /** The shadow map's size in texels, and how far shadows reach (blocks; set by the measured cost, docs/progress.md). */
    // 32 blocks (package 14's speed runs on the old-GPU profile: shadows at 64 blocks cost 27 to 30% of frame time, at 32
    // about 8% less of the frame); 1024 texels over the 64 blocks across, 16 a block, one shadow texel a texture pixel
    static final int SIZE = 1024;
    static final float DISTANCE = 32f;

    static final BindGroupLayout SHADOW = BindGroupLayout.builder().withUniform("QsShadow", UniformType.UNIFORM_BUFFER).build();
    static final int UBO_BYTES = 64 + 32;

    private static TextureTarget target;
    private static GpuBuffer ubo;
    private static ByteBuffer scratch;
    /** [0] solid, [1] cutout; plain and instanced. */
    private static RenderPipeline[] plain, instanced;
    private static RenderPipeline composite;
    private static boolean compositeReversed, compositeZeroToOne;
    static long frames;

    private static RenderPipeline mapPipe(boolean isPlain, boolean cutout) {
        RenderPipeline.Builder b = RenderPipeline.builder()
            .withLocation(Identifier.fromNamespaceAndPath("quicksilver", "pipeline/qs_look_shadow" + (isPlain ? "_plain" : "_instanced") + (cutout ? "_cutout" : "_solid")))
            .withVertexShader(Identifier.fromNamespaceAndPath("quicksilver", "core/qs_look_shadow"))
            .withFragmentShader(Identifier.fromNamespaceAndPath("quicksilver", "core/qs_look_shadow"))
            .withBindGroupLayout(ShaderLook.LOOK)
            .withBindGroupLayout(SHADOW)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
            .withVertexBinding(0, com.meakaandre.quicksilver.terrain.TerrainHooks.compactFormat())
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withCull(false)
            // its own depth test (a cleared 1.0 and less-or-equal, whatever the game's convention), with a slope bias
            .withDepthStencilState(Optional.of(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, true, 2.0f, 2.0f)))
            .withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.RGBA8_UNORM, ColorTargetState.WRITE_NONE));
        if (isPlain) b.withShaderDefine("QUICKSILVER_PLAIN").withBindGroupLayout(com.meakaandre.quicksilver.terrain.TerrainHooks.regionLayout());
        else b.withVertexBinding(1, com.mojang.blaze3d.vertex.DefaultVertexFormat.CHUNK_DATA_INSTANCED);
        if (cutout) b.withShaderDefine("QS_CUTOUT").withBindGroupLayout(BindGroupLayouts.SAMPLER0);
        return b.build();
    }

    private static synchronized void build(GpuFormat colour, boolean reversed, boolean zeroToOne) {
        if (plain == null) {
            plain = new RenderPipeline[] {mapPipe(true, false), mapPipe(true, true)};
            instanced = new RenderPipeline[] {mapPipe(false, false), mapPipe(false, true)};
        }
        if (composite == null || compositeReversed != reversed || compositeZeroToOne != zeroToOne || compositeFormat != colour) {
            RenderPipeline.Builder b = RenderPipeline.builder()
                .withLocation(Identifier.fromNamespaceAndPath("quicksilver", "pipeline/qs_look_shadows"))
                .withVertexShader(Identifier.fromNamespaceAndPath("quicksilver", "core/qs_fullscreen"))
                .withFragmentShader(Identifier.fromNamespaceAndPath("quicksilver", "core/qs_look_shadows"))
                .withBindGroupLayout(ShaderLook.LOOK)
                .withBindGroupLayout(SHADOW)
                .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                .withBindGroupLayout(BindGroupLayouts.SAMPLER2)
                .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
                .withDepthStencilState(Optional.empty())
                // multiplied into the picture: colour x shade
                .withColorTargetState(new ColorTargetState(Optional.of(new BlendFunction(BlendFactor.DST_COLOR, BlendFactor.ZERO)), colour,
                    ColorTargetState.WRITE_COLOR));
            if (reversed) b.withShaderDefine("QS_REVERSED_DEPTH");
            if (zeroToOne) b.withShaderDefine("QS_ZERO_TO_ONE");
            composite = b.build();
            compositeReversed = reversed;
            compositeZeroToOne = zeroToOne;
            compositeFormat = colour;
        }
    }

    private static GpuFormat compositeFormat;

    private static CompiledRenderPipeline compiled(RenderPipeline p) {
        CompiledRenderPipeline c = RenderSystem.getCompiledPipelineNullable(p);
        if (c == null) throw new IllegalStateException("pipeline " + p.getLocation() + " did not compile");
        return c;
    }

    /**
     * The frame's shadows: the map, then the shade over the picture. {@code sun}: toward the light (world), {@code
     * strength}: how dark a full shadow is (0: none), the camera's world position.
     */
    /** Lets go of the shadow map (its effect is off). */
    static void release() {
        if (target != null) {
            target.destroyBuffers();
            target = null;
        }
    }

    static void draw(GpuDevice device, CommandEncoder enc, RenderTarget main, GpuFormat colour, GpuBuffer look, boolean reversed, boolean zeroToOne,
                     float[] light, float strength, double camX, double camY, double camZ) {
        if (strength <= 0f) return;
        build(colour, reversed, zeroToOne);
        CompiledRenderPipeline[] p = {compiled(plain[0]), compiled(plain[1])};
        CompiledRenderPipeline[] q = {compiled(instanced[0]), compiled(instanced[1])};
        CompiledRenderPipeline c = compiled(composite);
        if (target == null) {
            target = new TextureTarget("Quicksilver shadow map", SIZE, SIZE, GpuFormat.RGBA8_UNORM, GpuFormat.D32_FLOAT);
        }
        writeUbo(device, light, strength, camX, camY, camZ, zeroToOne);
        var nearest = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        var atlas = Minecraft.getInstance().getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS).getTextureView();
        try (RenderPass pass = enc.createRenderPass(() -> "Quicksilver shader look: shadow map", target.getColorTextureView(), Optional.empty(),
            target.getDepthTextureView(), OptionalDouble.of(1.0))) {
            pass.setUniform("QsLook", look);
            pass.setUniform("QsShadow", ubo);
            pass.setUniform("Sampler1", ShaderLook.maskView(), nearest);
            pass.setUniform("Sampler0", atlas, nearest);
            com.meakaandre.quicksilver.terrain.TerrainHooks.drawSolidAgain(pass, p, q);
        }
        try (RenderPass pass = enc.createRenderPass(() -> "Quicksilver shader look: shadows", main.getColorTextureView(), Optional.empty(), null, OptionalDouble.empty())) {
            pass.setPipeline(c);
            pass.setUniform("QsLook", look);
            pass.setUniform("QsShadow", ubo);
            pass.setUniform("Sampler0", target.getDepthTextureView(), nearest);
            pass.setUniform("Sampler2", main.getDepthTextureView(), nearest);
            pass.draw(6, 1, 0, 0);
        }
        frames++;
    }

    private static void writeUbo(GpuDevice device, float[] light, float strength, double camX, double camY, double camZ, boolean zeroToOne) {
        if (ubo == null) ubo = device.createBuffer(() -> "Quicksilver shadows", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UBO_BYTES);
        if (scratch == null) scratch = MemoryUtil.memAlloc(UBO_BYTES);
        double lx = light[0], ly = light[1], lz = light[2];
        double len = Math.sqrt(lx * lx + ly * ly + lz * lz);
        lx /= len;
        ly /= len;
        lz /= len;
        float range = com.meakaandre.quicksilver.speed.Speed.CI_SHADOW_DISTANCE.on() ? com.meakaandre.quicksilver.speed.Speed.CI_SHADOW_DISTANCE.value() : DISTANCE;
        // the light's view: looking back along the light, z up the world (the sun moves in the x-y plane)
        Matrix4d view = new Matrix4d().lookAt(lx * range * 2, ly * range * 2, lz * range * 2, 0, 0, 0, 0, 0, 1);
        // the grid kept still in the world: the camera's place in the light's view rounded to whole texels
        double texel = 2.0 * range / SIZE;
        Vector3d cam = new Vector3d(camX, camY, camZ);
        Matrix4d rot = new Matrix4d(view).setTranslation(0, 0, 0);
        Vector3d c = rot.transformPosition(new Vector3d(cam));
        // (the light-space point is R.world - c + s: s must be c less whole texels; the review of package 14 found the sign
        // the other way round, which moved the grid with the camera)
        double sx = c.x - Math.floor(c.x / texel) * texel, sy = c.y - Math.floor(c.y / texel) * texel;
        Matrix4d snap = new Matrix4d().translation(sx, sy, 0);
        Matrix4d ortho = new Matrix4d().setOrthoSymmetric(2 * range, 2 * range, 0.1, range * 4, zeroToOne);
        Matrix4f m = new Matrix4f(new Matrix4d(ortho).mul(snap).mul(view));
        ByteBuffer b = scratch;
        m.get(0, b);
        b.putFloat(64, range).putFloat(68, SIZE).putFloat(72, (float) texel).putFloat(76, strength);
        b.putFloat(80, (float) lx).putFloat(84, (float) ly).putFloat(88, (float) lz).putFloat(92, 0f);
        b.position(0).limit(UBO_BYTES);
        device.createCommandEncoder().writeToBuffer(ubo.slice(), b);
    }
}

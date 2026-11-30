package com.meakaandre.quicksilver.look;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.resources.Identifier;

/**
 * Package 14: the shader look's full-screen passes after the world and the water: the sky (Fast), god rays (Fancy), and
 * the frame copy the water's reflections read. Each is one triangle over the target (qs_fullscreen.vsh), blended over
 * the picture, reading the frame's depth (to know the sky's pixels). Render thread.
 */
final class ScreenPasses {
    private ScreenPasses() {
    }

    private static final Identifier FULLSCREEN = Identifier.fromNamespaceAndPath("quicksilver", "core/qs_fullscreen");
    private static final Map<String, RenderPipeline> PIPES = new HashMap<>();

    private static RenderPipeline pipe(String name, GpuFormat colour, boolean blend, boolean reversed, boolean look, boolean depth) {
        String key = name + "/" + colour + "/" + blend + "/" + reversed;
        return PIPES.computeIfAbsent(key, k -> {
            RenderPipeline.Builder b = RenderPipeline.builder()
                .withLocation(Identifier.fromNamespaceAndPath("quicksilver", "pipeline/" + name))
                .withVertexShader(FULLSCREEN)
                .withFragmentShader(Identifier.fromNamespaceAndPath("quicksilver", "core/" + name))
                .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
                .withDepthStencilState(Optional.empty())
                .withColorTargetState(new ColorTargetState(blend ? Optional.of(BlendFunction.TRANSLUCENT) : Optional.empty(), colour,
                    ColorTargetState.DEFAULT.writeMask()));
            if (look) b.withBindGroupLayout(ShaderLook.LOOK);
            if (depth) b.withBindGroupLayout(BindGroupLayouts.SAMPLER2);
            else b.withBindGroupLayout(BindGroupLayouts.SAMPLER0);
            if (reversed) b.withShaderDefine("QS_REVERSED_DEPTH");
            return b.build();
        });
    }

    private static final Map<String, Optional<RenderPipeline>> TESTED = new HashMap<>();

    /** The sky's pipeline on the far plane with a depth test (none where the backend's compare can't be named). */
    private static RenderPipeline skyTested(GpuFormat colour, boolean reversed, boolean zeroToOne) {
        String key = colour + "/" + reversed + "/" + zeroToOne;
        return TESTED.computeIfAbsent(key, k -> {
            com.mojang.renderpearl.api.pipeline.CompareOp op;
            try {
                op = reversed ? com.mojang.renderpearl.api.pipeline.CompareOp.valueOf("GREATER_THAN_OR_EQUAL")
                    : com.mojang.renderpearl.api.pipeline.CompareOp.LESS_THAN_OR_EQUAL;
            } catch (IllegalArgumentException e) {
                return Optional.empty();
            }
            RenderPipeline.Builder b = RenderPipeline.builder()
                .withLocation(Identifier.fromNamespaceAndPath("quicksilver", "pipeline/qs_look_sky_tested"))
                .withVertexShader(FULLSCREEN)
                .withFragmentShader(Identifier.fromNamespaceAndPath("quicksilver", "core/qs_look_sky"))
                .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
                .withDepthStencilState(Optional.of(new com.mojang.renderpearl.api.pipeline.DepthStencilState(op, false, 0.0f, 0.0f)))
                .withColorTargetState(new ColorTargetState(Optional.of(BlendFunction.TRANSLUCENT), colour, ColorTargetState.DEFAULT.writeMask()))
                .withBindGroupLayout(ShaderLook.LOOK)
                .withShaderDefine("QS_AT_FAR")
                .withShaderDefine("QS_DEPTH_TESTED");
            if (reversed) b.withShaderDefine("QS_REVERSED_DEPTH");
            if (zeroToOne) b.withShaderDefine("QS_ZERO_TO_ONE");
            return Optional.of(b.build());
        }).orElse(null);
    }

    private static CompiledRenderPipeline compiled(RenderPipeline p) {
        CompiledRenderPipeline c = RenderSystem.getCompiledPipelineNullable(p);
        if (c == null) throw new IllegalStateException("pipeline " + p.getLocation() + " did not compile");
        return c;
    }

    /** A same-size copy of a picture (the water's reflections read the copy while drawing over the frame). */
    static void blit(CommandEncoder enc, GpuTextureView from, GpuTextureView to, GpuFormat colour) {
        var nearest = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        // compiled before the pass opens (no pipeline may compile inside a pass)
        CompiledRenderPipeline p = compiled(pipe("qs_look_copy", colour, false, false, false, false));
        try (RenderPass pass = enc.createRenderPass(() -> "Quicksilver shader look: frame copy", to, Optional.empty(), null, OptionalDouble.empty())) {
            pass.setPipeline(p);
            pass.setUniform("Sampler0", from, nearest);
            pass.draw(6, 1, 0, 0);
        }
    }

    static long skyFrames, rayFrames;

    /** After the water: the sky's banded glow (Fancy; Fast's sky is the game's own in richer colours), then god rays (each only while on). */
    static void afterWater(GpuDevice device, CommandEncoder enc, RenderTarget main, GpuFormat colour, GpuBuffer ubo, boolean reversed, boolean zeroToOne) {
        var nearest = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        if (ShaderLook.sky() && ShaderLook.level() > 1 && skyTested(colour, reversed, zeroToOne) != null) {
            // the depth-tested sky (only the sky's pixels shaded; package 14's first speed run: the sky over the whole
            // screen cost 10% on the old-GPU profile)
            CompiledRenderPipeline p = compiled(skyTested(colour, reversed, zeroToOne));
            try (RenderPass pass = enc.createRenderPass(() -> "Quicksilver shader look: sky", main.getColorTextureView(), Optional.empty(),
                main.getDepthTextureView(), OptionalDouble.empty())) {
                pass.setPipeline(p);
                pass.setUniform("QsLook", ubo);
                pass.draw(6, 1, 0, 0);
            }
            skyFrames++;
        } else if (ShaderLook.sky() && ShaderLook.level() > 1) {
            CompiledRenderPipeline p = compiled(pipe("qs_look_sky", colour, true, reversed, true, true));
            try (RenderPass pass = enc.createRenderPass(() -> "Quicksilver shader look: sky", main.getColorTextureView(), Optional.empty(), null, OptionalDouble.empty())) {
                pass.setPipeline(p);
                pass.setUniform("QsLook", ubo);
                pass.setUniform("Sampler2", main.getDepthTextureView(), nearest);
                pass.draw(6, 1, 0, 0);
            }
            skyFrames++;
        }
        if (ShaderLook.rays()) {
            CompiledRenderPipeline p = compiled(pipe("qs_look_rays", colour, true, reversed, true, true));
            try (RenderPass pass = enc.createRenderPass(() -> "Quicksilver shader look: god rays", main.getColorTextureView(), Optional.empty(), null, OptionalDouble.empty())) {
                pass.setPipeline(p);
                pass.setUniform("QsLook", ubo);
                pass.setUniform("Sampler2", main.getDepthTextureView(), nearest);
                pass.draw(6, 1, 0, 0);
            }
            rayFrames++;
        }
    }
}

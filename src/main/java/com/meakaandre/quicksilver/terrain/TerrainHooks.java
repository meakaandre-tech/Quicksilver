package com.meakaandre.quicksilver.terrain;

import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.vertex.VertexFormat;

/** Package 14: what the shader look ({@code look/ShaderLook}) needs of the terrain module, in one place. */
public final class TerrainHooks {
    private TerrainHooks() {
    }

    /** Quicksilver's 16-byte terrain vertex. */
    public static VertexFormat compactFormat() {
        return CompactVertex.FORMAT;
    }

    /** The plain path's per-region uniform block. */
    public static BindGroupLayout regionLayout() {
        return TerrainPipelines.REGION;
    }

    /** This frame's solid and cutout section layers drawn once more with the look's shadow pipelines ([0] solid, [1] cutout). */
    public static boolean drawSolidAgain(RenderPass pass, CompiledRenderPipeline[] plain, CompiledRenderPipeline[] instanced) {
        return TerrainRenderer.drawSolidAgain(pass, plain, instanced);
    }

    /** This frame's translucent section layers drawn once more with the look's water pipeline. */
    public static boolean drawTranslucentAgain(RenderPass pass, CompiledRenderPipeline plain, CompiledRenderPipeline instanced) {
        return TerrainRenderer.drawTranslucentAgain(pass, plain, instanced);
    }
}

#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver terrain, vertex stage. Feeds the game's own terrain fragment stage, so what it hands over (locations
// 0-4 below) and the uniform blocks both stages share are fixed by that stage. It reads Quicksilver's 16-byte vertex
// (positions and UVs on its grid; off-grid ones were rounded to it when the vertex was made). From the stored values,
// every value handed on must be bit-identical to what the game computes for the same inputs: the fog distances and the lightmap
// lookup are the game's own functions (its include files, used by reference), and the remaining operations keep the
// game's operand order where floating point would otherwise round differently ("order" below). Quicksilver's own code
// is only what its data needs: decoding the 16-byte vertex and finding the section's position.

#include <minecraft:fog.glsl>
#include <minecraft:globals.glsl>
#include <minecraft:projection.glsl>
#include <minecraft:sample_lightmap.glsl>
#include <minecraft:terrainglobals.glsl>

// the game's Improved Transparency stages that only need coverage (OIT_ALPHA_ONLY) have no lightmap bound
#ifndef OIT_ALPHA_ONLY
uniform sampler2D Sampler2;
#endif

layout(location = 0) in uvec4 QsCell;
layout(location = 1) in vec4 QsTint;
layout(location = 2) in uvec2 QsTexel;

#ifdef QUICKSILVER_PLAIN
layout(std140) uniform QsRegion {
    ivec4 qsRegionCorner;
    vec4 qsFade[64];
};
#else
// per-section data from the instance stream (binding 1), whose locations follow the vertex's own attributes
layout(location = 3) in ivec3 ChunkPosition;
layout(location = 4) in float ChunkVisibility;
#endif

#if defined(QUICKSILVER_DYNLIGHTS) && !defined(OIT_ALPHA_ONLY)
// package 13: dynamic lights (only in the lit pipelines, drawn while the setting is on and a light is near). The box
// (camera-relative) where any light reaches, the light count in its first w, then each light: camera-relative position
// and level. A light of level L gives L - d at distance d, as block light falls off by one a block.
layout(std140) uniform QsLights {
    vec4 qsLightBoxMin;
    vec4 qsLightBoxMax;
    vec4 qsLight[32];
};

// the brightest dynamic light at a camera-relative point, in the vertex's block-light units (16 a level, 0-240)
int qsDynamicLight(vec3 p) {
    int n = int(qsLightBoxMin.w);
    if (n == 0 || any(lessThan(p, qsLightBoxMin.xyz)) || any(greaterThan(p, qsLightBoxMax.xyz))) return 0;
    float best = 0.0;
    for (int i = 0; i < n; i++) {
        vec4 l = qsLight[i];
        best = max(best, l.w - distance(p, l.xyz));
    }
    return int(min(best, 15.0) * 16.0);
}
#endif

#ifdef QUICKSILVER_LOOK
// package 14: the shader look's waving plants (only in the look's pipelines, drawn while it is on). The look's block
// (see qs_look_water.vsh) and its mask: one texel per 16-pixel atlas tile, the tile's sprite's class (1 a plant on the
// ground, 2 leaves, 3 hanging, 4 the top half of a tall plant, 6 a stalk; 0 still). While the look is on every quad's
// UVs sit a step inside its own sprite (CompactVertex.nudgeUvs), so a corner's tile is its sprite's.
layout(std140) uniform QsLook {
    mat4 qsViewProj;
    ivec4 qsCamBlock;
    vec4 qsCamFrac;
    vec4 qsSun;
    vec4 qsSky;
    vec4 qsFogColor;
    vec4 qsFog;
    vec4 qsLevels;
    vec4 qsMoon;
    vec4 qsScreen;
    // the inverse of qsViewProj (clip space to camera-relative eye positions)
    mat4 qsInvViewProj;
};
uniform sampler2D Sampler1;

// the sway of a corner, horizontal, in whole texture pixels (1/16 block): pixel steps in time and in place. Plants on the
// ground move at the top only (their bottom stays on the ground), a tall plant's top half more, along one wave per block;
// leaves, stalks and vines along a wave of the corner's own position, so corners leaf blocks share move together (no gap
// opens between them)
vec3 qsSway(ivec3 pix, vec2 texel) {
    if (qsLevels.z < 0.5) return vec3(0.0);
    vec2 f = texel * qsFog.zw;
    ivec2 t = clamp(ivec2(floor(f)), ivec2(0), ivec2(qsFog.zw) - 1);
    int cls = int(texelFetch(Sampler1, t, 0).r * 255.0 + 0.5);
    if (cls == 0 || cls == 5) return vec3(0.0);
    // 0 at the sprite's top edge, 1 at its bottom (a 16-pixel sprite fills its tile)
    float lv = fract(f.y);
    float step = floor(qsCamFrac.w / 4.0);
    float wind = 1.0 + qsSky.w * 0.7 + qsFogColor.w * 0.8;
    float amp;
    ivec3 at;
    if (cls == 1 || cls == 4) {
        amp = cls == 1 ? (lv < 0.5 ? 1.0 : 0.0) : (lv < 0.5 ? 2.0 : 1.0);
        // the plant's block: a top corner sits on the block above's floor
        at = ivec3((pix.x >> 4) << 4, 0, (pix.z >> 4) << 4);
    } else {
        amp = 1.0;
        at = pix;
    }
    // the wave's phases from the corner's exact texture-pixel position, as whole numbers wrapped at 65536 pixels (4096
    // blocks): the same everywhere a corner is shared and continuous across every wrap (the review of package 14: a float
    // position wrapped at 4096 blocks gave the two sides of x = 0 different phases)
    uvec3 a = uvec3(at);
    float p1 = float((a.x * 241u + a.y * 72u + a.z * 150u) & 65535u) * (6.2831853 / 65536.0);
    float p2 = float((a.x * 410u + a.y * 122u + a.z * 255u) & 65535u) * (6.2831853 / 65536.0);
    float p3 = float((a.x * 313u + a.y * 94u + a.z * 195u) & 65535u) * (6.2831853 / 65536.0);
    float wx = sin(step * 0.45 + p1) * 0.7 + sin(step * 0.17 + p2) * 0.3;
    float wz = sin(step * 0.31 + p3 + 1.7) * 0.5;
    vec2 px = floor(vec2(wx, wz) * amp * wind + 0.5);
    return vec3(px.x, 0.0, px.y) * (1.0 / 16.0);
}
#endif

layout(location = 0) out float qsEyeDistance;
layout(location = 1) out float qsColumnDistance;
layout(location = 2) out vec4 qsLitTint;
layout(location = 3) out vec2 qsTexel;
layout(location = 4) out float qsFadeIn;

void main() {
    vec3 local;
    vec4 tint;
    ivec2 lightPair;
    vec2 texel;
    uint slot;
    local = vec3(QsCell.xyz) * (1.0 / 2048.0) - 8.0;
    tint = vec4(QsTint.rgb, 1.0);
    lightPair = ivec2(int(QsCell.w >> 8u), int(round(QsTint.a * 255.0)));
    // 65535 is the atlas edge, exactly 1.0
    texel = mix(vec2(QsTexel) * (1.0 / 65536.0), vec2(1.0), equal(QsTexel, uvec2(65535u)));
    slot = QsCell.w & 255u;

    ivec3 corner;
    float fade;
#ifdef QUICKSILVER_PLAIN
    int s = int(slot);
    corner = qsRegionCorner.xyz + 16 * ivec3(s & 7, (s >> 3) & 3, s >> 5);
    fade = qsFade[s >> 2][s & 3];
#else
    corner = ChunkPosition;
    fade = ChunkVisibility;
#endif

    // order: the whole-block offset is added to the in-section position first, the camera's fraction last
    vec3 eye = (local + vec3(corner - CameraBlockPos)) + CameraOffset;
#ifdef QUICKSILVER_LOOK
    // the sway is a pixel or two: past 48 blocks it rounds away, so the mask isn't read there (package 14's first speed
    // run: the fetch for every terrain vertex cost 4% on the old-GPU profile)
    if (dot(eye, eye) < 48.0 * 48.0) eye += qsSway(corner * 16 + ivec3(floor(local * 16.0 + 0.5)), texel);
#endif
    // order: the two matrices are multiplied together before the point, as the game does
    gl_Position = ProjMat * ModelViewMat * vec4(eye, 1.0);

    qsEyeDistance = fog_spherical_distance(eye);
    qsColumnDistance = fog_cylindrical_distance(eye);
#ifdef OIT_ALPHA_ONLY
    qsLitTint = tint;
#else
#ifdef QUICKSILVER_DYNLIGHTS
    // package 13: never darker than the vertex's own block light
    lightPair.x = max(lightPair.x, qsDynamicLight(eye));
#endif
    qsLitTint = tint * sample_lightmap(Sampler2, lightPair);
#endif
    qsTexel = texel;
    // sections fade in from the fog colour, except within 16 blocks of the camera (full at 32); order: the game's
    const float fullyVisibleWithin = 16.0;
    float reach = length(eye);
    qsFadeIn = mix(1.0, fade, clamp((reach - fullyVisibleWithin) / fullyVisibleWithin, 0.0, 1.0));
}

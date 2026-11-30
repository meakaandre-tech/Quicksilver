#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14, the shader look's shadow map (Fancy): solid and cutout terrain drawn from the sun (or the
// moon) into a depth image, the same 16-byte vertex decoded as terrain.vsh does (Quicksilver's own code, repeated), with
// the same waving plants, through the shadow map's own matrix.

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

layout(std140) uniform QsShadow {
    // camera-relative eye positions in, the shadow map's clip space out
    mat4 qsShadowMat;
    // x: the shadow distance (blocks); y: the map's size (texels); z: one texel in blocks; w: how dark a shadow is
    vec4 qsShadowParams;
    // xyz: toward the light (the sun, or the moon at night); w: unused
    vec4 qsShadowLight;
};

uniform sampler2D Sampler1;

layout(location = 0) in uvec4 QsCell;
layout(location = 1) in vec4 QsTint;
layout(location = 2) in uvec2 QsTexel;

#ifdef QUICKSILVER_PLAIN
layout(std140) uniform QsRegion {
    ivec4 qsRegionCorner;
    vec4 qsFade[64];
};
#else
layout(location = 3) in ivec3 ChunkPosition;
layout(location = 4) in float ChunkVisibility;
#endif

layout(location = 0) out vec2 qsTexel;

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

void main() {
    vec3 local = vec3(QsCell.xyz) * (1.0 / 2048.0) - 8.0;
    vec2 texel = mix(vec2(QsTexel) * (1.0 / 65536.0), vec2(1.0), equal(QsTexel, uvec2(65535u)));
    uint slot = QsCell.w & 255u;
    ivec3 corner;
#ifdef QUICKSILVER_PLAIN
    int s = int(slot);
    corner = qsRegionCorner.xyz + 16 * ivec3(s & 7, (s >> 3) & 3, s >> 5);
#else
    corner = ChunkPosition;
#endif
    vec3 eye = (local + vec3(corner - qsCamBlock.xyz)) + qsCamFrac.xyz;
    // the same 48 blocks as the terrain's sway (a caster swaying in its shadow only would differ from the picture)
    if (dot(eye, eye) < 48.0 * 48.0) eye += qsSway(corner * 16 + ivec3(floor(local * 16.0 + 0.5)), texel);
    gl_Position = qsShadowMat * vec4(eye, 1.0);
    qsTexel = texel;
}

#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14, the shader look's pixel water, vertex stage. Reads the same 16-byte terrain vertex as
// terrain.vsh (Quicksilver's own decoding, repeated here) for every translucent section layer of the frame once more,
// after the world is drawn; only water reaches the fragment stage (any other quad is moved off screen, so glass, ice
// and the like cost no pixels). The water mesh itself is never changed: this pass only adds colour over it.

layout(std140) uniform QsLook {
    // the frame's projection times the camera's rotation (camera-relative eye positions in, clip space out)
    mat4 qsViewProj;
    // xyz: the camera's block position; w: unused
    ivec4 qsCamBlock;
    // xyz: the block position less the camera's position (as the game's CameraOffset); w: game ticks (with the partial tick)
    vec4 qsCamFrac;
    // xyz: towards the sun (world); w: the sun's strength (0 at night, 1 in the day; less in rain)
    vec4 qsSun;
    // rgb: the sky's colour now; w: rain (0-1)
    vec4 qsSky;
    // rgb: the fog's colour now; w: thunder (0-1)
    vec4 qsFogColor;
    // x, y: the fog's start and end (blocks); z, w: the block atlas in 16-pixel tiles
    vec4 qsFog;
    // x: 1 Fast, 2 Fancy; y: pixel water on; z: waving plants on; w: 1 with the camera under water
    vec4 qsLevels;
    // xyz: towards the moon (world); w: the moon's strength
    vec4 qsMoon;
    // x: 1 in a dimension with a sky; y: the screen's width, z: its height (pixels); w: reflections on
    vec4 qsScreen;
    // the inverse of qsViewProj (clip space to camera-relative eye positions)
    mat4 qsInvViewProj;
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

layout(location = 0) out vec3 qsEye;
layout(location = 1) out vec3 qsWorld;
layout(location = 2) out vec4 qsTint;
layout(location = 3) out vec2 qsTexel;

// the look's class of the atlas tile under an atlas position (the mask: one texel per 16-pixel tile; 5 is water)
int qsClass(vec2 uv) {
    ivec2 t = ivec2(floor(uv * qsFog.zw));
    t = clamp(t, ivec2(0), ivec2(qsFog.zw) - 1);
    return int(texelFetch(Sampler1, t, 0).r * 255.0 + 0.5);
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
    // while the look is on every quad's UVs sit a step inside its own sprite (CompactVertex.nudgeUvs): the corner's tile is its sprite's
    // the look's water within about 64 blocks (it fades out from 56 to 72 in the fragment shader): a section whose middle
    // is over 80 blocks away (horizontally) is left out whole, so every quad of it goes together (package 14's speed runs:
    // Fast at 1.10 on the old-GPU profile with every water pixel of the view drawn twice)
    vec2 mid = vec2(corner.xz - qsCamBlock.xz) + 8.0 + qsCamFrac.xz;
    bool near = dot(mid, mid) < 80.0 * 80.0;
    // farther: only toward a low sun or moon (the glint on the water at sunrise and sunset)
    bool glint = qsSun.w > 0.0 && abs(qsSun.y) < 0.5 && dot(normalize(mid), normalize(qsSun.xz + vec2(1e-4))) > 0.96;
    bool water = qsClass(texel) == 5 && (near || glint);
    if (!water) {
        gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
    } else {
        // a hair nearer the camera along its own ray (same pixel), so it passes the depth test over the water drawn there
        gl_Position = qsViewProj * vec4(eye * 0.9995, 1.0);
    }
    qsEye = eye;
    // the world position, kept small for float precision (the ripples repeat every 1024 blocks)
    qsWorld = local + vec3(corner & 1023);
    qsTint = QsTint;
    qsTexel = texel;
}

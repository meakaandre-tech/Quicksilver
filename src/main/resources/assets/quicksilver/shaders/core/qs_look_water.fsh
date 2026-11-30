#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14, the shader look's pixel water, fragment stage: colour added over the water already drawn
// (blended), every value worked out once per texture pixel of the surface (16 a block), so ripples, the sky's
// reflection, the sun's and moon's glint and the colour shift all change in texture-pixel steps, blocky like the
// game. The water keeps its biome's colour (it is drawn first by the game's own shader; this adds to it).
// Clean-room: Quicksilver's own code, no shader pack's.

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
// the frame's depth (this pass has no depth attachment: it tests depth itself, so it can read it)
#ifndef QS_DEPTH_TESTED
uniform sampler2D Sampler2;
#endif
#ifdef QS_REFLECT
// Fancy: the frame's picture before this pass (screen-space reflections of what is on screen)
uniform sampler2D Sampler0;
#endif

layout(location = 0) in vec3 qsEye;
layout(location = 1) in vec3 qsWorld;
layout(location = 2) in vec4 qsTint;
layout(location = 3) in vec2 qsTexel;

layout(location = 0) out vec4 fragColor;

// a cell's random number (Quicksilver's own integer mix; cells are whole texture pixels)
float qsHash(vec2 p) {
    uvec2 q = uvec2(ivec2(p));
    uint h = q.x * 0x9E3779B1u ^ (q.y + 0x7F4A7C15u) * 0x85EBCA77u;
    h ^= h >> 15;
    h *= 0xC2B2AE3Du;
    h ^= h >> 13;
    return float(h & 0xFFFFu) * (1.0 / 65535.0);
}

// the ripple field: three waves whose frequencies are whole multiples of 2 pi / 16384 texture pixels, so the field repeats
// exactly where the water's position wraps (every 1024 blocks) and shows no seam there (package 14's review)
float qsRipple(vec2 cell, float t) {
    const float K = 6.2831853 / 16384.0;
    float a = sin(dot(cell, vec2(555.0, 357.0) * K) + t * 0.41);
    float b = sin(dot(cell, vec2(-446.0, 759.0) * K) - t * 0.33);
    float c = sin(dot(cell, vec2(123.0, -216.0) * K) + t * 0.17);
    return (a + b) * 0.4 + c * 0.2 + (qsHash(cell + floor(t * 0.25) * 17.0) - 0.5) * 0.25;
}

#ifndef QS_DEPTH_TESTED
float qsDepthAt(vec2 uv) {
    return texture(Sampler2, uv).r;
}
#endif

void main() {
    // the face's normal first (derivatives need every fragment of the quad to run them)
    vec3 dx = dFdx(qsEye), dy = dFdy(qsEye);
    vec3 n = normalize(cross(dx, dy));
    // (the water's own quads only: the vertex shader leaves every other quad out, and the look's UV nudge keeps a quad's
    // corners inside its sprite, so no texture is read here; package 14's speed runs: Fast at 1.09 to 1.11)
#ifndef QS_DEPTH_TESTED
    // the depth test, by hand against the frame's depth: only water nothing nearer covers (glass in front, a block);
    // with reflections on, which read the depth (Fast's pass tests depth itself, before the shader runs)
    float scene = texelFetch(Sampler2, ivec2(gl_FragCoord.xy), 0).r;
#ifdef QS_REVERSED_DEPTH
    if (gl_FragCoord.z < scene - 2e-6) discard;
#else
    if (gl_FragCoord.z > scene + 2e-6) discard;
#endif
#endif
    if (dot(n, qsEye) > 0.0) n = -n;
    vec3 an = abs(n);
    // the surface's texture grid: its two axes in the plane of the face
    bool top = an.y > 0.5;
    vec2 uv = top ? qsWorld.xz : (an.x > an.z ? qsWorld.zy : qsWorld.xy);
    vec2 cell = floor(uv * 16.0);
    // the cell's centre as an eye position (everything below is worked out there: the same for the whole texture pixel)
    vec2 centre = (cell + 0.5) / 16.0 - uv;
    vec3 eye = qsEye + (top ? vec3(centre.x, 0.0, centre.y) : (an.x > an.z ? vec3(0.0, centre.y, centre.x) : vec3(centre.x, centre.y, 0.0)));
    vec3 v = normalize(eye);
    // time in steps of three ticks (about 7 a second): the ripples move a texture pixel at a time
    float t = floor(qsCamFrac.w / 3.0);
    float wind = 1.0 + qsSky.w * 0.6 + qsFogColor.w * 0.6;
    float r0 = qsRipple(cell, t);
    float r = r0 * wind;
    // the surface's tilt from the field's slope (per cell): from the neighbours ahead in x and in z, twice the step's
    // difference as a centred one would read (three ripple values, not five: package 14's speed run had the water at 7
    // to 9% on the old-GPU profile)
#ifdef QS_REFLECT
    float rx = (qsRipple(cell + vec2(1.0, 0.0), t) - r0) * 2.0;
    float rz = (qsRipple(cell + vec2(0.0, 1.0), t) - r0) * 2.0;
#else
    // Fast: the tilt from two of the cell's own random numbers, not from its neighbours' ripples (one ripple value a
    // pixel, not three: package 14's speed runs had Fast at 1.085 to 1.11 against its 1.10 gate on the old-GPU profile)
    float rx = (qsHash(cell + vec2(7.0, 3.0)) - 0.5) * 0.5;
    float rz = (qsHash(cell + vec2(3.0, 11.0)) - 0.5) * 0.5;
#endif
    vec3 pn = top ? normalize(n + vec3(rx, 0.0, rz) * 0.06 * wind) : n;
    float facing = clamp(dot(-v, pn), 0.0, 1.0);
    float fm = 1.0 - facing;
    float fm2 = fm * fm;
    float fresnel = 0.04 + 0.96 * fm2 * fm2 * fm;
    float skyLight = clamp(qsTint.a * 255.0 / 240.0, 0.0, 1.0);
    bool underwater = qsLevels.w > 0.5;
    // the sky's reflection: the sky's colour toward the zenith, the fog's toward the horizon (blocky: per cell)
    vec3 rd = reflect(v, pn);
    vec3 sky = mix(qsFogColor.rgb, qsSky.rgb, clamp(rd.y * 1.6, 0.0, 1.0));
    vec3 colour = sky;
    float alpha = fresnel * 0.62 * qsScreen.x;
#ifdef QS_REFLECT
    // Fancy: what is on screen along the reflected ray, marched in screen space and snapped to the cell; the sky where
    // the ray leaves the screen or finds nothing
    if (qsScreen.w > 0.5 && top && !underwater) {
        // which way the screen's rows run against clip space (backends differ): from this pixel's own position
        vec4 c0 = qsViewProj * vec4(qsEye, 1.0);
        float y0 = c0.y / c0.w;
        bool flip = abs((0.5 - y0 * 0.5) * qsScreen.z - gl_FragCoord.y) < abs((y0 * 0.5 + 0.5) * qsScreen.z - gl_FragCoord.y);
        vec3 p = eye;
        vec3 stepv = rd * max(0.6, length(eye) * 0.04);
        for (int i = 0; i < 24; i++) {
            p += stepv;
            vec4 c = qsViewProj * vec4(p, 1.0);
            if (c.w <= 0.0) break;
            vec3 ndc = c.xyz / c.w;
            vec2 suv = vec2(ndc.x * 0.5 + 0.5, flip ? 0.5 - ndc.y * 0.5 : ndc.y * 0.5 + 0.5);
            if (any(lessThan(suv, vec2(0.0))) || any(greaterThan(suv, vec2(1.0)))) break;
            float sceneD = qsDepthAt(suv);
#ifdef QS_ZERO_TO_ONE
            float here = ndc.z;
#else
            float here = ndc.z * 0.5 + 0.5;
#endif
#ifdef QS_REVERSED_DEPTH
            bool behind = sceneD > here + 1e-5;
#else
            bool behind = sceneD < here - 1e-5;
#endif
            if (behind) {
                colour = mix(sky, texture(Sampler0, suv).rgb, 0.85);
                break;
            }
        }
    }
#endif
    // ripple crests a little lighter, troughs a little darker (at most a texture pixel's step in shade)
    // the crests' white follows the daylight and the water's sky light (no bright specks on night or cave water)
    float day = clamp(dot(qsSky.rgb, vec3(0.3, 0.5, 0.2)) * 1.6, 0.0, 1.0) * skyLight;
    if (r > 0.55) {
        colour = mix(colour, vec3(1.0), 0.35 * day);
        alpha += 0.12 * day;
    } else if (r < -0.58) {
        colour *= 0.6;
        alpha += 0.06;
    }
    // the colour shift with viewing angle: water seen at a slant reads deeper (toward its own colour, darker)
    vec3 deep = qsTint.rgb * 0.45;
    colour = mix(colour, deep, (1.0 - facing) * 0.15);
    // the sun's (and moon's) glint: a few cells where the tilted surface mirrors it
    // out to about 64 blocks (the vertex shader leaves farther sections out, but those toward a low sun, for its glint)
    alpha *= 1.0 - smoothstep(56.0, 72.0, length(qsEye.xz));
    if (top && !underwater) {
        // the glint: pow() only near the reflection of the sun or moon (it can't pass its threshold elsewhere)
        float ds = dot(rd, qsSun.xyz), dm = dot(rd, qsMoon.xyz);
        float s = ds > 0.99 ? pow(ds, 380.0) * qsSun.w : 0.0;
        float m = dm > 0.995 ? pow(dm, 600.0) * qsMoon.w : 0.0;
        if (s > 0.3) {
            colour = mix(colour, vec3(1.0, 0.95, 0.82), 0.9);
            alpha = max(alpha, 0.85 * qsSun.w);
        } else if (m > 0.3) {
            colour = mix(colour, vec3(0.8, 0.86, 1.0), 0.7);
            alpha = max(alpha, 0.45 * qsMoon.w);
        }
    }
    if (underwater) alpha *= 0.35;
    // CI's pixel-lock check (ci.shader-debug): the look's own per-cell colours alone, opaque (before the sky light and
    // the fog, which follow the vertices and the distance)
    if ((qsCamBlock.w & 1) != 0) {
        fragColor = vec4(colour * (0.5 + 0.5 * clamp(alpha, 0.0, 1.0)), 1.0);
        return;
    }
    // only where the sky reaches (no sky reflection in a cave), and less into the fog
    alpha *= mix(0.25, 1.0, skyLight);
    float d = length(qsEye);
    float fog = clamp((d - qsFog.x) / max(qsFog.y - qsFog.x, 1.0), 0.0, 1.0);
    alpha *= 1.0 - fog;
    fragColor = vec4(colour, clamp(alpha, 0.0, 0.9));
}

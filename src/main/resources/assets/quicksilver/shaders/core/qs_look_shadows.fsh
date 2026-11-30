#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14, the shader look's sun and moon shadows (Fancy), over the picture (multiplied: the shade a
// pixel gets). Each pixel's place is worked out from the frame's depth and snapped to the texture grid of the surface it
// lies on (16 a block) before it is looked up in the shadow map, so a shadow's edge runs along texture pixels: blocky,
// no blur. Only within the shadow distance, fading out over its last quarter; none in a dimension without a sky.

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
    mat4 qsShadowMat;
    vec4 qsShadowParams;
    vec4 qsShadowLight;
};

// the shadow map's depth
uniform sampler2D Sampler0;
// the frame's depth
uniform sampler2D Sampler2;

layout(location = 0) in vec2 qsNdc;
layout(location = 0) out vec4 fragColor;

float qsWindowDepth(float ndcZ) {
#ifdef QS_ZERO_TO_ONE
    return ndcZ;
#else
    return ndcZ * 0.5 + 0.5;
#endif
}

float qsNdcZ(float window) {
#ifdef QS_ZERO_TO_ONE
    return window;
#else
    return window * 2.0 - 1.0;
#endif
}

void main() {
    float d = texelFetch(Sampler2, ivec2(gl_FragCoord.xy), 0).r;
    mat4 inv = qsInvViewProj;
    vec4 w = inv * vec4(qsNdc, qsNdcZ(d), 1.0);
    vec3 eye = w.xyz / w.w;
    // the surface's normal from the neighbouring pixels' positions (before any early exit: derivatives)
    vec3 n = normalize(cross(dFdx(eye), dFdy(eye)));
#ifdef QS_REVERSED_DEPTH
    bool sky = d <= 0.0;
#else
    bool sky = d >= 1.0;
#endif
    float dist = length(eye.xz);
    if (sky || qsScreen.x < 0.5 || qsShadowParams.w <= 0.0 || dist > qsShadowParams.x) {
        fragColor = vec4(1.0);
        return;
    }
    if (dot(n, eye) > 0.0) n = -n;
    // snapped to the texture grid of the face: the two axes in its plane to a texel's centre, a hair off the face along
    // its normal (so the face doesn't shadow itself)
    vec3 world = eye + vec3(qsCamBlock.xyz & 4095) - qsCamFrac.xyz;
    vec3 an = abs(n);
    vec3 snapped = (floor(world * 16.0) + 0.5) / 16.0;
    if (an.x >= an.y && an.x >= an.z) snapped.x = world.x;
    else if (an.y >= an.z) snapped.y = world.y;
    else snapped.z = world.z;
    vec3 p = snapped - (vec3(qsCamBlock.xyz & 4095) - qsCamFrac.xyz) + n * 0.1;
    vec4 s = qsShadowMat * vec4(p, 1.0);
    vec3 sn = s.xyz / s.w;
    float lit = 1.0;
    float ndl = dot(n, normalize(qsShadowLight.xyz));
    // a face nearly along the light (a wall under a high sun) can't be judged by the map (its own top hides it, row by
    // row: the review of the shots found a striped wall): it takes the face's own light instead, from shade to full
    if (ndl > 0.0 && ndl < 0.15) {
        lit = mix(0.4, 1.0, ndl / 0.15);
    } else if (ndl >= 0.15 && all(lessThan(abs(sn.xy), vec2(1.0)))) {
        // which way this target's rows run against clip space (backends differ): the shadow map was drawn the same way
        vec2 size = vec2(textureSize(Sampler2, 0));
        bool flip = abs((0.5 - qsNdc.y * 0.5) * size.y - gl_FragCoord.y) < abs((qsNdc.y * 0.5 + 0.5) * size.y - gl_FragCoord.y);
        float res = qsShadowParams.y;
        vec2 uv = vec2(sn.x * 0.5 + 0.5, flip ? 0.5 - sn.y * 0.5 : sn.y * 0.5 + 0.5);
        ivec2 t = clamp(ivec2(uv * res), ivec2(0), ivec2(res) - 1);
        float caster = texelFetch(Sampler0, t, 0).r;
        float here = qsWindowDepth(sn.z);
        // bias: a tenth of a block along the normal above, a fifth of a block in depth (package 14's full runs: surfaces
        // nearly along the light flickered in and out of their own shadow between runs)
        if (here > caster + 0.0015) lit = 0.0;
    }
    // faces turned away from the light are in their own shade
    if (ndl <= 0.0) lit = min(lit, 0.4);
    float fade = smoothstep(qsShadowParams.x * 0.75, qsShadowParams.x, dist);
    float shade = 1.0 - qsShadowParams.w * (1.0 - lit) * (1.0 - fade);
    fragColor = vec4(vec3(shade), 1.0);
}

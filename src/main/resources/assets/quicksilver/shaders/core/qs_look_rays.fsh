#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14, the shader look's god rays (Fancy): light beams from the sun through leaves and gaps, worked
// out on the screen: from each pixel toward the sun's place on screen, the share of samples that see the sky (the depth
// is the far plane there) is the light reaching the pixel through the gaps; added over the picture, warm, stronger
// toward the sun, faded at night, in rain and with the sun behind the camera. Cheap: 24 depth samples a pixel.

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

uniform sampler2D Sampler2;

layout(location = 0) in vec2 qsNdc;
layout(location = 0) out vec4 fragColor;

bool qsSkyAt(ivec2 p) {
    float d = texelFetch(Sampler2, p, 0).r;
#ifdef QS_REVERSED_DEPTH
    return d <= 0.0;
#else
    return d >= 1.0;
#endif
}

void main() {
    if (qsSun.w <= 0.0 || qsScreen.x < 0.5 || qsLevels.w > 0.5) discard;
    vec2 size = vec2(textureSize(Sampler2, 0));
    vec2 here = gl_FragCoord.xy;
    // the sun's place on screen, in this target's rows (which way they run against clip space: from this pixel)
    vec4 c = qsViewProj * vec4(qsSun.xyz * 1000.0, 1.0);
    if (c.w <= 0.0) discard;
    vec2 ndc = c.xy / c.w;
    bool flip = abs((0.5 - qsNdc.y * 0.5) * size.y - here.y) < abs((qsNdc.y * 0.5 + 0.5) * size.y - here.y);
    vec2 sun = vec2(ndc.x * 0.5 + 0.5, flip ? 0.5 - ndc.y * 0.5 : ndc.y * 0.5 + 0.5) * size;
    // the sun well off screen: fading out
    float onScreen = 1.0 - smoothstep(0.6, 1.4, max(abs(ndc.x), abs(ndc.y)));
    if (onScreen <= 0.0) discard;
    vec2 stepv = (sun - here) / 24.0;
    float lit = 0.0;
    // a fixed per-pixel offset along the march (4x4 pattern) breaks up the steps
    // no per-pixel jitter (it dithered the rays; the review of package 14): even steps only
    vec2 p = here;
    for (int i = 0; i < 24; i++) {
        ivec2 q = ivec2(p);
        if (q.x >= 0 && q.y >= 0 && q.x < int(size.x) && q.y < int(size.y) && qsSkyAt(q)) lit += 1.0;
        p += stepv;
    }
    lit /= 24.0;
    float dist = length((sun - here) / size.y);
    float fall = exp(-dist * 2.2);
    float a = lit * fall * qsSun.w * onScreen * 0.35;
    a = floor(a * 16.0) / 16.0;
    if (a <= 0.0) discard;
    fragColor = vec4(vec3(1.0, 0.86, 0.62), a);
}

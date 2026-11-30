#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14, light glow: a soft round falloff, added over the picture; hidden where the frame's depth at
// the light block's centre is nearer than the block (a wall in front of the torch), and dimmer in daylight.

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

layout(location = 0) in vec2 qsCorner;
layout(location = 1) in vec3 qsColour;
layout(location = 2) flat in vec3 qsCentre;
layout(location = 3) in vec2 qsNdcHere;
layout(location = 4) flat in float qsRadius;

layout(location = 0) out vec4 fragColor;

float qsNdcZ(float window) {
#ifdef QS_ZERO_TO_ONE
    return window;
#else
    return window * 2.0 - 1.0;
#endif
}

void main() {
    // blocky like the rest of the look (the review of package 14): the disc worked out per 1/16 block across it, in
    // eight even steps of brightness
    vec2 cw = (floor(qsCorner * qsRadius * 16.0) + 0.5) / (16.0 * qsRadius);
    float r = length(cw);
    if (r >= 1.0) discard;
    // the light block's centre on screen, in this target's rows
    vec4 c = qsViewProj * vec4(qsCentre, 1.0);
    if (c.w <= 0.0) discard;
    vec2 ndc = c.xy / c.w;
    vec2 size = vec2(textureSize(Sampler2, 0));
    bool flip = abs((0.5 - qsNdcHere.y * 0.5) * size.y - gl_FragCoord.y) < abs((qsNdcHere.y * 0.5 + 0.5) * size.y - gl_FragCoord.y);
    ivec2 t = ivec2(vec2(ndc.x * 0.5 + 0.5, flip ? 0.5 - ndc.y * 0.5 : ndc.y * 0.5 + 0.5) * size);
    if (any(lessThan(t, ivec2(0))) || any(greaterThanEqual(t, ivec2(size)))) discard;
    float d = texelFetch(Sampler2, t, 0).r;
    vec4 w = qsInvViewProj * vec4(ndc, qsNdcZ(d), 1.0);
    float scene = length(w.xyz / w.w);
    if (scene < length(qsCentre) - 0.75) discard;
    float a = floor((1.0 - r) * (1.0 - r) * 8.0 + 0.5) / 8.0 * 0.55;
    // dimmer in daylight (a torch glows at night)
    a *= 1.0 - 0.6 * qsSun.w;
    fragColor = vec4(qsColour * a, 1.0);
}

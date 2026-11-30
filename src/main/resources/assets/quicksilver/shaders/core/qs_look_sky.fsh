#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14, the shader look's sky (Fast): over the sky's own pixels only (where nothing was drawn: the
// depth is the far plane), a warmer, softer glow toward the sun near the horizon at sunrise and sunset and a slightly
// richer blue overhead in the day, in a few even steps (blocky bands, like the rest of the look). Nights, the stars, the
// sun and moon and the clouds are left as they are (the clouds and everything else have depth).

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

#ifndef QS_DEPTH_TESTED
uniform sampler2D Sampler2;
#endif

layout(location = 0) in vec2 qsNdc;
layout(location = 0) out vec4 fragColor;

void main() {
#ifndef QS_DEPTH_TESTED
    float d = texelFetch(Sampler2, ivec2(gl_FragCoord.xy), 0).r;
#ifdef QS_REVERSED_DEPTH
    if (d > 0.0) discard;
#else
    if (d < 1.0) discard;
#endif
#endif
    // no discard (it would stop the depth test running before the shader): nothing drawn is a clear pixel
    if (qsScreen.x < 0.5) {
        fragColor = vec4(0.0);
        return;
    }
    // this pixel's direction from the camera (world axes)
    vec4 w = qsInvViewProj * vec4(qsNdc, 0.5, 1.0);
    vec3 dir = normalize(w.xyz / w.w);
    vec3 sun = qsSun.xyz;
    float weather = 1.0 - 0.8 * max(qsSky.w, qsFogColor.w);
    // sunrise and sunset: the sun within about 20 degrees of the horizon
    float low = 1.0 - smoothstep(0.0, 0.34, abs(sun.y));
    float toward = max(dot(normalize(dir.xz + 1e-4), normalize(sun.xz + 1e-4)), 0.0);
    float nearHorizon = 1.0 - smoothstep(-0.05, 0.55, dir.y);
    float warm = low * nearHorizon * (0.35 + 0.65 * toward * toward) * weather;
    // even steps (8): blocky bands
    warm = floor(warm * 8.0 + 0.5) / 8.0;
    vec3 warmColour = mix(vec3(1.0, 0.62, 0.36), vec3(1.0, 0.42, 0.28), toward);
    // the day: a little deeper and richer overhead
    float dayAmt = smoothstep(0.15, 0.5, sun.y) * weather * clamp(dir.y, 0.0, 1.0);
    dayAmt = floor(dayAmt * 8.0 + 0.5) / 8.0;
    vec3 rich = vec3(0.10, 0.22, 0.55);
    float a = clamp(warm * 0.42 + dayAmt * 0.16, 0.0, 0.6);
    vec3 c = (warm * 0.42 * warmColour + dayAmt * 0.16 * rich) / max(a, 1e-4);
    fragColor = vec4(c, a);
}

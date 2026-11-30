#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14, light glow: one soft disc per light block (an instance each, six vertices: two triangles),
// facing the camera, as large as the block's light level reaches a little way.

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

layout(std140) uniform QsGlow {
    vec4 qsGlowCount;
    // per light: xyz camera-relative centre, w its light level; then its colour
    vec4 qsGlow[128];
};

layout(location = 0) out vec2 qsCorner;
layout(location = 1) out vec3 qsColour;
layout(location = 2) flat out vec3 qsCentre;
layout(location = 3) out vec2 qsNdcHere;
layout(location = 4) flat out float qsRadius;

void main() {
    int i = gl_InstanceIndex;
    vec4 l = qsGlow[i * 2];
    vec4 c = qsGlow[i * 2 + 1];
    int v = gl_VertexIndex % 6;
    // two triangles (0 1 2, 2 1 3 by corner): corners -1..1
    int k = v == 0 ? 0 : v == 1 || v == 4 ? 1 : v == 2 || v == 3 ? 2 : 3;
    vec2 corner = vec2(float(k & 1) * 2.0 - 1.0, float(k >> 1) * 2.0 - 1.0);
    float radius = 0.35 + l.w * 0.09;
    // the camera's right and up in the world, from the projection's rows (camera-facing disc)
    mat4 inv = qsInvViewProj;
    vec3 right = normalize((inv * vec4(1.0, 0.0, 0.5, 1.0)).xyz / (inv * vec4(1.0, 0.0, 0.5, 1.0)).w - (inv * vec4(0.0, 0.0, 0.5, 1.0)).xyz / (inv * vec4(0.0, 0.0, 0.5, 1.0)).w);
    vec3 up = normalize((inv * vec4(0.0, 1.0, 0.5, 1.0)).xyz / (inv * vec4(0.0, 1.0, 0.5, 1.0)).w - (inv * vec4(0.0, 0.0, 0.5, 1.0)).xyz / (inv * vec4(0.0, 0.0, 0.5, 1.0)).w);
    vec3 p = l.xyz + (right * corner.x + up * corner.y) * radius;
    // drawn a little nearer than the block (the disc around it shows in front of its own faces)
    vec3 toward = normalize(l.xyz);
    p -= toward * min(0.6, length(l.xyz) * 0.5);
    gl_Position = i < int(qsGlowCount.x) ? qsViewProj * vec4(p, 1.0) : vec4(2.0, 2.0, 2.0, 1.0);
    qsCorner = corner;
    qsColour = c.rgb * clamp(l.w / 15.0, 0.0, 1.0);
    qsCentre = l.xyz;
    qsNdcHere = gl_Position.xy / gl_Position.w;
    qsRadius = radius;
}

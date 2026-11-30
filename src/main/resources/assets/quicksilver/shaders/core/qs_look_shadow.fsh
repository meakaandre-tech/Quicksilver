#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14, the shader look's shadow map: only depth matters; cutout terrain (leaves, grass, crops) keeps
// its holes, from the atlas's alpha.
#ifdef QS_CUTOUT
uniform sampler2D Sampler0;
#endif

layout(location = 0) in vec2 qsTexel;
layout(location = 0) out vec4 fragColor;

void main() {
#ifdef QS_CUTOUT
    if (textureLod(Sampler0, qsTexel, 0.0).a < 0.5) discard;
#endif
    fragColor = vec4(1.0);
}

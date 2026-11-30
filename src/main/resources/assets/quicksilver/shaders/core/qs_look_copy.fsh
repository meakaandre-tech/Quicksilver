#version 330
#extension GL_ARB_separate_shader_objects : require

// Quicksilver package 14: the frame copied as it is (same size), for the shader look's water reflections.
uniform sampler2D Sampler0;

layout(location = 0) in vec2 qsNdc;
layout(location = 0) out vec4 fragColor;

void main() {
    fragColor = vec4(texelFetch(Sampler0, ivec2(gl_FragCoord.xy), 0).rgb, 1.0);
}

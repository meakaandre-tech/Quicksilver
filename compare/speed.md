# Speed runs (package A)

Each speed run plays the scenes with a `speedAb` list once more, with Quicksilver's defaults, the frame limit and vsync off: first a stage profile (where frame time goes, the GPU waited for at each stage), then each switch off against on, rounds of five seconds a side (off-on, on-off, off-on, ...), in the same session: three for an option, five for an approximation or CI switch (the gated ones) and the shader look's reflections, seven for the shader look itself. Each side: the median over the rounds; on/off: from the rounds' own ratios, with five or more rounds their geometric mean without the highest and lowest, with three their median. On/off below 1 means the switch made it smaller. Each scene's heading names the runner's CPU (runners differ).

## speed-old

### water_glass: profile (180 frames, 44.27 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 7763 64-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 12.36 | 27.9% | 7.0 |
| terrain.translucent | 10.68 | 24.1% | 1.0 |
| terrain.cutout | 10.04 | 22.7% | 6.0 |
| other | 6.87 | 15.5% | 0.87 |
| gui | 3.51 | 7.9% | 1.0 |
| particles.draw | 0.26 | 0.6% | 1.0 |
| sky | 0.25 | 0.6% | 3.0 |
| terrain.prepare | 0.21 | 0.5% | 0.0 |
| particles.extract | 0.03 | 0.1% | 0.0 |
| animation | 0.02 | 0.1% | 0.0 |
| particles.tick | 0.02 | 0.0% | 0.0 |
| terrain.far-upload | 0.01 | 0.0% | 0.0 |
| features.Particle | 0.01 | 0.0% | 0.0 |
| light.updates | 0.01 | 0.0% | 0.0 |

Draw calls per profiled frame: 19.87

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.simple-water (1) | 41.2 → 37.7 (0.915) | 24.27 → 26.52 (1.093) | 18.34 → 20.7 (1.200) | 19.83 → 19.75 (0.996) | 8035.0 → 7382.0 (0.901) | 218108.0 → 216641.0 (0.993) | - |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.simple-water (1) | 62.41 → 64.54 | 88.0 → 91.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### mobs: profile (329 frames, 24.35 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 7.11 | 29.2% | 5.0 |
| other | 5.48 | 22.5% | 0.49 |
| terrain.cutout | 4.0 | 16.4% | 3.0 |
| features.Entity Model | 3.58 | 14.7% | 3.0 |
| gui | 2.61 | 10.7% | 1.0 |
| features.Shadow | 0.66 | 2.7% | 1.0 |
| features.Extended Block Model | 0.34 | 1.4% | 2.0 |
| sky | 0.28 | 1.2% | 3.0 |
| terrain.prepare | 0.15 | 0.6% | 0.0 |
| entities.submit | 0.11 | 0.4% | 0.0 |
| animation | 0.01 | 0.0% | 0.0 |
| terrain.far-upload | 0.01 | 0.0% | 0.0 |
| terrain.translucent | 0.0 | 0.0% | 0.0 |
| terrain.far | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 18.49

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.entity-distance (16) | 23.6 → 21.14 (0.887) | 42.37 → 47.3 (1.127) | 29.42 → 31.61 (1.074) | 18.47 → 18.42 (0.997) | 610467.0 → 213887.0 (0.350) | 168579.0 → 168495.0 (1.000) | 42.18 entities/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.entity-distance (16) | 71.17 → 71.17 | 79.0 → 79.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### nether: profile (396 frames, 20.15 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 7763 64-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 10.69 | 53.1% | 7.0 |
| other | 5.32 | 26.4% | 0.41 |
| gui | 3.22 | 16.0% | 1.0 |
| animation | 0.3 | 1.5% | 4.04 |
| terrain.cutout | 0.23 | 1.2% | 5.02 |
| terrain.prepare | 0.21 | 1.1% | 0.0 |
| particles.draw | 0.07 | 0.3% | 0.74 |
| features.Entity Model | 0.04 | 0.2% | 1.0 |
| particles.tick | 0.03 | 0.2% | 0.0 |
| blockEntities.submit | 0.02 | 0.1% | 0.0 |
| particles.extract | 0.01 | 0.0% | 0.0 |
| terrain.far-upload | 0.0 | 0.0% | 0.0 |
| terrain.far | 0.0 | 0.0% | 0.0 |
| light.updates | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 19.21

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| approx.fog-sections (1) | 18.82 → 19.39 (1.002) | 53.15 → 51.58 (0.998) | 18.17 → 22.67 (1.102) | 19.11 → 18.99 (0.997) | 4710.0 → 6027.0 (1.325) | 272434.0 → 168387.0 (0.618) | 113.44 sections in fog/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| approx.fog-sections (1) | 86.69 → 77.37 | 260.07 → 144.69 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### lights: profile (464 frames, 17.33 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 7.89 | 45.6% | 1.0 |
| other | 5.03 | 29.0% | 0.34 |
| gui | 2.65 | 15.3% | 4.0 |
| features.Item | 0.54 | 3.1% | 2.0 |
| features.Entity Model | 0.48 | 2.8% | 3.0 |
| sky | 0.44 | 2.6% | 3.0 |
| features.Flame | 0.13 | 0.7% | 1.0 |
| terrain.prepare | 0.07 | 0.4% | 0.0 |
| entities.submit | 0.05 | 0.3% | 0.0 |
| animation | 0.01 | 0.1% | 0.0 |
| blockEntities.submit | 0.01 | 0.0% | 0.0 |
| light.updates | 0.01 | 0.0% | 0.0 |
| terrain.cutout | 0.01 | 0.0% | 0.0 |
| terrain.far | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 14.47

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.dynamic-lights (1) | 14.95 → 15.38 (1.028) | 66.88 → 65.0 (0.973) | 41.46 → 36.92 (0.916) | 14.3 → 14.31 (1.001) | 33107.0 → 33652.0 (1.016) | 11396.0 → 11397.0 (1.000) | - |
| option.dynamic-lights (2) | 14.85 → 15.07 (1.011) | 67.35 → 66.34 (0.989) | 46.06 → 45.13 (0.958) | 14.29 → 14.3 (1.000) | 33107.0 → 33652.0 (1.016) | 11396.0 → 11396.0 (1.000) | - |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.dynamic-lights (1) | 25.0 → 25.0 | 3.0 → 3.0 | 0.0 → 0.0 |
| option.dynamic-lights (2) | 25.0 → 25.0 | 3.0 → 3.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### flythrough: profile (44 frames, 179.48 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 7763 64-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.cutout | 59.61 | 33.2% | 14.48 |
| terrain.solid | 53.37 | 29.7% | 14.43 |
| other | 25.8 | 14.4% | 1.0 |
| terrain.translucent | 24.97 | 13.9% | 7.18 |
| gui | 8.61 | 4.8% | 1.0 |
| animation | 3.19 | 1.8% | 5.11 |
| light.updates | 1.81 | 1.0% | 0.0 |
| sky | 1.5 | 0.8% | 3.0 |
| terrain.prepare | 0.73 | 0.4% | 0.0 |
| particles.tick | 0.02 | 0.0% | 0.0 |
| terrain.far | 0.01 | 0.0% | 0.0 |
| terrain.far-upload | 0.01 | 0.0% | 0.0 |
| weather | 0.0 | 0.0% | 0.0 |
| particles.extract | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 46.2

### flythrough: profile with option.far-terrain=96 (59 frames, 133.62 ms per profiled frame)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.cutout | 39.29 | 29.4% | 16.83 |
| terrain.solid | 37.77 | 28.3% | 18.49 |
| terrain.far | 22.04 | 16.5% | 2.0 |
| terrain.translucent | 16.88 | 12.6% | 7.58 |
| other | 11.21 | 8.4% | 1.0 |
| gui | 3.9 | 2.9% | 1.0 |
| animation | 1.25 | 0.9% | 5.08 |
| sky | 0.71 | 0.5% | 3.0 |
| terrain.prepare | 0.49 | 0.4% | 0.0 |
| terrain.far-upload | 0.07 | 0.0% | 0.0 |
| light.updates | 0.05 | 0.0% | 0.0 |
| particles.tick | 0.01 | 0.0% | 0.0 |
| weather | 0.0 | 0.0% | 0.0 |
| particles.extract | 0.0 | 0.0% | 0.0 |

Far terrain (package 12c): on side, medians over the rounds; memory at each window's end

| chunks | frame ms off → on (on/off) | far quads/frame | far tiles drawn | tiles held | far vertices KB | far arenas (VRAM) KB | far samples (heap) KB | heap used MB off → on | sampling CPU ms/s |
|---|---|---|---|---|---|---|---|---|---|
| 96 | 95.19 → 116.65 (1.213) | 40812.0 | 184.0 | 524.0 | 2361.0 | 16384.0 | 3223.0 | 395.0 → 464.0 | 9.25 |

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| approx.fog-sections (1) | 100.6 → 99.05 (0.983) | 9.94 → 10.1 (1.018) | 8.14 → 7.54 (1.018) | 54.94 → 54.76 (0.997) | 240688.0 → 239500.0 (0.949) | 615673.0 → 597146.0 (0.969) | 19.42 sections in fog/frame |
| approx.translucent-regions (1) | 97.13 → 96.71 (0.992) | 10.3 → 10.34 (1.008) | 7.97 → 7.66 (0.985) | 74.02 → 54.88 (0.740) | 230410.0 → 229676.0 (0.989) | 596664.0 → 596730.0 (1.000) | 20.33 sections in fog/frame |
| option.far-detail (6) | 97.06 → 72.64 (0.757) | 10.3 → 13.77 (1.321) | 7.75 → 8.39 (1.088) | 54.85 → 43.57 (0.794) | 230159.0 → 181057.0 (0.784) | 592613.0 → 461659.0 (0.770) | 29.74 sections in fog/frame, 264.07 cutout layers/frame |
| option.far-terrain (96) | 95.19 → 116.65 (1.213) | 10.51 → 8.57 (0.824) | 8.63 → 6.69 (0.775) | 54.88 → 56.86 (1.036) | 227114.0 → 367554.0 (1.623) | 590819.0 → 592783.0 (1.000) | 14.16 sections under far terrain/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| approx.fog-sections (1) | 0.0 → 0.0 | 0.0 → 0.0 | 0.0 → 0.0 |
| approx.translucent-regions (1) | 0.0 → 0.0 | 0.0 → 0.0 | 0.0 → 0.0 |
| option.far-detail (6) | 0.0 → 0.0 | 0.0 → 0.0 | 0.0 → 0.0 |
| option.far-terrain (96) | 0.0 → 0.0 | 0.0 → 0.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### spawn: profile (None frames, None ms per profiled frame, GPU waited for at each stage: None; CPU: Intel(R) Xeon(R) Platinum 8370C CPU @ 2.80GHz)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|

### spawn: profile with option.far-terrain=96 (54 frames, 147.63 ms per profiled frame)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.cutout | 48.74 | 33.0% | 11.0 |
| terrain.solid | 41.47 | 28.1% | 11.0 |
| terrain.far | 19.38 | 13.1% | 2.0 |
| terrain.translucent | 15.88 | 10.8% | 8.0 |
| other | 12.12 | 8.2% | 1.17 |
| gui | 4.89 | 3.3% | 1.0 |
| particles.draw | 2.49 | 1.7% | 1.61 |
| animation | 0.93 | 0.6% | 5.09 |
| particles.tick | 0.58 | 0.4% | 0.0 |
| sky | 0.55 | 0.4% | 3.0 |
| terrain.prepare | 0.42 | 0.3% | 0.0 |
| particles.extract | 0.15 | 0.1% | 0.0 |
| terrain.far-upload | 0.04 | 0.0% | 0.0 |
| features.Particle | 0.02 | 0.0% | 0.0 |
| light.updates | 0.01 | 0.0% | 0.0 |
| weather | 0.0 | 0.0% | 0.0 |

Far terrain (package 12c): on side, medians over the rounds; memory at each window's end

| chunks | frame ms off → on (on/off) | far quads/frame | far tiles drawn | tiles held | far vertices KB | far arenas (VRAM) KB | far samples (heap) KB | heap used MB off → on | sampling CPU ms/s |
|---|---|---|---|---|---|---|---|---|---|
| 96 | 127.84 → 146.11 (1.143) | 22448.0 | 179.0 | 505.0 | 2782.0 | 16384.0 | 3009.0 | 425.0 → 369.0 | 2.16 |
| 192 | 124.86 → 144.37 (1.162) | 26093.0 | 632.0 | 1914.0 | 3117.0 | 16384.0 | 4141.0 | 356.0 → 352.0 | 5.72 |
| 256 | 120.62 → 147.1 (1.202) | 28051.0 | 1086.0 | 3357.0 | 3299.0 | 16384.0 | 5010.0 | 342.0 → 365.0 | 8.88 |

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.far-terrain (96) | 127.84 → 146.11 (1.143) | 7.82 → 6.84 (0.876) | 6.18 → 5.36 (0.889) | 41.15 → 43.15 (1.050) | 263398.0 → 255440.0 (0.997) | 426023.0 → 436902.0 (1.026) | 15.44 sections under far terrain/frame |
| option.far-terrain (192) | 124.86 → 144.37 (1.162) | 8.01 → 6.93 (0.861) | 6.33 → 6.21 (1.008) | 41.51 → 43.23 (1.041) | 267953.0 → 287883.0 (1.078) | 427610.0 → 438558.0 (1.026) | 15.44 sections under far terrain/frame |
| option.far-terrain (256) | 120.62 → 147.1 (1.202) | 8.29 → 6.8 (0.832) | 7.41 → 5.6 (0.841) | 41.15 → 43.09 (1.048) | 244207.0 → 265233.0 (1.130) | 428358.0 → 439860.0 (1.027) | 15.45 sections under far terrain/frame |
| ci.far-no-cover (1) with option.far-terrain=96 | 142.16 → 147.47 (1.035) | 7.03 → 6.78 (0.966) | 6.16 → 5.76 (0.969) | 43.49 → 43.15 (0.999) | 249566.0 → 244615.0 (0.988) | 440618.0 → 464969.0 (1.055) | - |
| ci.far-cover-all (1) with option.far-terrain=96 | 139.67 → 141.54 (0.995) | 7.16 → 7.07 (1.005) | 6.17 → 6.25 (0.959) | 43.09 → 43.14 (1.001) | 243145.0 → 246232.0 (1.024) | 442201.0 → 428540.0 (0.970) | 30.86 sections under far terrain/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.far-terrain (96) | 10.2 → 7.64 | 31.74 → 24.83 | 0.0 → 0.0 |
| option.far-terrain (192) | 9.98 → 6.43 | 31.05 → 20.91 | 0.0 → 0.0 |
| option.far-terrain (256) | 13.46 → 10.72 | 41.88 → 34.85 | 0.0 → 0.0 |
| ci.far-no-cover (1) | 12.83 → 11.03 | 41.69 → 37.5 | 0.0 → 0.0 |
| ci.far-cover-all (1) | 15.28 → 11.12 | 49.66 → 34.46 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### spawn: profile (None frames, None ms per profiled frame, GPU waited for at each stage: None; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| ci.far-old-mesh (1) with option.far-terrain=96 | 89.49 → 97.26 (1.069) | 11.17 → 10.28 (0.935) | 9.36 → 8.71 (0.963) | 43.86 → 43.49 (0.990) | 257426.0 → 253546.0 (0.973) | 432584.0 → 433157.0 (1.001) | 15.29 sections under far terrain/frame |
| ci.far-box-trees (1) with option.far-terrain=96 | 88.86 → 88.93 (1.006) | 11.25 → 11.25 (0.995) | 9.47 → 9.54 (0.998) | 43.73 → 43.16 (0.996) | 247687.0 → 240144.0 (0.968) | 434205.0 → 434422.0 (1.000) | 15.27 sections under far terrain/frame |
| ci.far-full-trees (1) with option.far-terrain=96 | 87.93 → 88.98 (1.010) | 11.37 → 11.24 (0.991) | 9.92 → 9.47 (0.970) | 43.72 → 43.13 (0.987) | 238461.0 → 241293.0 (1.007) | 436095.0 → 436376.0 (1.000) | 15.27 sections under far terrain/frame |
| ci.far-no-structures (1) with option.far-terrain=96 | 88.18 → 87.98 (0.995) | 11.34 → 11.37 (1.005) | 9.45 → 9.09 (1.013) | 43.63 → 43.09 (0.994) | 241811.0 → 239290.0 (0.990) | 437416.0 → 437515.0 (1.000) | 15.27 sections under far terrain/frame |
| ci.far-old-look (1) with option.far-terrain=96 | 87.92 → 87.84 (1.000) | 11.37 → 11.38 (1.000) | 9.87 → 9.46 (0.955) | 43.11 → 43.09 (0.997) | 245133.0 → 237886.0 (0.984) | 439091.0 → 439529.0 (1.000) | 15.26 sections under far terrain/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| ci.far-old-mesh (1) | 13.46 → 13.56 | 43.73 → 44.06 | 0.0 → 0.0 |
| ci.far-box-trees (1) | 16.21 → 17.06 | 52.67 → 55.44 | 0.0 → 0.0 |
| ci.far-full-trees (1) | 15.78 → 15.63 | 51.28 → 50.79 | 0.0 → 0.0 |
| ci.far-no-structures (1) | 17.06 → 16.63 | 55.44 → 54.05 | 0.0 → 0.0 |
| ci.far-old-look (1) | 16.21 → 17.18 | 52.67 → 55.84 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### spawn: profile (101 frames, 78.98 ms per profiled frame, GPU waited for at each stage: True; CPU: Intel(R) Xeon(R) 6975P-C)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.cutout | 31.22 | 39.5% | 11.0 |
| terrain.solid | 25.02 | 31.7% | 11.0 |
| terrain.translucent | 11.3 | 14.3% | 8.0 |
| other | 5.87 | 7.4% | 1.14 |
| gui | 2.6 | 3.3% | 1.0 |
| particles.draw | 1.42 | 1.8% | 1.0 |
| animation | 0.58 | 0.7% | 5.05 |
| terrain.prepare | 0.35 | 0.4% | 0.0 |
| sky | 0.31 | 0.4% | 3.0 |
| particles.tick | 0.18 | 0.2% | 0.0 |
| particles.extract | 0.1 | 0.1% | 0.0 |
| terrain.far-upload | 0.02 | 0.0% | 0.0 |
| light.updates | 0.02 | 0.0% | 0.0 |
| features.Particle | 0.01 | 0.0% | 0.0 |

Draw calls per profiled frame: 41.19

Far terrain (package 12c): on side, medians over the rounds; memory at each window's end

| chunks | frame ms off → on (on/off) | far quads/frame | far tiles drawn | tiles held | far vertices KB | far arenas (VRAM) KB | far samples (heap) KB | heap used MB off → on | sampling CPU ms/s |
|---|---|---|---|---|---|---|---|---|---|
| 64 | 71.6 → 84.39 (1.186) | 20823.0 | 89.0 | 237.0 | 2629.0 | 16384.0 | 2642.0 | 436.0 → 363.0 | 0.99 |
| 128 | 72.51 → 84.02 (1.159) | 24468.0 | 300.0 | 875.0 | 2966.0 | 16384.0 | 3515.0 | 414.0 → 430.0 | 1.78 |

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| approx.fog-sections (1) | 83.29 → 80.21 (0.952) | 12.01 → 12.47 (1.051) | 9.86 → 10.1 (0.989) | 41.32 → 42.1 (1.020) | 247944.0 → 248340.0 (1.015) | 454023.0 → 421831.0 (0.929) | 29.47 sections in fog/frame |
| ci.fog-unconfirmed (1) | 72.31 → 77.82 (1.078) | 13.83 → 12.85 (0.928) | 11.05 → 11.29 (0.961) | 41.11 → 41.15 (0.999) | 243706.0 → 252425.0 (1.027) | 422203.0 → 454582.0 (1.077) | - |
| option.opaque-leaves (1) | 74.6 → 56.41 (0.759) | 13.4 → 17.73 (1.319) | 10.43 → 14.28 (1.357) | 41.36 → 41.08 (0.993) | 243814.0 → 235625.0 (0.966) | 421880.0 → 350289.0 (0.829) | 29.33 sections in fog/frame |
| option.far-detail (4) | 70.53 → 54.55 (0.774) | 14.18 → 18.33 (1.292) | 12.17 → 15.56 (1.262) | 41.09 → 39.14 (0.951) | 237717.0 → 238867.0 (1.005) | 423379.0 → 284541.0 (0.672) | 29.32 sections in fog/frame, 163.86 cutout layers/frame |
| option.particle-distance (24) | 73.62 → 70.22 (0.954) | 13.58 → 14.24 (1.049) | 9.04 → 12.45 (1.154) | 41.38 → 41.08 (0.994) | 242912.0 → 106674.0 (0.447) | 424125.0 → 423697.0 (0.999) | 29.41 sections in fog/frame, 2422.0 particles dropped |
| option.particle-density (50) | 73.34 → 71.92 (0.995) | 13.64 → 13.9 (1.005) | 12.07 → 11.81 (0.938) | 41.12 → 41.1 (1.002) | 244911.0 → 139765.0 (0.560) | 424338.0 → 424422.0 (1.000) | 29.42 sections in fog/frame, 1803.0 particles dropped |
| option.look (1) | 72.99 → 47.0 (0.642) | 13.7 → 21.28 (1.557) | 11.6 → 17.34 (1.483) | 41.23 → 42.65 (1.032) | 235742.0 → 234787.0 (0.996) | 433885.0 → 431754.0 (0.995) | 29.28 sections in fog/frame |
| option.far-terrain (64) | 71.6 → 84.39 (1.186) | 13.97 → 11.85 (0.843) | 12.74 → 10.03 (0.787) | 41.12 → 43.1 (1.048) | 238380.0 → 235780.0 (0.980) | 434900.0 → 445201.0 (1.024) | 15.25 sections under far terrain/frame |
| option.far-terrain (128) | 72.51 → 84.02 (1.159) | 13.79 → 11.9 (0.863) | 12.78 → 9.47 (0.728) | 41.16 → 43.1 (1.047) | 243667.0 → 237560.0 (0.975) | 435711.0 → 445631.0 (1.023) | 15.25 sections under far terrain/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| approx.fog-sections (1) | 13.31 → 13.71 | 45.24 → 42.64 | 0.0 → 0.0 |
| ci.fog-unconfirmed (1) | 15.08 → 13.57 | 46.9 → 46.15 | 0.0 → 0.0 |
| option.opaque-leaves (1) | 13.23 → 16.71 | 41.16 → 51.96 | 0.0 → 0.0 |
| option.far-detail (4) | 16.08 → 16.2 | 50.01 → 50.39 | 0.0 → 0.0 |
| option.particle-distance (24) | 14.89 → 15.56 | 46.31 → 48.39 | 0.0 → 0.0 |
| option.particle-density (50) | 12.49 → 14.77 | 38.84 → 45.94 | 0.0 → 0.0 |
| option.look (1) | 14.65 → 18.18 | 47.19 → 58.54 | 0.0 → 0.0 |
| option.far-terrain (64) | 14.12 → 18.16 | 45.46 → 61.03 | 0.0 → 0.0 |
| option.far-terrain (128) | 15.1 → 17.06 | 48.63 → 57.33 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### block_entities: profile (629 frames, 12.7 ms per profiled frame, GPU waited for at each stage: True; CPU: Intel(R) Xeon(R) 6975P-C)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 5.2 | 41.0% | 2.0 |
| other | 3.39 | 26.7% | 0.25 |
| gui | 2.22 | 17.5% | 1.0 |
| features.Entity Model | 1.15 | 9.1% | 12.0 |
| sky | 0.34 | 2.7% | 3.0 |
| terrain.cutout | 0.11 | 0.9% | 1.0 |
| features.Text | 0.11 | 0.8% | 1.0 |
| particles.draw | 0.08 | 0.6% | 0.93 |
| blockEntities.submit | 0.04 | 0.3% | 0.0 |
| terrain.prepare | 0.03 | 0.2% | 0.0 |
| terrain.far | 0.01 | 0.0% | 0.0 |
| light.updates | 0.0 | 0.0% | 0.0 |
| particles.extract | 0.0 | 0.0% | 0.0 |
| features.Particle | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 21.18

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.block-entity-distance (12) | 12.82 → 12.23 (0.954) | 77.99 → 81.76 (1.048) | 54.33 → 58.81 (1.020) | 21.26 → 16.24 (0.763) | 94550.0 → 46389.0 (0.490) | 3465.0 → 3464.0 (1.000) | 18.04 block entities/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.block-entity-distance (12) | 0.0 → 0.0 | 0.0 → 0.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### water_glass: profile (None frames, None ms per profiled frame, GPU waited for at each stage: None; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|

### water_glass: profile with option.shader=2 (162 frames, 49.61 ms per profiled frame)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 9.53 | 19.2% | 7.0 |
| terrain.cutout | 7.94 | 16.0% | 6.0 |
| terrain.translucent | 7.91 | 15.9% | 1.0 |
| look.shadows | 7.65 | 15.4% | 14.0 |
| other | 5.37 | 10.8% | 0.96 |
| look.sky-rays | 3.9 | 7.9% | 2.0 |
| look.water | 3.7 | 7.4% | 4.0 |
| gui | 2.61 | 5.3% | 1.0 |
| look.frame-copy | 0.28 | 0.6% | 0.0 |
| sky | 0.23 | 0.5% | 3.0 |
| particles.draw | 0.23 | 0.5% | 1.0 |
| terrain.prepare | 0.17 | 0.3% | 0.0 |
| particles.tick | 0.03 | 0.1% | 0.0 |
| animation | 0.03 | 0.1% | 0.0 |
| particles.extract | 0.02 | 0.1% | 0.0 |
| terrain.far | 0.01 | 0.0% | 0.0 |

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.shader (1) | 33.39 → 34.83 (1.042) | 29.95 → 28.71 (0.959) | 21.51 → 21.11 (1.020) | 19.67 → 23.69 (1.205) | 7293.0 → 7780.0 (1.050) | 217762.0 → 217822.0 (1.000) | - |
| option.shader (2) | 34.15 → 52.58 (1.543) | 29.28 → 19.02 (0.648) | 16.85 → 12.98 (0.763) | 19.68 → 40.0 (2.033) | 7672.0 → 8072.0 (1.042) | 217792.0 → 218597.0 (1.004) | - |
| option.shader-water (1) with option.shader=1 | 33.7 → 35.71 (1.060) | 29.67 → 28.0 (0.944) | 16.92 → 16.27 (0.924) | 19.67 → 23.71 (1.205) | 7139.0 → 7286.0 (1.021) | 217772.0 → 217865.0 (1.000) | - |
| option.shader-plants (1) with option.shader=1 | 34.27 → 34.29 (0.997) | 29.18 → 29.16 (1.003) | 23.38 → 21.33 (0.920) | 23.68 → 23.68 (1.000) | 7778.0 → 7670.0 (1.021) | 217812.0 → 217812.0 (1.000) | - |
| option.shader-sky (1) with option.shader=1 | 34.27 → 34.25 (1.002) | 29.18 → 29.2 (0.998) | 21.95 → 22.13 (1.008) | 23.68 → 23.68 (1.000) | 7890.0 → 7445.0 (0.944) | 217812.0 → 217802.0 (1.000) | - |
| option.shader-shadows (1) with option.shader=2 | 39.7 → 45.77 (1.155) | 25.19 → 21.85 (0.866) | 19.24 → 16.91 (0.876) | 25.79 → 39.91 (1.548) | 7916.0 → 7448.0 (0.932) | 218037.0 → 218305.0 (1.001) | - |
| option.shader-reflections (1) with option.shader=2 | 44.28 → 52.55 (1.072) | 22.59 → 19.03 (0.932) | 16.48 → 12.89 (0.939) | 39.88 → 40.0 (1.001) | 7913.0 → 7995.0 (1.013) | 218251.0 → 218597.0 (1.001) | - |
| option.shader-rays (1) with option.shader=2 | 45.91 → 48.32 (1.051) | 21.78 → 20.7 (0.951) | 17.2 → 14.11 (0.841) | 38.91 → 39.94 (1.026) | 7324.0 → 7500.0 (1.024) | 218323.0 → 218420.0 (1.000) | - |
| ci.shadow-distance (64) with option.shader=2 | 53.06 → 55.19 (1.044) | 18.85 → 18.12 (0.958) | 12.28 → 12.62 (1.023) | 40.0 → 40.0 (1.000) | 7643.0 → 8052.0 (1.088) | 218621.0 → 218724.0 (1.000) | - |
| ci.shadow-distance (96) with option.shader=2 | 52.54 → 57.16 (1.086) | 19.03 → 17.5 (0.921) | 12.91 → 11.55 (0.912) | 40.0 → 40.0 (1.000) | 8022.0 → 7685.0 (0.965) | 218597.0 → 218806.0 (1.001) | - |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.shader (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader (2) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-water (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-plants (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-sky (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-shadows (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-reflections (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-rays (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| ci.shadow-distance (64) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| ci.shadow-distance (96) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### nether: profile (None frames, None ms per profiled frame, GPU waited for at each stage: None; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.light-glow (1) | 15.43 → 17.88 (1.145) | 64.79 → 55.94 (0.873) | 28.1 → 27.13 (0.968) | 18.29 → 19.97 (1.092) | 5531.0 → 8591.0 (1.649) | 168293.0 → 168361.0 (1.000) | 113.4 sections in fog/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.light-glow (1) | 78.73 → 76.8 | 147.22 → 143.62 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

## speed-full

### mobs: profile (250 frames, 32.05 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 7763 64-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| other | 9.06 | 28.3% | 1.64 |
| terrain.solid | 8.77 | 27.4% | 1.0 |
| terrain.cutout | 4.86 | 15.2% | 1.0 |
| features.Entity Model | 4.26 | 13.3% | 3.0 |
| gui | 3.27 | 10.2% | 1.0 |
| features.Shadow | 0.8 | 2.5% | 1.0 |
| features.Extended Block Model | 0.42 | 1.3% | 2.0 |
| sky | 0.33 | 1.0% | 3.0 |
| entities.submit | 0.12 | 0.4% | 0.0 |
| terrain.prepare | 0.11 | 0.4% | 0.0 |
| animation | 0.02 | 0.0% | 0.0 |
| terrain.translucent | 0.0 | 0.0% | 0.0 |
| terrain.far-upload | 0.0 | 0.0% | 0.0 |
| terrain.far | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 13.64

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.entity-distance (16) | 31.35 → 27.83 (0.893) | 31.9 → 35.94 (1.120) | 20.17 → 25.82 (1.148) | 13.63 → 13.55 (0.995) | 613578.0 → 216995.0 (0.354) | 168833.0 → 168721.0 (0.999) | 42.23 entities/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.entity-distance (16) | 71.17 → 71.17 | 79.0 → 79.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### lights: profile (335 frames, 23.92 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 7763 64-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 10.23 | 42.8% | 1.0 |
| other | 8.22 | 34.4% | 1.48 |
| gui | 3.3 | 13.8% | 4.0 |
| features.Item | 0.69 | 2.9% | 2.0 |
| features.Entity Model | 0.61 | 2.6% | 3.0 |
| sky | 0.54 | 2.3% | 3.0 |
| features.Flame | 0.18 | 0.7% | 1.0 |
| terrain.prepare | 0.05 | 0.2% | 0.0 |
| entities.submit | 0.05 | 0.2% | 0.0 |
| animation | 0.01 | 0.0% | 0.0 |
| light.updates | 0.01 | 0.0% | 0.0 |
| blockEntities.submit | 0.01 | 0.0% | 0.0 |
| terrain.cutout | 0.01 | 0.0% | 0.0 |
| terrain.translucent | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 15.48

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.dynamic-lights (1) | 22.39 → 22.56 (1.005) | 44.67 → 44.34 (0.995) | 32.47 → 27.5 (0.960) | 15.44 → 15.45 (1.001) | 33613.0 → 34157.0 (1.016) | 13968.0 → 13969.0 (1.000) | - |
| option.dynamic-lights (2) | 21.5 → 21.86 (1.009) | 46.51 → 45.74 (0.991) | 30.86 → 29.24 (0.907) | 15.43 → 15.43 (1.000) | 33611.0 → 34156.0 (1.016) | 13966.0 → 13967.0 (1.000) | - |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.dynamic-lights (1) | 25.0 → 25.0 | 3.0 → 3.0 | 0.0 → 0.0 |
| option.dynamic-lights (2) | 25.0 → 25.0 | 3.0 → 3.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### water_glass: profile (204 frames, 39.06 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 9.96 | 25.5% | 1.0 |
| other | 9.0 | 23.0% | 1.77 |
| terrain.cutout | 8.36 | 21.4% | 1.0 |
| terrain.translucent | 8.24 | 21.1% | 1.0 |
| gui | 2.77 | 7.1% | 1.0 |
| particles.draw | 0.23 | 0.6% | 1.0 |
| sky | 0.23 | 0.6% | 3.0 |
| terrain.prepare | 0.17 | 0.4% | 0.0 |
| animation | 0.03 | 0.1% | 0.0 |
| particles.extract | 0.02 | 0.1% | 0.0 |
| particles.tick | 0.02 | 0.0% | 0.0 |
| terrain.far | 0.01 | 0.0% | 0.0 |
| features.Particle | 0.01 | 0.0% | 0.0 |
| terrain.far-upload | 0.01 | 0.0% | 0.0 |

Draw calls per profiled frame: 9.77

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.simple-water (1) | 38.14 → 34.65 (0.920) | 26.22 → 28.86 (1.087) | 17.14 → 19.72 (1.051) | 9.76 → 9.69 (0.994) | 12007.0 → 12296.0 (1.024) | 238066.0 → 236586.0 (0.994) | - |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.simple-water (1) | 62.41 → 64.54 | 88.0 → 91.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### nether: profile (422 frames, 18.92 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 8.27 | 43.7% | 1.0 |
| other | 7.05 | 37.2% | 1.38 |
| gui | 2.6 | 13.8% | 1.0 |
| animation | 0.3 | 1.6% | 3.79 |
| terrain.prepare | 0.24 | 1.3% | 0.0 |
| terrain.cutout | 0.2 | 1.0% | 1.0 |
| particles.draw | 0.11 | 0.6% | 0.9 |
| features.Entity Model | 0.06 | 0.3% | 1.0 |
| particles.tick | 0.04 | 0.2% | 0.0 |
| blockEntities.submit | 0.03 | 0.2% | 0.0 |
| particles.extract | 0.02 | 0.1% | 0.0 |
| terrain.far | 0.01 | 0.0% | 0.0 |
| light.updates | 0.0 | 0.0% | 0.0 |
| terrain.translucent | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 10.07

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| approx.fog-sections (1) | 16.82 → 17.09 (0.993) | 59.45 → 58.52 (1.007) | 38.77 → 37.96 (0.954) | 9.17 → 9.67 (1.032) | 10951.0 → 10444.0 (0.924) | 465272.0 → 279178.0 (0.600) | 113.38 sections in fog/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| approx.fog-sections (1) | 87.67 → 80.21 | 263.0 → 150.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### spawn: profile (None frames, None ms per profiled frame, GPU waited for at each stage: None; CPU: Intel(R) Xeon(R) 6975P-C)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|

### spawn: profile with option.far-terrain=96 (85 frames, 93.19 ms per profiled frame)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.cutout | 30.68 | 32.9% | 1.0 |
| terrain.solid | 25.5 | 27.4% | 1.0 |
| terrain.far | 12.49 | 13.4% | 2.0 |
| terrain.translucent | 10.34 | 11.1% | 1.0 |
| other | 8.55 | 9.2% | 2.0 |
| gui | 2.56 | 2.7% | 1.0 |
| particles.draw | 1.4 | 1.5% | 1.09 |
| animation | 0.54 | 0.6% | 5.06 |
| terrain.prepare | 0.44 | 0.5% | 0.0 |
| sky | 0.29 | 0.3% | 3.0 |
| particles.tick | 0.27 | 0.3% | 0.0 |
| particles.extract | 0.11 | 0.1% | 0.0 |
| terrain.far-upload | 0.03 | 0.0% | 0.0 |
| features.Particle | 0.01 | 0.0% | 0.0 |
| light.updates | 0.01 | 0.0% | 0.0 |
| weather | 0.0 | 0.0% | 0.0 |

Far terrain (package 12c): on side, medians over the rounds; memory at each window's end

| chunks | frame ms off → on (on/off) | far quads/frame | far tiles drawn | tiles held | far vertices KB | far arenas (VRAM) KB | far samples (heap) KB | heap used MB off → on | sampling CPU ms/s |
|---|---|---|---|---|---|---|---|---|---|
| 96 | 81.17 → 93.43 (1.151) | 22449.0 | 179.0 | 505.0 | 2782.0 | 8192.0 | 3009.0 | 723.0 → 496.0 | 1.79 |
| 192 | 83.16 → 96.88 (1.168) | 26096.0 | 632.0 | 1914.0 | 3117.0 | 8192.0 | 4141.0 | 470.0 → 650.0 | 6.36 |
| 256 | 78.71 → 96.44 (1.210) | 28049.0 | 1086.0 | 3357.0 | 3299.0 | 8192.0 | 5010.0 | 757.0 → 526.0 | 8.1 |

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.far-terrain (96) | 81.17 → 93.43 (1.151) | 12.32 → 10.7 (0.869) | 9.72 → 8.55 (0.880) | 15.0 → 17.13 (1.142) | 276687.0 → 265242.0 (0.959) | 551396.0 → 569824.0 (1.034) | 15.28 sections under far terrain/frame |
| option.far-terrain (192) | 83.16 → 96.88 (1.168) | 12.03 → 10.32 (0.857) | 8.88 → 8.99 (0.998) | 15.0 → 17.0 (1.133) | 277518.0 → 266574.0 (0.961) | 553155.0 → 571807.0 (1.034) | 15.29 sections under far terrain/frame |
| option.far-terrain (256) | 78.71 → 96.44 (1.210) | 12.7 → 10.37 (0.827) | 11.26 → 8.53 (0.757) | 15.37 → 17.06 (1.121) | 261308.0 → 256452.0 (0.965) | 559780.0 → 578415.0 (1.034) | 15.29 sections under far terrain/frame |
| ci.far-no-cover (1) with option.far-terrain=96 | 89.25 → 92.34 (1.027) | 11.2 → 10.83 (0.974) | 10.12 → 10.06 (0.986) | 17.0 → 17.0 (0.995) | 261623.0 → 271174.0 (1.032) | 578641.0 → 609460.0 (1.052) | - |
| ci.far-cover-all (1) with option.far-terrain=96 | 91.38 → 91.22 (0.993) | 10.94 → 10.96 (1.007) | 9.99 → 9.74 (0.992) | 17.75 → 17.0 (0.967) | 262477.0 → 255480.0 (0.983) | 581060.0 → 557534.0 (0.960) | 30.56 sections under far terrain/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.far-terrain (96) | 21.54 → 24.31 | 67.0 → 79.0 | 0.0 → 0.0 |
| option.far-terrain (192) | 21.54 → 24.31 | 67.0 → 79.0 | 0.0 → 0.0 |
| option.far-terrain (256) | 22.88 → 25.53 | 73.0 → 85.0 | 0.0 → 0.0 |
| ci.far-no-cover (1) | 25.53 → 26.15 | 85.0 → 91.0 | 0.0 → 0.0 |
| ci.far-cover-all (1) | 25.53 → 25.47 | 85.0 → 81.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### flythrough: profile (62 frames, 127.55 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.cutout | 40.27 | 31.5% | 1.0 |
| terrain.solid | 34.94 | 27.3% | 1.0 |
| other | 23.05 | 18.0% | 3.84 |
| terrain.translucent | 18.88 | 14.8% | 1.0 |
| gui | 5.82 | 4.5% | 1.0 |
| animation | 2.81 | 2.2% | 5.08 |
| sky | 0.87 | 0.7% | 3.0 |
| light.updates | 0.7 | 0.6% | 0.0 |
| terrain.prepare | 0.59 | 0.5% | 0.0 |
| terrain.far | 0.02 | 0.0% | 0.0 |
| particles.tick | 0.01 | 0.0% | 0.0 |
| terrain.far-upload | 0.01 | 0.0% | 0.0 |
| particles.extract | 0.0 | 0.0% | 0.0 |
| weather | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 15.92

### flythrough: profile with option.far-terrain=96 (74 frames, 107.57 ms per profiled frame)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.cutout | 29.76 | 27.7% | 1.0 |
| terrain.solid | 27.5 | 25.6% | 1.0 |
| terrain.far | 17.47 | 16.2% | 2.0 |
| terrain.translucent | 14.75 | 13.7% | 1.0 |
| other | 12.62 | 11.7% | 3.77 |
| gui | 3.22 | 3.0% | 1.0 |
| animation | 1.06 | 1.0% | 5.07 |
| terrain.prepare | 0.55 | 0.5% | 0.0 |
| sky | 0.53 | 0.5% | 3.0 |
| terrain.far-upload | 0.06 | 0.1% | 0.0 |
| light.updates | 0.06 | 0.1% | 0.0 |
| particles.tick | 0.0 | 0.0% | 0.0 |
| weather | 0.0 | 0.0% | 0.0 |
| particles.extract | 0.0 | 0.0% | 0.0 |

Far terrain (package 12c): on side, medians over the rounds; memory at each window's end

| chunks | frame ms off → on (on/off) | far quads/frame | far tiles drawn | tiles held | far vertices KB | far arenas (VRAM) KB | far samples (heap) KB | heap used MB off → on | sampling CPU ms/s |
|---|---|---|---|---|---|---|---|---|---|
| 96 | 83.93 → 93.57 (1.115) | 40812.0 | 184.0 | 524.0 | 2361.0 | 4096.0 | 3223.0 | 532.0 → 503.0 | 30.67 |

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| approx.fog-sections (1) | 88.7 → 85.12 (0.954) | 11.27 → 11.75 (1.048) | 8.13 → 8.68 (1.104) | 15.62 → 15.89 (1.017) | 225766.0 → 224800.0 (0.923) | 686016.0 → 656685.0 (0.967) | 24.55 sections in fog/frame |
| approx.translucent-regions (1) | 83.84 → 83.98 (1.010) | 11.93 → 11.91 (0.990) | 8.85 → 8.62 (0.985) | 15.92 → 15.88 (0.997) | 208740.0 → 210882.0 (1.024) | 674276.0 → 687704.0 (1.026) | 25.02 sections in fog/frame |
| option.far-detail (6) | 83.29 → 62.96 (0.756) | 12.01 → 15.88 (1.322) | 9.08 → 11.04 (1.216) | 15.9 → 15.34 (0.967) | 220729.0 → 171314.0 (0.781) | 688803.0 → 481863.0 (0.717) | 33.03 sections in fog/frame, 205.68 cutout layers/frame |
| option.far-terrain (96) | 83.93 → 93.57 (1.115) | 11.91 → 10.69 (0.898) | 9.73 → 7.84 (0.806) | 15.8 → 17.79 (1.126) | 208455.0 → 321425.0 (1.553) | 665440.0 → 606491.0 (0.916) | 16.15 sections under far terrain/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| approx.fog-sections (1) | 16.41 → 16.61 | 66.46 → 63.44 | 0.0 → 0.0 |
| approx.translucent-regions (1) | 16.06 → 16.39 | 60.85 → 61.52 | 0.0 → 0.0 |
| option.far-detail (6) | 16.6 → 15.27 | 62.73 → 52.04 | 0.0 → 0.0 |
| option.far-terrain (96) | 16.19 → 19.01 | 61.27 → 75.39 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### spawn: profile (95 frames, 83.26 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.cutout | 31.11 | 37.4% | 1.0 |
| terrain.solid | 25.38 | 30.5% | 1.0 |
| terrain.translucent | 11.12 | 13.4% | 1.0 |
| other | 9.65 | 11.6% | 2.0 |
| gui | 2.71 | 3.3% | 1.0 |
| particles.draw | 1.4 | 1.7% | 1.0 |
| animation | 0.72 | 0.9% | 5.05 |
| terrain.prepare | 0.48 | 0.6% | 0.0 |
| sky | 0.31 | 0.4% | 3.0 |
| particles.tick | 0.22 | 0.3% | 0.0 |
| particles.extract | 0.11 | 0.1% | 0.0 |
| light.updates | 0.03 | 0.0% | 0.0 |
| terrain.far | 0.02 | 0.0% | 0.0 |
| terrain.far-upload | 0.01 | 0.0% | 0.0 |

Draw calls per profiled frame: 15.05

Far terrain (package 12c): on side, medians over the rounds; memory at each window's end

| chunks | frame ms off → on (on/off) | far quads/frame | far tiles drawn | tiles held | far vertices KB | far arenas (VRAM) KB | far samples (heap) KB | heap used MB off → on | sampling CPU ms/s |
|---|---|---|---|---|---|---|---|---|---|
| 64 | 80.12 → 94.86 (1.173) | 20809.0 | 89.0 | 237.0 | 2628.0 | 4096.0 | 2642.0 | 367.0 → 330.0 | 1.59 |
| 128 | 79.69 → 92.68 (1.163) | 24454.0 | 300.0 | 875.0 | 2965.0 | 8192.0 | 3515.0 | 366.0 → 366.0 | 2.6 |

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| approx.fog-sections (1) | 86.89 → 80.48 (0.923) | 11.51 → 12.43 (1.084) | 8.94 → 10.06 (1.076) | 15.0 → 15.0 (0.992) | 275022.0 → 266564.0 (0.955) | 598176.0 → 550903.0 (0.921) | 29.47 sections in fog/frame |
| ci.fog-unconfirmed (1) | 79.15 → 85.52 (1.082) | 12.63 → 11.69 (0.925) | 10.42 → 9.06 (0.885) | 15.0 → 15.0 (1.000) | 261766.0 → 261385.0 (0.999) | 551518.0 → 598834.0 (1.086) | - |
| option.opaque-leaves (1) | 79.77 → 63.76 (0.786) | 12.54 → 15.68 (1.273) | 9.83 → 11.81 (1.395) | 15.0 → 15.0 (1.000) | 262858.0 → 254835.0 (0.970) | 555520.0 → 441055.0 (0.794) | 29.37 sections in fog/frame |
| option.far-detail (4) | 78.31 → 60.38 (0.771) | 12.77 → 16.56 (1.297) | 10.39 → 12.87 (1.206) | 15.0 → 15.79 (1.010) | 264651.0 → 252555.0 (0.954) | 553304.0 → 363340.0 (0.657) | 29.35 sections in fog/frame, 156.89 cutout layers/frame |
| option.particle-distance (24) | 79.47 → 79.8 (1.002) | 12.58 → 12.53 (0.998) | 9.7 → 9.9 (1.031) | 15.0 → 15.0 (1.000) | 255232.0 → 138906.0 (0.541) | 554000.0 → 553915.0 (1.000) | 29.47 sections in fog/frame, 2450.0 particles dropped |
| option.particle-density (50) | 79.88 → 79.22 (0.996) | 12.52 → 12.62 (1.005) | 10.59 → 9.62 (0.913) | 15.0 → 15.0 (1.000) | 248327.0 → 153214.0 (0.631) | 554410.0 → 554207.0 (1.000) | 29.46 sections in fog/frame, 1804.0 particles dropped |
| option.look (1) | 79.8 → 54.74 (0.684) | 12.53 → 18.27 (1.462) | 10.55 → 13.54 (1.297) | 15.0 → 17.0 (1.133) | 255016.0 → 260016.0 (1.023) | 564901.0 → 562105.0 (0.995) | 29.32 sections in fog/frame |
| option.far-terrain (64) | 80.12 → 94.86 (1.173) | 12.48 → 10.54 (0.852) | 10.19 → 8.6 (0.840) | 15.0 → 17.0 (1.133) | 260705.0 → 258079.0 (0.998) | 566138.0 → 584787.0 (1.033) | 15.29 sections under far terrain/frame |
| option.far-terrain (128) | 79.69 → 92.68 (1.163) | 12.55 → 10.79 (0.860) | 10.21 → 9.03 (0.930) | 15.0 → 17.4 (1.148) | 259593.0 → 246447.0 (0.947) | 566820.0 → 585317.0 (1.033) | 15.28 sections under far terrain/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| approx.fog-sections (1) | 22.06 → 21.54 | 75.0 → 67.0 | 0.0 → 0.0 |
| ci.fog-unconfirmed (1) | 21.54 → 22.06 | 67.0 → 75.0 | 0.0 → 0.0 |
| option.opaque-leaves (1) | 21.51 → 21.86 | 67.0 → 68.0 | 0.0 → 0.0 |
| option.far-detail (4) | 21.54 → 21.22 | 67.0 → 66.0 | 0.0 → 0.0 |
| option.particle-distance (24) | 21.54 → 21.54 | 67.0 → 67.0 | 0.0 → 0.0 |
| option.particle-density (50) | 21.54 → 21.54 | 67.0 → 67.0 | 0.0 → 0.0 |
| option.look (1) | 22.98 → 22.67 | 74.0 → 73.0 | 0.0 → 0.0 |
| option.far-terrain (64) | 22.98 → 25.6 | 74.0 → 86.0 | 0.0 → 0.0 |
| option.far-terrain (128) | 22.98 → 25.6 | 74.0 → 86.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### block_entities: profile (496 frames, 16.19 ms per profiled frame, GPU waited for at each stage: True; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| other | 6.66 | 41.1% | 1.32 |
| terrain.solid | 4.79 | 29.6% | 1.0 |
| gui | 2.5 | 15.4% | 1.0 |
| features.Entity Model | 1.35 | 8.3% | 12.0 |
| sky | 0.38 | 2.3% | 3.0 |
| features.Text | 0.13 | 0.8% | 1.0 |
| terrain.cutout | 0.12 | 0.8% | 1.0 |
| particles.draw | 0.12 | 0.7% | 1.0 |
| blockEntities.submit | 0.07 | 0.4% | 0.0 |
| terrain.prepare | 0.04 | 0.2% | 0.0 |
| particles.extract | 0.01 | 0.1% | 0.0 |
| animation | 0.01 | 0.0% | 0.0 |
| light.updates | 0.01 | 0.0% | 0.0 |
| terrain.far-upload | 0.0 | 0.0% | 0.0 |

Draw calls per profiled frame: 21.32

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.block-entity-distance (12) | 15.05 → 15.11 (0.972) | 66.43 → 66.18 (1.029) | 45.67 → 35.1 (0.794) | 21.3 → 16.3 (0.765) | 94947.0 → 47609.0 (0.497) | 3998.0 → 3998.0 (1.000) | 18.05 block entities/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.block-entity-distance (12) | 0.0 → 0.0 | 0.0 → 0.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### spawn: profile (None frames, None ms per profiled frame, GPU waited for at each stage: None; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| ci.far-old-mesh (1) with option.far-terrain=96 | 119.35 → 129.01 (1.089) | 8.38 → 7.75 (0.918) | 6.88 → 6.74 (0.979) | 17.37 → 17.03 (0.993) | 260042.0 → 276751.0 (1.041) | 573193.0 → 580628.0 (1.002) | 15.39 sections under far terrain/frame |
| ci.far-box-trees (1) with option.far-terrain=96 | 117.47 → 117.6 (1.004) | 8.51 → 8.5 (0.996) | 6.46 → 7.48 (1.105) | 17.0 → 18.0 (1.018) | 271717.0 → 273638.0 (1.019) | 581052.0 → 581086.0 (1.000) | 15.36 sections under far terrain/frame |
| ci.far-full-trees (1) with option.far-terrain=96 | 115.99 → 117.51 (1.013) | 8.62 → 8.51 (0.988) | 7.29 → 7.26 (0.988) | 17.28 → 17.52 (1.012) | 266960.0 → 287491.0 (1.061) | 582252.0 → 582378.0 (1.000) | 15.36 sections under far terrain/frame |
| ci.far-no-structures (1) with option.far-terrain=96 | 118.64 → 118.18 (1.000) | 8.43 → 8.46 (1.000) | 7.04 → 6.83 (0.990) | 17.1 → 17.0 (1.014) | 271231.0 → 274870.0 (1.034) | 584330.0 → 584225.0 (1.000) | 15.36 sections under far terrain/frame |
| ci.far-old-look (1) with option.far-terrain=96 | 116.8 → 117.92 (1.003) | 8.56 → 8.48 (0.997) | 7.26 → 6.88 (0.993) | 17.05 → 17.0 (1.005) | 249134.0 → 266217.0 (1.071) | 585840.0 → 586724.0 (1.000) | 15.36 sections under far terrain/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| ci.far-old-mesh (1) | 24.31 → 25.53 | 79.0 → 85.0 | 0.0 → 0.0 |
| ci.far-box-trees (1) | 25.53 → 25.53 | 85.0 → 85.0 | 0.0 → 0.0 |
| ci.far-full-trees (1) | 25.53 → 25.53 | 85.0 → 85.0 | 0.0 → 0.0 |
| ci.far-no-structures (1) | 25.53 → 25.53 | 85.0 → 85.0 | 0.0 → 0.0 |
| ci.far-old-look (1) | 25.53 → 25.53 | 85.0 → 85.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### water_glass: profile (None frames, None ms per profiled frame, GPU waited for at each stage: None; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|

### water_glass: profile with option.shader=2 (156 frames, 50.95 ms per profiled frame)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|
| terrain.solid | 9.46 | 18.6% | 1.0 |
| terrain.translucent | 7.96 | 15.6% | 1.0 |
| terrain.cutout | 7.7 | 15.1% | 1.0 |
| look.shadows | 7.51 | 14.7% | 3.0 |
| other | 7.5 | 14.7% | 1.99 |
| look.sky-rays | 3.85 | 7.6% | 2.0 |
| look.water | 3.59 | 7.1% | 1.0 |
| gui | 2.56 | 5.0% | 1.0 |
| particles.draw | 0.2 | 0.4% | 1.0 |
| sky | 0.19 | 0.4% | 3.0 |
| look.frame-copy | 0.17 | 0.3% | 0.0 |
| terrain.prepare | 0.16 | 0.3% | 0.0 |
| particles.tick | 0.03 | 0.1% | 0.0 |
| animation | 0.03 | 0.1% | 0.0 |
| particles.extract | 0.02 | 0.0% | 0.0 |
| features.Particle | 0.01 | 0.0% | 0.0 |

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.shader (1) | 39.66 → 41.99 (1.057) | 25.22 → 23.81 (0.946) | 14.83 → 14.66 (1.018) | 9.79 → 10.83 (1.107) | 12185.0 → 12068.0 (0.999) | 238137.0 → 238247.0 (1.000) | - |
| option.shader (2) | 35.17 → 48.8 (1.386) | 28.43 → 20.49 (0.722) | 20.9 → 15.44 (0.744) | 9.7 → 15.96 (1.646) | 12104.0 → 12790.0 (1.072) | 237926.0 → 238578.0 (1.003) | - |
| option.shader-water (1) with option.shader=1 | 34.72 → 36.7 (1.059) | 28.8 → 27.25 (0.944) | 20.65 → 20.9 (1.012) | 9.69 → 10.74 (1.107) | 12551.0 → 12014.0 (0.986) | 237914.0 → 237999.0 (1.000) | - |
| option.shader-plants (1) with option.shader=1 | 36.44 → 36.68 (1.010) | 27.44 → 27.26 (0.991) | 21.55 → 20.79 (0.965) | 10.73 → 10.73 (1.000) | 11745.0 → 12432.0 (1.038) | 237987.0 → 237987.0 (1.000) | - |
| option.shader-sky (1) with option.shader=1 | 36.45 → 36.35 (1.004) | 27.44 → 27.51 (0.995) | 20.8 → 20.95 (1.007) | 10.72 → 10.73 (1.001) | 12410.0 → 12865.0 (0.973) | 237974.0 → 237987.0 (1.000) | - |
| option.shader-shadows (1) with option.shader=2 | 41.97 → 47.9 (1.146) | 23.83 → 20.88 (0.873) | 18.04 → 16.18 (0.897) | 12.83 → 15.95 (1.243) | 12201.0 → 11868.0 (0.986) | 238247.0 → 238534.0 (1.001) | - |
| option.shader-reflections (1) with option.shader=2 | 46.3 → 47.92 (1.036) | 21.6 → 20.87 (0.965) | 16.38 → 16.23 (0.980) | 15.92 → 15.94 (1.001) | 12413.0 → 11913.0 (0.972) | 238470.0 → 238534.0 (1.000) | - |
| option.shader-rays (1) with option.shader=2 | 46.61 → 48.11 (1.035) | 21.46 → 20.78 (0.966) | 16.5 → 16.64 (1.008) | 14.93 → 15.96 (1.069) | 12438.0 → 12631.0 (1.006) | 238470.0 → 238556.0 (1.000) | - |
| ci.shadow-distance (64) with option.shader=2 | 47.87 → 49.61 (1.041) | 20.89 → 20.16 (0.961) | 15.91 → 14.96 (0.895) | 15.95 → 15.97 (1.001) | 12267.0 → 12490.0 (1.014) | 238534.0 → 238625.0 (1.000) | - |
| ci.shadow-distance (96) with option.shader=2 | 47.75 → 50.8 (1.063) | 20.94 → 19.69 (0.941) | 16.73 → 14.65 (0.863) | 15.94 → 15.99 (1.003) | 12550.0 → 12338.0 (0.984) | 238534.0 → 238673.0 (1.001) | - |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.shader (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader (2) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-water (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-plants (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-sky (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-shadows (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-reflections (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| option.shader-rays (1) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| ci.shadow-distance (64) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |
| ci.shadow-distance (96) | 62.41 → 62.41 | 88.0 → 88.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

### nether: profile (None frames, None ms per profiled frame, GPU waited for at each stage: None; CPU: AMD EPYC 9V74 80-Core Processor)

| stage | ms/frame | share | draws/frame |
|---|---|---|---|

| switch (on value) | frame ms off → on | fps off → on | 1% low off → on | draws/frame | upload B/frame | terrain triangles/frame | left out (on) |
|---|---|---|---|---|---|---|---|
| option.light-glow (1) | 16.45 → 17.99 (1.102) | 60.8 → 55.59 (0.908) | 42.87 → 35.1 (0.931) | 9.31 → 10.84 (1.148) | 9576.0 → 11697.0 (1.258) | 279109.0 → 279180.0 (1.000) | 113.41 sections in fog/frame |

| switch (on value) | occlusion culled % off → on | sections culled/frame off → on | still frames drawn in full off → on |
|---|---|---|---|
| option.light-glow (1) | 80.21 → 80.21 | 150.0 → 150.0 | 0.0 → 0.0 |

Speed hooks: FogRendererMixin applied, LightUpdatesProfileMixin applied, ParticleAccessor applied, ParticleEngineSpeedMixin applied

## Gates (ci/speed-gates.json)

| setting | scene | run | metric | value | limit | |
|---|---|---|---|---|---|---|
| approx.fog-sections | spawn | speed-old | sectionsInFogPerFrame (on) | 29.47 | >= 10 | ok |
| approx.fog-sections | spawn | speed-full | sectionsInFogPerFrame (on) | 29.47 | >= 10 | ok |
| approx.fog-sections | spawn | speed-old | terrainTrianglesPerFrame on/off | 0.9288 (rounds 0.9283, 0.9284, 0.929, 0.9291, 0.93) | <= 0.96 | ok |
| approx.fog-sections | spawn | speed-full | terrainTrianglesPerFrame on/off | 0.9209 (rounds 0.9203, 0.9207, 0.9209, 0.9213, 0.9221) | <= 0.96 | ok |
| approx.fog-sections | spawn | speed-old | frameMsAvg on/off | 0.9518 (rounds 0.9193, 0.9268, 0.9523, 0.977, 1.0142) | <= 1.0 | ok |
| approx.fog-sections | spawn | speed-full | frameMsAvg on/off | 0.9226 (rounds 0.8717, 0.9087, 0.9262, 0.9331, 0.9605) | <= 1.0 | ok |
| approx.fog-sections | flythrough | speed-old | sectionsInFogPerFrame (on) | 19.42 | >= 5 | ok |
| approx.fog-sections | flythrough | speed-full | sectionsInFogPerFrame (on) | 24.55 | >= 5 | ok |
| ci.fog-unconfirmed | spawn | speed-old | sectionsInFogPerFrame (on) | 0.0 | <= 0 | ok |
| ci.fog-unconfirmed | spawn | speed-full | sectionsInFogPerFrame (on) | 0.0 | <= 0 | ok |
| approx.translucent-regions | flythrough | speed-old | drawCallsPerFrame on/off | 0.7397 (rounds 0.7272, 0.7346, 0.7412, 0.7432, 0.7442) | <= 0.95 | ok |
| approx.translucent-regions | flythrough | speed-old | frameMsAvg on/off | 0.9922 (rounds 0.9819, 0.989, 0.9907, 0.9969, 1.0026) | <= 1.03 | ok |
| approx.fog-sections | nether | speed-old | sectionsInFogPerFrame (on) | 113.44 | >= 50 | ok |
| approx.fog-sections | nether | speed-full | sectionsInFogPerFrame (on) | 113.38 | >= 50 | ok |
| approx.fog-sections | nether | speed-old | terrainTrianglesPerFrame on/off | 0.618 (rounds 0.618, 0.618, 0.6181, 0.6181, 0.6182) | <= 0.8 | ok |
| approx.fog-sections | nether | speed-full | terrainTrianglesPerFrame on/off | 0.6 (rounds 0.6, 0.6, 0.6, 0.6001, 0.6001) | <= 0.8 | ok |
| option.dynamic-lights | lights | speed-old | frameMsAvg on/off | 1.0277 (rounds 0.9852, 1.0182, 1.0312, 1.0336, 1.0722) | <= 1.05 | ok |
| option.look | spawn | speed-old | frameMsAvg on/off | 0.6422 (rounds 0.6268, 0.629, 0.6475, 0.6505, 0.6689) | <= 1.0 | ok |
| option.far-terrain | spawn | speed-old | frameMsAvg on/off | 1.143 (rounds 1.1159, 1.143, 1.1922) | <= 1.22 | ok |
| option.far-terrain | spawn | speed-old | frameMsAvg on/off | 1.1587 (rounds 1.1371, 1.1587, 1.177) | <= 1.22 | ok |
| option.far-terrain | flythrough | speed-old | farCpuMsPerSecond (on) | 9.25 | <= 850 | ok |
| option.far-terrain | flythrough | speed-full | farCpuMsPerSecond (on) | 30.67 | <= 850 | ok |
| option.shader | water_glass | speed-old | frameMsAvg on/off | 1.0423 (rounds 0.748, 1.028, 1.0425, 1.0459, 1.0469, 1.0482, 1.0539) | <= 1.1 | ok |
| option.shader | water_glass | speed-old | frameMsAvg on/off | 1.5431 (rounds 1.5013, 1.5202, 1.5397, 1.5467, 1.5534, 1.5556, 1.5938) | <= 1.6 | ok |
| option.shader | water_glass | speed-full | frameMsAvg on/off | 1.3863 (rounds 1.3452, 1.373, 1.3821, 1.3864, 1.3901, 1.3999, 1.4169) | <= 1.6 | ok |

## Speed failures

none

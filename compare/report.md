# Quicksilver CI comparison

**passed**

## Suite core

- vanilla-a: backend `OpenGL` drivers `4.5 (Core Profile) Mesa 26.0.8-1ubuntu0.3`
- vanilla-b: backend `OpenGL` drivers `4.5 (Core Profile) Mesa 26.0.8-1ubuntu0.3`
- vanilla-old: backend `OpenGL` drivers `3.3 (Core Profile) Mesa 26.0.8-1ubuntu0.3`
- vanilla-vk: backend `Vulkan` drivers `1.4.335 llvmpipe Mesa 26.0.8-1ubuntu0.3 (LLVM 21.1.8)`
- quicksilver-full: backend `OpenGL` drivers `4.5 (Core Profile) Mesa 26.0.8-1ubuntu0.3`
  - probe: `gpuVendor="Mesa" renderer="llvmpipe (LLVM 21.1.8, 256 bits)" driver="Mesa 26.0.8-1ubuntu0.3" gl=4.5 backend=OpenGL os="Linux 7.0.0-1020-azure amd64" windowSystem=X11 cpuCores=4 GL_ARB_multi_draw_indirect=yes GL_ARB_buffer_storage=yes deviceType=CPU vanilla.multiDrawIndirect=yes vanilla.persistentMapping=yes vanilla.mdiKnownIssues=no`
- quicksilver-old: backend `OpenGL` drivers `3.3 (Core Profile) Mesa 26.0.8-1ubuntu0.3`
  - probe: `gpuVendor="Mesa" renderer="llvmpipe (LLVM 21.1.8, 256 bits)" driver="Mesa 26.0.8-1ubuntu0.3" gl=3.3 backend=OpenGL os="Linux 7.0.0-1020-azure amd64" windowSystem=X11 cpuCores=4 GL_ARB_multi_draw_indirect=no GL_ARB_buffer_storage=no deviceType=CPU vanilla.multiDrawIndirect=no vanilla.persistentMapping=no vanilla.mdiKnownIssues=yes`
- quicksilver-vk: backend `Vulkan` drivers `1.4.335 llvmpipe Mesa 26.0.8-1ubuntu0.3 (LLVM 21.1.8)`
  - probe: `gpuVendor="0x10005" renderer="llvmpipe (LLVM 21.1.8, 256 bits)" driver="1.4.335 llvmpipe Mesa 26.0.8-1ubuntu0.3 (LLVM 21.1.8)" gl=n/a backend=Vulkan os="Linux 7.0.0-1020-azure amd64" windowSystem=X11 cpuCores=4 GL_ARB_multi_draw_indirect=n/a GL_ARB_buffer_storage=n/a deviceType=CPU vanilla.multiDrawIndirect=yes vanilla.persistentMapping=yes vanilla.mdiKnownIssues=no`
- quicksilver-2p-old: backend `OpenGL` drivers `3.3 (Core Profile) Mesa 26.0.8-1ubuntu0.3`
  - probe: `gpuVendor="Mesa" renderer="llvmpipe (LLVM 21.1.8, 256 bits)" driver="Mesa 26.0.8-1ubuntu0.3" gl=3.3 backend=OpenGL os="Linux 7.0.0-1020-azure amd64" windowSystem=X11 cpuCores=4 GL_ARB_multi_draw_indirect=no GL_ARB_buffer_storage=no deviceType=CPU vanilla.multiDrawIndirect=no vanilla.persistentMapping=no vanilla.mdiKnownIssues=yes`
- measure-full: backend `OpenGL` drivers `4.5 (Core Profile) Mesa 26.0.8-1ubuntu0.3`
  - probe: `gpuVendor="Mesa" renderer="llvmpipe (LLVM 21.1.8, 256 bits)" driver="Mesa 26.0.8-1ubuntu0.3" gl=4.5 backend=OpenGL os="Linux 7.0.0-1020-azure amd64" windowSystem=X11 cpuCores=4 GL_ARB_multi_draw_indirect=yes GL_ARB_buffer_storage=yes deviceType=CPU vanilla.multiDrawIndirect=yes vanilla.persistentMapping=yes vanilla.mdiKnownIssues=no`
- measure-old: backend `OpenGL` drivers `3.3 (Core Profile) Mesa 26.0.8-1ubuntu0.3`
  - probe: `gpuVendor="Mesa" renderer="llvmpipe (LLVM 21.1.8, 256 bits)" driver="Mesa 26.0.8-1ubuntu0.3" gl=3.3 backend=OpenGL os="Linux 7.0.0-1020-azure amd64" windowSystem=X11 cpuCores=4 GL_ARB_multi_draw_indirect=no GL_ARB_buffer_storage=no deviceType=CPU vanilla.multiDrawIndirect=no vanilla.persistentMapping=no vanilla.mdiKnownIssues=yes`
- measure-vk: backend `Vulkan` drivers `1.4.335 llvmpipe Mesa 26.0.8-1ubuntu0.3 (LLVM 21.1.8)`
  - probe: `gpuVendor="0x10005" renderer="llvmpipe (LLVM 21.1.8, 256 bits)" driver="1.4.335 llvmpipe Mesa 26.0.8-1ubuntu0.3 (LLVM 21.1.8)" gl=n/a backend=Vulkan os="Linux 7.0.0-1020-azure amd64" windowSystem=X11 cpuCores=4 GL_ARB_multi_draw_indirect=n/a GL_ARB_buffer_storage=n/a deviceType=CPU vanilla.multiDrawIndirect=yes vanilla.persistentMapping=yes vanilla.mdiKnownIssues=no`

GPU error messages in the client logs (Quicksilver run / vanilla run of the same profile):

- full: 0 / 0
- old-gpu: 0 / 0
- vulkan: 0 / 0
- old-gpu-2p: 0 / 0

Picture (package L): % of pixels over 8/255 against the profile's vanilla run. A Quicksilver run fails over the shot's approximation limit (ci/approx-limits.json), a measure run (vanilla stand-in) over its noise limit (ci/pixel-limits.json).

| scene | noise (vanilla a/b) % | noise limit % | approximation limit % | full % | old-GPU % | Vulkan % | old-GPU two-phase % |
|---|---|---|---|---|---|---|---|
| spawn | 0.2857 | 0.9 | 0.89 | 0.4238 | 0.4246 | 0.038 | 0.2839 |
| flythrough | 0.0002 | 0.3 | 0.003 | 0.0012 | 0.0013 | 0.0015 | 0.001 |
| water_glass | 0.0041 | 0.3 | 0.012 | 0.0048 | 0.0034 | 0.0037 | 0.0033 |
| nether | 0.0025 | 0.3 | 0.0715 | 0.0028 | 0.0046 | 0.0003 | 0.0046 |
| mobs | 0.0 | 0.4 | 0.001 | 0.0001 | 0.0001 | 0.0001 | 0.0001 |
| mobs.far | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| outline | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| outline.bare | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion | 0.2013 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.x2297 | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.x2305 | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.x2309 | 0.0 | 0.3 | 0.002 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.open | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.closed | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_x2300 | 0.0 | 0.3 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_x2297 | 0.0 | 0.3 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_x2305 | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_x2309 | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_open | 0.0 | 0.3 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_corner | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_corner.x-2944 | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_corner.x-2930 | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_corner.x-2916 | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| translucent_move | 0.0001 | 0.3 | 0.001 | 0.0002 | 0.0 | 0.0 | 0.0 |
| translucent_move.x2404 | 0.0001 | 0.3 | 0.001 | 0.0003 | 0.0003 | 0.0004 | 0.0003 |
| translucent_move.x2414 | 0.0 | 0.3 | 0.001 | 0.0002 | 0.0001 | 0.0001 | 0.0001 |
| translucent_move.x2424 | 0.0001 | 0.3 | 0.001 | 0.0002 | 0.0001 | 0.0002 | 0.0001 |
| translucent_move.low | 0.001 | 0.3 | 0.004 | 0.0015 | 0.0011 | 0.0014 | 0.0013 |
| translucent_move.back | 0.0001 | 0.3 | 0.001 | 0.0002 | 0.0 | 0.0003 | 0.0001 |
| translucent_move.bare_back | 0.0001 | 0.3 | 0.001 | 0.0 | 0.0001 | 0.0003 | 0.0001 |
| water_glass_oit | 0.0059 | 0.3 | 0.012 | 0.0056 | 0.0046 | 0.004 | 0.0044 |
| translucent_move_oit | 0.0002 | 0.3 | 0.001 | 0.0001 | 0.0 | 0.0002 | 0.0 |
| translucent_move_oit.x2404 | 0.0002 | 0.3 | 0.002 | 0.0004 | 0.0002 | 0.0002 | 0.0002 |
| translucent_move_oit.x2414 | 0.0001 | 0.3 | 0.001 | 0.0005 | 0.0002 | 0.0002 | 0.0002 |
| translucent_move_oit.x2424 | 0.0002 | 0.3 | 0.001 | 0.0003 | 0.0002 | 0.0001 | 0.0003 |
| translucent_move_oit.low | 0.0008 | 0.3 | 0.004 | 0.0015 | 0.0013 | 0.0015 | 0.0012 |
| translucent_move_oit.back | 0.0 | 0.3 | 0.001 | 0.0 | 0.0 | 0.0001 | 0.0001 |
| translucent_move_oit.bare_back | 0.0 | 0.3 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| flat_plants | 0.0 | 0.3 | 0.046 | 0.0186 | 0.0186 | 0.0188 | 0.0186 |
| renderer_off | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| particles | 0.0 | 0.25 | 0.0008 | 0.0 | 0.0 | 0.0 | 0.0 |
| particles.bare | 0.0 | 0.25 | 0.0008 | 0.0 | 0.0 | 0.0 | 0.0 |
| animation | 0.0 | 0.25 | 0.001 | 0.0001 | 0.0001 | 0.0001 | 0.0001 |
| animation.behind | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| animation.front | 0.0 | 0.25 | 0.001 | 0.0001 | 0.0001 | 0.0001 | 0.0001 |
| animated_items | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |
| block_entities | 0.0105 | 0.3 | 0.049 | 0.0176 | 0.0353 | 0.011 | 0.0171 |
| block_entities.chest_open | 0.009 | 0.3 | 0.0455 | 0.0091 | 0.0082 | 0.0107 | 0.0037 |
| block_entities.sign_edit | 0.0144 | 0.3 | 0.0515 | 0.0139 | 0.0232 | 0.0113 | 0.0201 |
| block_entities.closed | 0.0109 | 0.3 | 0.049 | 0.0043 | 0.0089 | 0.0058 | 0.0186 |
| lights | 0.0 | 0.25 | 0.001 | 0.0 | 0.0 | 0.0 | 0.0 |

Strict picture (reported only): pixels where all four vanilla runs agree exactly but the Quicksilver run differs by more than 2/255 (in brackets: differs at all):

| scene | vanilla runs agree on % of pixels | full | old-GPU | Vulkan | old-GPU two-phase |
|---|---|---|---|---|---|
| spawn | 92.78 | 146 (588) | 210 (702) | 148 (641) | 273 (765) |
| flythrough | 97.29 | 48 (307) | 51 (310) | 52 (306) | 48 (307) |
| water_glass | 95.8 | 18 (2693) | 18 (2693) | 13 (2770) | 19 (2694) |
| nether | 99.41 | 3 (454) | 3 (454) | 3 (466) | 3 (454) |
| mobs | 99.39 | 1 (1) | 1 (1) | 2 (2) | 1 (1) |
| mobs.far | 99.83 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| outline | 98.18 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| outline.bare | 98.19 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion | 95.69 | 0 (55) | 0 (55) | 0 (55) | 0 (55) |
| occlusion_move | 99.16 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.x2297 | 98.95 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.x2305 | 98.98 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.x2309 | 99.15 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.open | 98.56 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.closed | 98.93 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.bare_x2300 | 98.9 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.bare_x2297 | 98.93 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.bare_x2305 | 98.97 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.bare_x2309 | 99.12 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_move.bare_open | 98.51 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_corner | 95.88 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_corner.x-2944 | 95.56 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_corner.x-2930 | 93.71 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| occlusion_corner.x-2916 | 94.0 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| translucent_move | 96.92 | 2 (78) | 1 (77) | 2 (70) | 1 (77) |
| translucent_move.x2404 | 95.93 | 3 (96) | 4 (97) | 4 (85) | 5 (98) |
| translucent_move.x2414 | 95.86 | 5 (92) | 3 (90) | 1 (85) | 2 (91) |
| translucent_move.x2424 | 96.74 | 1 (69) | 1 (68) | 2 (63) | 1 (69) |
| translucent_move.low | 96.12 | 18 (23) | 12 (18) | 16 (18) | 14 (19) |
| translucent_move.back | 96.92 | 2 (78) | 3 (79) | 4 (72) | 2 (78) |
| translucent_move.bare_back | 96.89 | 1 (77) | 1 (78) | 4 (72) | 1 (78) |
| water_glass_oit | 95.8 | 22 (2697) | 16 (2691) | 19 (2775) | 19 (2694) |
| translucent_move_oit | 96.92 | 1 (77) | 1 (77) | 2 (70) | 2 (78) |
| translucent_move_oit.x2404 | 95.93 | 3 (96) | 4 (97) | 4 (85) | 3 (96) |
| translucent_move_oit.x2414 | 95.86 | 3 (91) | 3 (91) | 2 (86) | 3 (90) |
| translucent_move_oit.x2424 | 96.74 | 4 (71) | 1 (68) | 1 (62) | 2 (69) |
| translucent_move_oit.low | 96.12 | 14 (20) | 20 (26) | 14 (16) | 16 (21) |
| translucent_move_oit.back | 96.92 | 1 (77) | 1 (77) | 2 (70) | 2 (78) |
| translucent_move_oit.bare_back | 96.89 | 2 (79) | 2 (78) | 1 (69) | 2 (78) |
| flat_plants | 98.22 | 185 (7374) | 185 (7374) | 180 (7293) | 185 (7374) |
| renderer_off | 99.2 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| particles | 99.99 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| particles.bare | 99.99 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| animation | 99.63 | 1 (3) | 1 (3) | 1 (3) | 1 (3) |
| animation.behind | 99.74 | 0 (2) | 0 (2) | 0 (1) | 0 (2) |
| animation.front | 99.63 | 1 (3) | 1 (3) | 1 (3) | 1 (3) |
| animated_items | 98.9 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |
| block_entities | 98.23 | 130 (914) | 206 (990) | 48 (853) | 44 (828) |
| block_entities.chest_open | 98.29 | 49 (833) | 50 (834) | 26 (831) | 8 (792) |
| block_entities.sign_edit | 98.28 | 127 (914) | 83 (870) | 97 (905) | 53 (840) |
| block_entities.closed | 98.24 | 20 (807) | 57 (844) | 36 (844) | 146 (933) |
| lights | 98.89 | 0 (0) | 0 (0) | 0 (0) | 0 (0) |

Far entity LOD (on) against its stored references, % of pixels over 8/255; last column: against vanilla's picture of the same view (LOD off), reported only:

| shot | profile | reference % | limit % | vanilla % |
|---|---|---|---|---|
| mobs.far_lod | full | 0.0073 | 0.25 | 0.0 |
| mobs.far_lod | old-GPU | 0.0073 | 0.25 | 0.0 |
| mobs.far_lod | Vulkan | 0.0087 | 0.25 | 0.0 |
| mobs.far_lod | old-GPU two-phase | 0.0073 | 0.25 | 0.0 |

Dynamic lights (on) against their stored references, % of pixels over 8/255; last column: against the same run's unlit shot of the view (at least 0.5%):

| shot | profile | reference % | limit % | unlit % |
|---|---|---|---|---|
| lights.all_fast | full | 0.0 | 0.001 | 71.1841 |
| lights.all_fast | old-GPU | 0.0 | 0.001 | 71.1841 |
| lights.all_fast | Vulkan | 0.0001 | 0.001 | 71.1835 |
| lights.all_fast | old-GPU two-phase | 0.0 | 0.001 | 71.1841 |
| lights.all_fancy | full | 0.0 | 0.001 | 75.2899 |
| lights.all_fancy | old-GPU | 0.0 | 0.001 | 75.2899 |
| lights.all_fancy | Vulkan | 0.0002 | 0.001 | 75.2892 |
| lights.all_fancy | old-GPU two-phase | 0.0 | 0.001 | 75.2899 |
| lights.torch | full | 0.0 | 0.001 | 48.2387 |
| lights.torch | old-GPU | 0.0 | 0.001 | 48.2387 |
| lights.torch | Vulkan | 0.0001 | 0.001 | 48.2389 |
| lights.torch | old-GPU two-phase | 0.0 | 0.001 | 48.2387 |
| lights.mob | full | 0.0 | 0.001 | 56.0066 |
| lights.mob | old-GPU | 0.0 | 0.001 | 56.0066 |
| lights.mob | Vulkan | 0.0 | 0.001 | 56.0069 |
| lights.mob | old-GPU two-phase | 0.0 | 0.001 | 56.0066 |
| lights.lantern | full | 0.0 | 0.001 | 50.4322 |
| lights.lantern | old-GPU | 0.0 | 0.001 | 50.4322 |
| lights.lantern | Vulkan | 0.0 | 0.001 | 50.432 |
| lights.lantern | old-GPU two-phase | 0.0 | 0.001 | 50.4322 |
| lights.arrow | full | 0.0 | 0.001 | 24.6267 |
| lights.arrow | old-GPU | 0.0 | 0.001 | 24.6267 |
| lights.arrow | Vulkan | 0.0 | 0.001 | 24.6285 |
| lights.arrow | old-GPU two-phase | 0.0 | 0.001 | 24.6267 |

Pixel art look against its stored references, % of pixels over 8/255; then against the scene's Normal shot (at least 5.0% for <scene>.pixel); outline check (spawn.pixel_outline): dark pixels on the flat floor (at most 0) / outline pixels around the block of its box's perimeter (at least 0.5x):

| shot | profile | reference % | limit % | Normal % | outline |
|---|---|---|---|---|---|
| spawn.pixel | full | 0.1068 | 0.299 | 92.5047 |  |
| spawn.pixel | old-GPU | 0.1139 | 0.299 | 92.5762 |  |
| spawn.pixel | Vulkan | 0.124 | 0.299 | 92.5527 |  |
| spawn.pixel | old-GPU two-phase | 0.1286 | 0.299 | 92.5123 |  |
| spawn.pixel_outline | full | 0.0 | 0.001 | 99.9769 | 0 / 1022 of 250 |
| spawn.pixel_outline | old-GPU | 0.0 | 0.001 | 99.9769 | 0 / 1022 of 250 |
| spawn.pixel_outline | Vulkan | 0.0 | 0.001 | 99.9772 | 0 / 1022 of 250 |
| spawn.pixel_outline | old-GPU two-phase | 0.0 | 0.001 | 99.9769 | 0 / 1022 of 250 |
| spawn.pixel_island | full | 0.0 | 0.004 | 99.9925 |  |
| spawn.pixel_island | old-GPU | 0.0 | 0.004 | 99.9925 |  |
| spawn.pixel_island | Vulkan | 0.002 | 0.01 | 99.9928 |  |
| spawn.pixel_island | old-GPU two-phase | 0.0 | 0.004 | 99.9925 |  |
| water_glass.pixel | full | 0.2461 | 0.666 | 90.7258 |  |
| water_glass.pixel | old-GPU | 0.248 | 0.666 | 90.7256 |  |
| water_glass.pixel | Vulkan | 0.2529 | 0.666 | 90.7505 |  |
| water_glass.pixel | old-GPU two-phase | 0.249 | 0.666 | 90.7262 |  |
| nether.pixel | full | 0.0 | 0.164 | 44.1284 |  |
| nether.pixel | old-GPU | 0.0059 | 0.164 | 44.1276 |  |
| nether.pixel | Vulkan | 0.0029 | 0.164 | 44.1484 |  |
| nether.pixel | old-GPU two-phase | 0.0 | 0.164 | 44.1284 |  |
| mobs.pixel | full | 0.0156 | 0.0255 | 99.9843 |  |
| mobs.pixel | old-GPU | 0.0156 | 0.0255 | 99.9843 |  |
| mobs.pixel | Vulkan | 0.0156 | 0.0255 | 99.9843 |  |
| mobs.pixel | old-GPU two-phase | 0.0156 | 0.0255 | 99.9843 |  |
| water_glass_oit.pixel | full | 0.249 | 0.672 | 90.7256 |  |
| water_glass_oit.pixel | old-GPU | 0.25 | 0.672 | 90.7259 |  |
| water_glass_oit.pixel | Vulkan | 0.2529 | 0.672 | 90.7513 |  |
| water_glass_oit.pixel | old-GPU two-phase | 0.249 | 0.672 | 90.7257 |  |
| lights.pixel_lit | full | 0.0 | 0.001 | 35.3152 |  |
| lights.pixel_lit | old-GPU | 0.0 | 0.001 | 35.3152 |  |
| lights.pixel_lit | Vulkan | 0.0 | 0.001 | 35.318 |  |
| lights.pixel_lit | old-GPU two-phase | 0.0 | 0.001 | 35.3152 |  |

Pixel art's log lines per run: 'on' lines, window sizes seen (the resizes before spawn.pixel), live GPU objects (at most 3):

| profile | on lines | window sizes | live GPU objects |
|---|---|---|---|
| full | 30 | 1100x620, 1280x720, 1920x1080, 640x360, 800x600, 960x540 | 3 |
| old-GPU | 30 | 1100x620, 1280x720, 1920x1080, 640x360, 800x600, 960x540 | 3 |
| Vulkan | 30 | 1100x620, 1280x720, 1920x1080, 640x360, 800x600, 960x540 | 3 |
| old-GPU two-phase | 28 | 1100x620, 1280x720, 1920x1080, 640x360, 800x600, 960x540 | 3 |

Shader look (package 14) against stored references, % of pixels over 8/255; then against its "vs" shot (at least 0.3%) and the checks:

| shot | profile | reference % | limit % | vs % | check |
|---|---|---|---|---|---|
| spawn.ocean_noon_off | full | 0.0571 | 1.5605 |  |  |
| spawn.ocean_noon_off | old-GPU | 0.2842 | 1.5605 |  |  |
| spawn.ocean_noon_off | Vulkan | 0.114 | 1.5605 |  |  |
| spawn.ocean_noon_fast | full | 0.0969 | 1.674 | 26.463 |  |
| spawn.ocean_noon_fast | old-GPU | 0.4224 | 1.674 | 26.6547 |  |
| spawn.ocean_noon_fast | Vulkan | 0.1243 | 1.674 | 26.4758 |  |
| spawn.ocean_noon_fancy | full | 0.4229 | 1.016 |  |  |
| spawn.ocean_noon_fancy | old-GPU | 0.3179 | 1.016 |  |  |
| spawn.ocean_noon_fancy | Vulkan | 0.4705 | 1.016 |  |  |
| spawn.ocean_sunset_off | full | 0.2661 | 0.607 |  |  |
| spawn.ocean_sunset_off | old-GPU | 0.2077 | 0.607 |  |  |
| spawn.ocean_sunset_off | Vulkan | 0.2989 | 0.607 |  |  |
| spawn.ocean_sunset_fast | full | 0.2603 | 0.633 | 44.895 |  |
| spawn.ocean_sunset_fast | old-GPU | 0.2195 | 0.633 | 44.8712 |  |
| spawn.ocean_sunset_fast | Vulkan | 0.2956 | 0.633 | 44.8422 |  |
| spawn.ocean_sunset_fancy | full | 0.2754 | 0.6235 | 36.1519 |  |
| spawn.ocean_sunset_fancy | old-GPU | 0.2999 | 0.6235 | 36.1512 |  |
| spawn.ocean_sunset_fancy | Vulkan | 0.2339 | 0.6235 | 36.1414 |  |
| spawn.pixel_shader | full | 0.4736 | 2.348 |  |  |
| spawn.pixel_shader | old-GPU | 0.8145 | 2.348 |  |  |
| spawn.pixel_shader | Vulkan | 0.4941 | 2.348 |  |  |
| spawn.far_shader | full | 0.207 | 0.5425 |  |  |
| spawn.far_shader | old-GPU | 0.2348 | 0.5425 |  |  |
| spawn.far_shader | Vulkan | 0.2279 | 0.5425 |  |  |
| spawn.water_wall_fast | full | 1.1099 | 2.3625 |  |  |
| spawn.water_wall_fast | old-GPU | 0.5497 | 2.3625 |  |  |
| spawn.water_wall_fast | Vulkan | 1.0945 | 2.3625 |  |  |
| spawn.water_wall_fancy | full | 0.3624 | 1.096 | 43.4396 |  |
| spawn.water_wall_fancy | old-GPU | 0.5125 | 1.096 | 44.0707 |  |
| spawn.water_wall_fancy | Vulkan | 0.3725 | 1.096 | 43.4342 |  |
| spawn.lock_water | full | (check only) | |  | pixel-locked 1.0 (lattice 5.975 px, 17815 edge pixels; at least 0.8) |
| spawn.lock_water | old-GPU | (check only) | |  | pixel-locked 1.0 (lattice 5.975 px, 17815 edge pixels; at least 0.8) |
| spawn.lock_water | Vulkan | (check only) | |  | pixel-locked 1.0 (lattice 5.975 px, 17815 edge pixels; at least 0.8) |
| lights.glow_none | full | 0.0 | 0.0025 |  |  |
| lights.glow_none | old-GPU | 0.0 | 0.0025 |  |  |
| lights.glow_none | Vulkan | 0.0 | 0.0025 |  |  |
| lights.glow | full | 0.0 | 0.008 | 0.8439 |  |
| lights.glow | old-GPU | 0.0 | 0.008 | 0.8439 |  |
| lights.glow | Vulkan | 0.0 | 0.008 | 0.8439 |  |
| lights.glow_lit | full | 0.0001 | 0.0065 | 8.9335 |  |
| lights.glow_lit | old-GPU | 0.0001 | 0.0065 | 8.9335 |  |
| lights.glow_lit | Vulkan | 0.0031 | 0.0065 | 8.9333 |  |
| lights.river_forest_off | full | 0.5258 | 1.268 |  |  |
| lights.river_forest_off | old-GPU | 0.6674 | 1.268 |  |  |
| lights.river_forest_off | Vulkan | 0.3096 | 1.268 |  |  |
| lights.river_forest_fast | full | 0.6504 | 1.863 | 17.728 |  |
| lights.river_forest_fast | old-GPU | 0.7225 | 1.863 | 18.0267 |  |
| lights.river_forest_fast | Vulkan | 0.3785 | 1.863 | 17.6444 |  |
| lights.swamp_off | full | 0.0 | 0.0605 |  |  |
| lights.swamp_off | old-GPU | 0.0004 | 0.0605 |  |  |
| lights.swamp_off | Vulkan | 0.0133 | 0.0605 |  |  |
| lights.swamp_fast | full | 0.0 | 0.0585 | 11.8847 |  |
| lights.swamp_fast | old-GPU | 0.0106 | 0.0585 | 11.8933 |  |
| lights.swamp_fast | Vulkan | 0.0091 | 0.0585 | 11.8185 |  |
| lights.plains_crops_off | full | 0.4446 | 1.801 |  |  |
| lights.plains_crops_off | old-GPU | 0.482 | 1.801 |  |  |
| lights.plains_crops_off | Vulkan | 0.4434 | 1.801 |  |  |
| lights.plains_crops_fast | full | 0.5943 | 1.524 | 5.052 |  |
| lights.plains_crops_fast | old-GPU | 0.636 | 1.524 | 4.9249 |  |
| lights.plains_crops_fast | Vulkan | 0.5999 | 1.524 | 4.9729 |  |
| lights.forest_shadows_off | full | 0.0369 | 0.081 |  |  |
| lights.forest_shadows_off | old-GPU | 0.031 | 0.081 |  |  |
| lights.forest_shadows_off | Vulkan | 0.0346 | 0.081 |  |  |
| lights.forest_shadows_fast | full | 0.0443 | 0.1015 | 0.4212 |  |
| lights.forest_shadows_fast | old-GPU | 0.0434 | 0.1015 | 0.4302 |  |
| lights.forest_shadows_fast | Vulkan | 0.0398 | 0.1015 | 0.4236 |  |
| lights.forest_shadows_fancy | full | 0.0712 | 0.1575 | 45.573 |  |
| lights.forest_shadows_fancy | old-GPU | 0.0336 | 0.1575 | 45.532 |  |
| lights.forest_shadows_fancy | Vulkan | 0.0474 | 0.1575 | 45.5729 |  |
| lights.lock_shadow_fast | full | (check only) | |  |  |
| lights.lock_shadow_fast | old-GPU | (check only) | |  |  |
| lights.lock_shadow_fast | Vulkan | (check only) | |  |  |
| lights.lock_shadow | full | (check only) | | 20.0191 | pixel-locked 1.0 (lattice 6.126 px, 1020 edge pixels; at least 0.8) |
| lights.lock_shadow | old-GPU | (check only) | | 20.0191 | pixel-locked 1.0 (lattice 6.126 px, 1020 edge pixels; at least 0.8) |
| lights.lock_shadow | Vulkan | (check only) | | 20.0191 | pixel-locked 1.0 (lattice 6.126 px, 1020 edge pixels; at least 0.8) |
| lights.leaves_off | full | (check only) | |  |  |
| lights.leaves_off | old-GPU | (check only) | |  |  |
| lights.leaves_off | Vulkan | (check only) | |  |  |
| lights.leaves_fast | full | (check only) | |  | red through the leaves 2.5352% (look off 2.477%, at most + 0.25) |
| lights.leaves_fast | old-GPU | (check only) | |  | red through the leaves 2.5352% (look off 2.477%, at most + 0.25) |
| lights.leaves_fast | Vulkan | (check only) | |  | red through the leaves 2.5347% (look off 2.4757%, at most + 0.25) |

Measure runs (Quicksilver loaded, every module off) against vanilla's run of the same profile: % of pixels over 8/255; the noise limit:

| scene | full | old-GPU | Vulkan |
|---|---|---|---|
| spawn | 0.2834 | 0.428 | 0.0483 | 0.428 |
| flythrough | 0.0 | 0.0002 | 0.0004 | 0.0002 |
| water_glass | 0.0047 | 0.0024 | 0.0038 | 0.0024 |
| nether | 0.0025 | 0.0042 | 0.0 | 0.0042 |
| mobs | 0.0 | 0.0 | 0.0 | 0.0 |
| mobs.far | 0.0 | 0.0 | 0.0 | 0.0 |
| outline | 0.0 | 0.0 | 0.0 | 0.0 |
| outline.bare | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.x2297 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.x2305 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.x2309 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.open | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.closed | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_x2300 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_x2297 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_x2305 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_x2309 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_move.bare_open | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_corner | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_corner.x-2944 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_corner.x-2930 | 0.0 | 0.0 | 0.0 | 0.0 |
| occlusion_corner.x-2916 | 0.0 | 0.0 | 0.0 | 0.0 |
| translucent_move | 0.0001 | 0.0 | 0.0 | 0.0 |
| translucent_move.x2404 | 0.0002 | 0.0001 | 0.0002 | 0.0001 |
| translucent_move.x2414 | 0.0 | 0.0001 | 0.0001 | 0.0001 |
| translucent_move.x2424 | 0.0002 | 0.0001 | 0.0 | 0.0001 |
| translucent_move.low | 0.0008 | 0.0004 | 0.0003 | 0.0004 |
| translucent_move.back | 0.0002 | 0.0 | 0.0001 | 0.0 |
| translucent_move.bare_back | 0.0001 | 0.0003 | 0.0 | 0.0003 |
| water_glass_oit | 0.0056 | 0.0047 | 0.0041 | 0.0047 |
| translucent_move_oit | 0.0001 | 0.0 | 0.0002 | 0.0 |
| translucent_move_oit.x2404 | 0.0002 | 0.0 | 0.0001 | 0.0 |
| translucent_move_oit.x2414 | 0.0001 | 0.0002 | 0.0001 | 0.0002 |
| translucent_move_oit.x2424 | 0.0001 | 0.0001 | 0.0003 | 0.0001 |
| translucent_move_oit.low | 0.0009 | 0.0004 | 0.0009 | 0.0004 |
| translucent_move_oit.back | 0.0001 | 0.0 | 0.0 | 0.0 |
| translucent_move_oit.bare_back | 0.0 | 0.0 | 0.0 | 0.0 |
| flat_plants | 0.0 | 0.0 | 0.0 | 0.0 |
| renderer_off | 0.0 | 0.0 | 0.0 | 0.0 |
| particles | 0.0 | 0.0 | 0.0 | 0.0 |
| particles.bare | 0.0 | 0.0 | 0.0 | 0.0 |
| animation | 0.0 | 0.0 | 0.0 | 0.0 |
| animation.behind | 0.0 | 0.0 | 0.0 | 0.0 |
| animation.front | 0.0 | 0.0 | 0.0 | 0.0 |
| animated_items | 0.0 | 0.0 | 0.0 | 0.0 |
| block_entities | 0.0079 | 0.0213 | 0.0111 | 0.0213 |
| block_entities.chest_open | 0.0081 | 0.0074 | 0.0262 | 0.0074 |
| block_entities.sign_edit | 0.0066 | 0.0193 | 0.0044 | 0.0193 |
| block_entities.closed | 0.0049 | 0.0069 | 0.0053 | 0.0069 |
| lights | 0.0 | 0.0 | 0.0 | 0.0 |

### Counts, core full

| scene | draw calls/frame (avg, or median where marked) | uploads/frame (median) | upload bytes/frame (median) | heap after GC MB | direct MB |
|---|---|---|---|---|---|
| spawn | 14.16 (base 13.6) | 14 (base 14) | 21176 (base 22476) | 289.95 (base 259.07) | 8.31 (against vanilla, below) |
| flythrough | 15.98 (reported, not gated) | 42 (reported, not gated) | 836668 (reported, not gated) | 313.18 (base 324.25) | 3.73 (against vanilla, below) |
| water_glass | 9.8 (base 8.97) | 15 (base 15) | 11972 (base 15576) | 269.95 (base 250.02) | 8.31 (against vanilla, below) |
| nether | 13.21 (base 15.63) | 12 (base 12) | 8204 (base 19648) | 291.23 (base 273.53) | 8.31 (against vanilla, below) |
| mobs | 13.71 (base 19.77) | 17 (base 17) | 613612 (base 1010948) | 290.77 (base 268.37) | 8.31 (against vanilla, below) |
| outline | 10.73 (base 10.67) | 18 (base 18) | 5596 (base 6356) | 289.63 (base 264.69) | 8.31 (against vanilla, below) |
| occlusion | 16.67 (base 15.67) | 17 (base 15) | 116208 (base 126320) | 242.83 (base 265.1) | 4.24 (against vanilla, below) |
| occlusion_move | 13.23 (reported, not gated) | 15 (reported, not gated) | 81944 (reported, not gated) | 242.89 (base 265.74) | 4.24 (against vanilla, below) |
| occlusion_corner | 6.74 (reported, not gated) | 14 (reported, not gated) | 4192 (reported, not gated) | 246.91 (base 267.71) | 4.24 (against vanilla, below) |
| translucent_move | 8.88 (reported, not gated) | 15 (reported, not gated) | 5424 (reported, not gated) | 247.28 (base 267.48) | 3.99 (against vanilla, below) |
| water_glass_oit | 15.0 (base 14.0) | 15 (base 15) | 12288 (base 14688) | 236.35 (base 245.02) | 3.48 (against vanilla, below) |
| translucent_move_oit | 14.17 (reported, not gated) | 15 (reported, not gated) | 5264 (reported, not gated) | 238.07 (base 247.19) | 3.48 (against vanilla, below) |
| flat_plants | 9.75 (base 18.29) | 15 (base 15) | 4476 (base 9812) | 239.76 (base 246.92) | 3.48 (against vanilla, below) |
| renderer_off | 8.67 (base 7.67) | 14 (base 14) | 3444 (base 7164) | 234.8 (base 241.33) | 3.46 (against vanilla, below) |
| particles | 10.67 (base 9.72) | 15 (base 15) | 9124 (base 17128) | 237.6 (base 261.44) | 3.99 (against vanilla, below) |
| animation | 45 median (avg 37.78) (base 49) | 15 (base 15) | 2128 (base 2056) | 234.42 (base 260.68) | 5.99 (against vanilla, below) |
| animated_items | 56 median (avg 44.61) (base 60) | 24 (base 23) | 21980 (base 21940) | 234.45 (base 239.81) | 5.99 (against vanilla, below) |
| block_entities | 35.1 (base 35.11) | 17 (base 17) | 95044 (base 95156) | 233.79 (base 236.44) | 5.99 (against vanilla, below) |
| lights | 15.67 (base 15.67) | 17 (base 17) | 33664 (base 33664) | 297.36 (base 265.73) | 5.99 (against vanilla, below) |

Draw calls against vanilla measured in the same run (measure-full), core full: average and median per frame; translucent scenes (ci/vanilla-draw-calls.json) at most vanilla's, the others at most vanilla's x 1.10 + 2:

| scene | Quicksilver avg / median (fps) | vanilla avg / median (fps) | gated on |
|---|---|---|---|
| spawn | 14.16 / 14 (12.3) | 123.25 / 123 (8.29) | median and average, x 1.10 + 2 |
| flythrough | 15.98 / 16 (6.12) | 123.06 / 123 (5.17) | median and average, at most vanilla + 2 |
| water_glass | 9.8 / 10 (24.92) | 124.0 / 124 (16.68) | median, at most vanilla |
| nether | 13.21 / 16 (28.44) | 120.86 / 121 (14.79) | median, x 1.10 + 2 |
| mobs | 13.71 / 14 (28.18) | 134.0 / 134 (18.71) | median, x 1.10 + 2 |
| outline | 10.73 / 11 (30.01) | 87.27 / 126 (29.99) | median, x 1.10 + 2 |
| occlusion | 16.67 / 17 (29.88) | 97.85 / 136 (29.82) | median and average, x 1.10 + 2 |
| occlusion_move | 13.23 / 14 (29.81) | 94.72 / 133 (29.84) | median and average, x 1.10 + 2 |
| occlusion_corner | 6.74 / 7 (29.98) | 82.4 / 121 (29.94) | median and average, x 1.10 + 2 |
| translucent_move | 8.88 / 9 (27.65) | 103.74 / 124 (24.07) | median, at most vanilla |
| water_glass_oit | 15.0 / 15 (13.87) | 129.0 / 129 (12.75) | median, at most vanilla |
| translucent_move_oit | 14.17 / 14 (17.01) | 129.0 / 129 (12.1) | median and average, at most vanilla |
| flat_plants | 9.75 / 10 (23.15) | 123.99 / 124 (16.72) | median, x 1.10 + 2 |
| renderer_off | 8.67 / 9 (30.0) | 85.98 / 123 (29.36) | median, x 1.10 + 2 |
| particles | 10.67 / 11 (30.0) | 86.27 / 125 (30.0) | median and average, x 1.10 + 2 |
| animation | 37.78 / 45 (30.0) | 144.22 / 179 (30.0) | median, x 1.10 + 2 |
| animated_items | 44.61 / 56 (30.0) | 155.15 / 190 (30.01) | median, x 1.10 + 2 |
| block_entities | 35.1 / 42 (30.01) | 97.45 / 136 (30.01) | median and average, x 1.10 + 2 |
| lights | 15.67 / 16 (30.0) | 93.27 / 132 (30.01) | median and average, x 1.10 + 2 |

Direct buffers against vanilla measured in the same run (measure-full), core full (MB at the end of each scene; at most vanilla's + 4.0, one step of the JVM's direct pool). Gated without Netty's pooled network buffers where both runs' benches show them in the JVM's pool (run-time fix, 2026-11-26: when the pool takes another chunk is packet timing, the same code in both runs):

| scene | Quicksilver end / peak | vanilla end / peak | of which Netty (Quicksilver / vanilla, end) | gated: Quicksilver end / peak | gated: vanilla end / peak | limit end / peak | ceiling (baseline x 1.10 + 8.0) |
|---|---|---|---|---|---|---|---|
| spawn | 8.31 / 8.31 | 3.99 / 3.99 | 7.54 / 3.29 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 12.39 |
| flythrough | 3.73 / 3.73 | 3.73 / 3.73 | 3.02 / 3.02 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| water_glass | 8.31 / 8.31 | 3.99 / 3.99 | 7.54 / 3.29 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| nether | 8.31 / 8.31 | 3.99 / 3.99 | 7.54 / 3.29 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| mobs | 8.31 / 8.31 | 3.99 / 3.99 | 7.54 / 3.29 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 15.69 |
| outline | 8.31 / 8.31 | 3.99 / 3.99 | 7.54 / 3.29 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 14.03 |
| occlusion | 4.24 / 4.24 | 3.99 / 3.99 | 3.54 / 3.29 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| occlusion_move | 4.24 / 4.24 | 3.99 / 3.99 | 3.54 / 3.29 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| occlusion_corner | 4.24 / 4.24 | 5.99 / 5.99 | 3.54 / 5.29 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.03 |
| translucent_move | 3.99 / 3.99 | 4.24 / 4.24 | 3.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.03 |
| water_glass_oit | 3.48 / 3.48 | 3.48 / 3.48 | 2.77 / 2.77 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| translucent_move_oit | 3.48 / 3.48 | 3.48 / 3.48 | 2.77 / 2.77 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| flat_plants | 3.48 / 3.48 | 3.48 / 3.48 | 2.77 / 2.77 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.39 |
| renderer_off | 3.46 / 3.46 | 3.21 / 3.21 | 2.76 / 2.51 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.53 |
| particles | 3.99 / 3.99 | 4.24 / 4.24 | 3.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| animation | 5.99 / 5.99 | 4.24 / 4.24 | 5.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| animated_items | 5.99 / 5.99 | 4.24 / 4.24 | 5.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| block_entities | 5.99 / 5.99 | 4.24 / 4.24 | 5.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| lights | 5.99 / 5.99 | 3.99 / 3.99 | 5.29 / 3.29 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.39 |

Terrain GPU memory, core full (MB; reserved in the Quicksilver run must not be more than vanilla's):

| scene | Quicksilver run reserved / used | of which Quicksilver's arenas | of which vanilla's heaps | vanilla (measure run) reserved / used |
|---|---|---|---|---|
| spawn | 48.0 / 23.132 | 48.0 / 23.132 | 0.0 / 0.0 | 416.0 / 38.861 |
| flythrough | 144.0 / 84.903 | 144.0 / 84.903 | 0.0 / 0.0 | 416.0 / 143.81 |
| water_glass | 48.0 / 12.591 | 48.0 / 12.591 | 0.0 / 0.0 | 416.0 / 21.555 |
| nether | 36.0 / 15.322 | 36.0 / 15.322 | 0.0 / 0.0 | 256.0 / 26.87 |
| mobs | 28.0 / 10.094 | 28.0 / 10.094 | 0.0 / 0.0 | 416.0 / 17.531 |
| outline | 28.0 / 1.426 | 28.0 / 1.426 | 0.0 / 0.0 | 256.0 / 2.486 |
| occlusion | 56.0 / 2.084 | 56.0 / 2.084 | 0.0 / 0.0 | 416.0 / 4.142 |
| occlusion_move | 56.0 / 3.27 | 56.0 / 3.27 | 0.0 / 0.0 | 416.0 / 6.029 |
| occlusion_corner | 56.0 / 1.931 | 56.0 / 1.931 | 0.0 / 0.0 | 128.0 / 3.436 |
| translucent_move | 28.0 / 12.968 | 28.0 / 12.968 | 0.0 / 0.0 | 416.0 / 22.939 |
| water_glass_oit | 28.0 / 12.482 | 28.0 / 12.482 | 0.0 / 0.0 | 416.0 / 21.555 |
| translucent_move_oit | 28.0 / 12.575 | 28.0 / 12.575 | 0.0 / 0.0 | 416.0 / 22.256 |
| flat_plants | 28.0 / 13.906 | 28.0 / 13.906 | 0.0 / 0.0 | 416.0 / 24.457 |
| renderer_off | 24.0 / 8.536 | 24.0 / 8.536 | 0.0 / 0.0 | 416.0 / 15.085 |
| particles | 28.0 / 0.131 | 28.0 / 0.131 | 0.0 / 0.0 | 128.0 / 0.235 |
| animation | 28.0 / 0.297 | 28.0 / 0.297 | 0.0 / 0.0 | 256.0 / 0.536 |
| animated_items | 28.0 / 0.146 | 28.0 / 0.146 | 0.0 / 0.0 | 128.0 / 0.26 |
| block_entities | 28.0 / 0.142 | 28.0 / 0.142 | 0.0 / 0.0 | 256.0 / 0.247 |
| lights | 8.0 / 0.492 | 8.0 / 0.492 | 0.0 / 0.0 | 256.0 / 0.851 |


Package 4b, core full: Quicksilver's terrain triangles per frame (with every face, as before 4b), and the largest upload bytes in one frame (all of the frame's uploads), frames over 50 ms and sections waiting; vanilla from measure-full:

| scene | triangles/frame (every face) | left out % | ranges per section layer | largest upload bytes in one frame: Quicksilver / vanilla | Quicksilver terrain bytes, largest frame (budget avg) | frames over 50 ms: Quicksilver / vanilla | sections waiting avg / max |
|---|---|---|---|---|---|---|---|
| spawn | 403896.669 (551565.159) | 26.773 | 1.21 | 339576 / 712688 | 318400 (2097152.0) | 245 / 165 | 0.0 / 0 |
| flythrough | 468612.066 (737053.016) | 36.421 | 1.087 | 2301004 / 7744460 | 2095352 (2097152.0) | 122 / 103 | 12.756 / 95 |
| water_glass | 112808.068 (196840.47) | 42.691 | 1.133 | 13632 / 17720 | 0 (2097152.0) | 35 / 333 | 0.0 / 0 |
| nether | 29503.761 (42400.387) | 30.416 | 2.0 | 220844 / 806732 | 211712 (2097152.0) | 142 / 295 | 0.0 / 0 |
| mobs | 61515.069 (109660.433) | 43.904 | 0.967 | 613612 / 616512 | 0 (2097152.0) | 12 / 363 | 0.0 / 0 |
| outline | 1057.763 (2295.826) | 53.927 | 1.0 | 7636 / 6356 | 0 (2097152.0) | 0 / 0 | 0.0 / 0 |
| occlusion | 3702.181 (5717.545) | 35.249 | 1.182 | 281456 / 372508 | 165248 (2097152.0) | 3 / 2 | 0.0 / 0 |
| occlusion_move | 20918.696 (36538.356) | 42.749 | 1.274 | 664384 / 1099124 | 588224 (2097152.0) | 2 / 1 | 0.0 / 0 |
| occlusion_corner | 21846.237 (47210.333) | 53.726 | 1.214 | 35396 / 59512 | 31552 (2097152.0) | 0 / 0 | 0.0 / 0 |
| translucent_move | 21604.591 (27628.333) | 21.803 | 1.004 | 761480 / 1333668 | 756608 (2097152.0) | 138 / 22 | 0.0 / 0 |
| water_glass_oit | 112988.433 (197155.191) | 42.691 | 1.133 | 13856 / 17496 | 0 (2097152.0) | 277 / 254 | 0.0 / 0 |
| translucent_move_oit | 21682.929 (27753.776) | 21.874 | 1.004 | 729416 / 1278156 | 724864 (2097152.0) | 294 / 242 | 0.0 / 0 |
| flat_plants | 5351.558 (8728.853) | 38.691 | 1.048 | 4700 / 271384 | 0 (2097152.0) | 115 / 334 | 0.0 / 0 |
| renderer_off | 20247.746 (38400.0) | 47.271 | 1.0 | 97140 / 290000 | 93696 (2097152.0) | 5 / 2 | 0.0 / 0 |
| particles | 1698.831 (3676.127) | 53.787 | 1.0 | 9124 / 9204 | 0 (2097152.0) | 0 / 0 | 0.0 / 0 |
| animation | 2913.229 (4982.678) | 41.533 | 1.1 | 86736 / 150232 | 84608 (2097152.0) | 0 / 0 | 0.0 / 0 |
| animated_items | 1674.791 (3581.97) | 53.244 | 1.0 | 79708 / 123124 | 57728 (2097152.0) | 0 / 0 | 0.0 / 0 |
| block_entities | 3461.77 (4439.399) | 22.022 | 1.6 | 136840 / 167816 | 41472 (2097152.0) | 0 / 0 | 0.0 / 0 |
| lights | 11114.524 (14808.681) | 24.946 | 1.667 | 33664 / 33624 | 0 (2097152.0) | 1 / 0 | 0.0 / 0 |

Package 4c, core full: meshing ms per section over each bench (sections in brackets), Quicksilver's mesher against vanilla's compiler in measure-full:

| scene | Quicksilver ms/section (sections) | vanilla ms/section (sections) | Quicksilver / vanilla | while measuring: Quicksilver ms/section (sections) | to vanilla's compiler this bench | checked / mismatched since start-up | same sections, same thread: Quicksilver / vanilla's compiler ms (mean) | median (gated) |
|---|---|---|---|---|---|---|---|---|
| spawn | 3.047 (98) | 3.824 (109) | 0.797 | 3.571 (37) | 0 | 6207 / 0 | 3.415 / 4.749 | 2.267 / 3.204 |
| flythrough | 5.958 (1608) | 7.338 (1483) | 0.812 | 5.963 (1606) | 0 | 1447 / 0 | 7.883 / 10.733 | 5.131 / 7.273 |
| water_glass | 1.089 (16) | 2.702 (14) | 0.403 | None (0) | 0 | 6526 / 0 | 3.421 / 4.741 | 2.255 / 3.183 |
| nether | 2.043 (22) | 2.975 (28) | 0.687 | 1.727 (17) | 0 | 7165 / 0 | 3.318 / 4.595 | 2.202 / 3.115 |
| mobs | 4.183 (68) | 3.543 (75) | 1.181 | None (0) | 0 | 7404 / 0 | 3.317 / 4.579 | 2.194 / 3.103 |
| outline | 0.336 (13) | 0.771 (13) | 0.436 | None (0) | 0 | 7464 / 0 | 3.307 / 4.568 | 2.186 / 3.1 |
| occlusion | 1.524 (38) | 2.059 (39) | 0.74 | 3.063 (6) | 0 | 840 / 0 | 13.078 / 17.639 | 8.879 / 12.496 |
| occlusion_move | 2.091 (65) | 1.97 (68) | 1.061 | 3.831 (22) | 0 | 998 / 0 | 11.403 / 15.354 | 7.044 / 10.502 |
| occlusion_corner | 1.395 (110) | 1.346 (89) | 1.036 | 0.985 (1) | 0 | 1308 / 0 | 9.333 / 12.36 | 4.936 / 7.315 |
| translucent_move | 1.842 (110) | 2.121 (111) | 0.868 | 2.842 (34) | 0 | 701 / 0 | 5.641 / 7.878 | 2.374 / 4.043 |
| water_glass_oit | 2.074 (155) | 2.168 (153) | 0.957 | None (0) | 0 | 311 / 0 | 7.259 / 8.023 | 3.188 / 3.412 |
| translucent_move_oit | 2.193 (235) | 2.863 (226) | 0.766 | 3.505 (28) | 0 | 874 / 0 | 4.263 / 5.016 | 1.571 / 2.157 |
| flat_plants | 2.008 (77) | 1.432 (79) | 1.402 | None (0) | 0 | 471 / 0 | 8.014 / 9.789 | 2.41 / 3.872 |
| renderer_off | 0.738 (33) | 0.802 (29) | 0.92 | 1.328 (3) | 0 | 277 / 0 | 5.265 / 8.169 | 1.878 / 3.056 |
| particles | 0.163 (24) | 0.198 (30) | 0.823 | None (0) | 0 | 728 / 0 | 5.443 / 7.599 | 2.242 / 3.781 |
| animation | 0.58 (18) | 0.493 (18) | 1.176 | 0.821 (4) | 0 | 801 / 0 | 4.996 / 6.964 | 1.9 / 3.078 |
| animated_items | 0.159 (38) | 0.18 (43) | 0.883 | 0.589 (2) | 0 | 831 / 0 | 4.833 / 6.728 | 1.788 / 2.84 |
| block_entities | 0.529 (57) | 0.592 (83) | 0.894 | 0.786 (1) | 0 | 913 / 0 | 4.455 / 6.203 | 1.511 / 2.387 |
| lights | 1.569 (21) | 1.366 (21) | 1.149 | None (0) | 0 | 7833 / 0 | 3.603 / 5.233 | 1.994 / 3.147 |

Terrain module, core full (reported, not gated):

| scene | path | Quicksilver draws/frame | section layers/frame | bytes per vertex | live vertices | % vertices with a position / UV rounded | arena MB used / allocated | vanilla format would need MB | layers taken / kept by vanilla | meshing ms/section (vanilla mesher p95) |
|---|---|---|---|---|---|---|---|---|---|---|
| spawn | indirect, one multi-draw per arena and layer | 3.012 | 608.473 | 16 (vanilla 28) | 1397444 | 57.849 / 0.11 | 23.132 / 48.0 | 37.316 | 15396 / 0 | 3.571 (16.89) |
| flythrough | indirect, one multi-draw per arena and layer | 4.934 | 733.516 | 16 (vanilla 28) | 5138740 | 15.436 / 0.963 | 84.903 / 144.0 | 137.219 | 6608 / 0 | 5.963 (17.595) |
| water_glass | indirect, one multi-draw per arena and layer | 3.006 | 105.211 | 16 (vanilla 28) | 782048 | 55.11 / 0.108 | 12.591 / 48.0 | 20.883 | 16057 / 0 | None (None) |
| nether | indirect, one multi-draw per arena and layer | 2.004 | 43.076 | 16 (vanilla 28) | 961536 | 52.077 / 0.144 | 15.322 / 36.0 | 25.676 | 17117 / 0 | 1.727 (3.184) |
| mobs | indirect, one multi-draw per arena and layer | 2.004 | 60.107 | 16 (vanilla 28) | 624936 | 49.898 / 0.137 | 10.094 / 28.0 | 16.688 | 17686 / 0 | None (None) |
| outline | indirect, one multi-draw per arena and layer | 1.002 | 6.01 | 16 (vanilla 28) | 89288 | 49.614 / 0.137 | 1.426 / 28.0 | 2.384 | 17784 / 0 | None (None) |
| occlusion | indirect, one multi-draw per arena and layer | 2.003 | 11.018 | 16 (vanilla 28) | 129980 | 23.882 / 0.483 | 2.084 / 56.0 | 3.471 | 1852 / 0 | 3.063 (3.698) |
| occlusion_move | indirect, one multi-draw per arena and layer | 2.871 | 33.802 | 16 (vanilla 28) | 203192 | 19.869 / 0.398 | 3.27 / 56.0 | 5.426 | 2157 / 0 | 3.831 (6.918) |
| occlusion_corner | indirect, one multi-draw per arena and layer | 1.055 | 60.89 | 16 (vanilla 28) | 122728 | 16.802 / 0.337 | 1.931 / 56.0 | 3.277 | 2576 / 0 | 0.985 (0.975) |
| translucent_move | indirect, one multi-draw per arena and layer | 2.165 | 23.087 | 16 (vanilla 28) | 802440 | 14.585 / 0.064 | 12.968 / 28.0 | 21.427 | 1639 / 0 | 2.842 (7.864) |
| water_glass_oit | indirect, one multi-draw per arena and layer | 5.018 | 113.408 | 16 (vanilla 28) | 774968 | 8.515 / 0.042 | 12.482 / 28.0 | 20.694 | 893 / 0 | None (None) |
| translucent_move_oit | indirect, one multi-draw per arena and layer | 4.191 | 37.194 | 16 (vanilla 28) | 777756 | 7.14 / 0.119 | 12.575 / 28.0 | 20.768 | 2277 / 0 | 3.505 (10.032) |
| flat_plants | indirect, one multi-draw per arena and layer | 3.006 | 21.045 | 16 (vanilla 28) | 870152 | 5.103 / 0.0 | 13.906 / 28.0 | 23.236 | 987 / 0 | None (None) |
| renderer_off | indirect, one multi-draw per arena and layer | 3.005 | 20.033 | 16 (vanilla 28) | 537388 | 1.732 / 0.019 | 8.536 / 24.0 | 14.35 | 538 / 0 | 1.328 (1.691) |
| particles | indirect, one multi-draw per arena and layer | 1.002 | 8.013 | 16 (vanilla 28) | 8416 | 14.479 / 0.063 | 0.131 / 28.0 | 0.225 | 1678 / 0 | None (None) |
| animation | indirect, one multi-draw per arena and layer | 2.003 | 10.017 | 16 (vanilla 28) | 19088 | 14.079 / 0.061 | 0.297 / 28.0 | 0.51 | 1778 / 0 | 0.821 (1.178) |
| animated_items | indirect, one multi-draw per arena and layer | 1.002 | 6.01 | 16 (vanilla 28) | 9304 | 13.958 / 0.063 | 0.146 / 28.0 | 0.248 | 1823 / 0 | 0.589 (0.865) |
| block_entities | indirect, one multi-draw per arena and layer | 2.003 | 10.017 | 16 (vanilla 28) | 8864 | 13.364 / 0.06 | 0.142 / 28.0 | 0.237 | 1956 / 0 | 0.786 (0.783) |
| lights | indirect, one multi-draw per arena and layer | 1.002 | 9.015 | 16 (vanilla 28) | 30544 | 19.055 / 0.1 | 0.492 / 8.0 | 0.816 | 16600 / 0 | None (None) |

Translucency, core full (package 3; the check, mixed frames and dry run gated above):

| scene | Quicksilver's translucent section layers/frame | its draws/frame | vanilla's own layers/frame | mixed frames | OIT stage draws | sorts (ms avg / p95 / max; on render thread) | new index lists uploaded | check: entries / unchecked / misses |
|---|---|---|---|---|---|---|---|---|
| spawn | 142.0 | 1.0 | 0.0 | 0 | 0 | 31 (0.026 / 0.037 / 0.044; 0) | 0 | 34932 / 0 / 0 |
| flythrough | 184.171 | 1.0 | 0.0 | 0 | 0 | 850 (0.035 / 0.045 / 9.035; 0) | 42 | 22653 / 0 / 0 |
| water_glass | 4.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1996 / 0 / 0 |
| nether | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| mobs | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| outline | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| occlusion | 2.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1198 / 0 / 0 |
| occlusion_move | 2.0 | 1.0 | 0.0 | 0 | 0 | 36 (0.007 / 0.01 / 0.01; 0) | 32 | 1192 / 0 / 0 |
| occlusion_corner | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| translucent_move | 7.0 | 1.0 | 0.0 | 0 | 0 | 180 (0.125 / 0.11 / 3.658; 0) | 180 | 3871 / 0 / 0 |
| water_glass_oit | 4.0 | 3.0 | 0.0 | 0 | 834 | 0 (None / None / None; 0) | 0 | 1112 / 0 / 0 |
| translucent_move_oit | 7.0 | 3.0 | 0.0 | 0 | 1023 | 0 (None / None / None; 0) | 0 | 2387 / 0 / 0 |
| flat_plants | 3.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1389 / 0 / 0 |
| renderer_off | 2.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1200 / 0 / 0 |
| particles | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| animation | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| animated_items | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| block_entities | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| lights | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |

Visibility, core full (reported; pop-in and fallbacks gated above):

| scene | sections visible/frame | entities/frame (tested, hidden) | block entities/frame (tested, hidden) | cull ms/frame (max; frames over budget) | section layers missing | ray check: objects / rays / violations / unchecked |
|---|---|---|---|---|---|---|
| spawn | 350.0 | 1.0 (0.0, 0.0) | 11.0 (1.0, 0.0) | 0.034 (0.122; 0) | 0 | 0 / 0 / 0 / 0 |
| flythrough | 432.089 | 1.0 (0.0, 0.0) | 1.146 (0.0, 0.0) | 0.001 (0.008; 0) | 0 | 0 / 0 / 0 / 0 |
| water_glass | 141.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| nether | 300.0 | 1.0 (0.0, 0.0) | 1.0 (1.0, 0.0) | 0.013 (0.059; 0) | 0 | 0 / 0 / 0 / 0 |
| mobs | 111.0 | 65.0 (64.0, 0.0) | 0.0 (0.0, 0.0) | 0.133 (0.277; 0) | 0 | 0 / 0 / 0 / 0 |
| outline | 29.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| occlusion | 45.0 | 11.0 (10.0, 1.0) | 9.0 (9.0, 1.0) | 0.067 (0.204; 0) | 0 | 1198 / 637336 / 0 / 0 |
| occlusion_move | 51.356 | 10.0 (9.0, 2.364) | 6.0 (6.0, 2.277) | 0.062 (0.221; 0) | 0 | 2766 / 1498172 / 0 / 0 |
| occlusion_corner | 81.862 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.018; 0) | 0 | 0 / 0 / 0 / 0 |
| translucent_move | 133.311 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.003; 0) | 0 | 0 / 0 / 0 / 0 |
| water_glass_oit | 141.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| translucent_move_oit | 133.249 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.013; 0) | 0 | 0 / 0 / 0 / 0 |
| flat_plants | 145.0 | 1.0 (0.0, 0.0) | 1.0 (0.0, 0.0) | 0.001 (0.002; 0) | 0 | 0 / 0 / 0 / 0 |
| renderer_off | 104.0 | 2.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.022; 0) | 0 | 0 / 0 / 0 / 0 |
| particles | 12.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.003; 0) | 0 | 0 / 0 / 0 / 0 |
| animation | 12.0 | 1.0 (0.0, 0.0) | 2.593 (0.0, 0.0) | 0.002 (0.02; 0) | 0 | 0 / 0 / 0 / 0 |
| animated_items | 12.0 | 4.0 (1.0, 0.0) | 0.0 (0.0, 0.0) | 0.015 (0.162; 0) | 0 | 0 / 0 / 0 / 0 |
| block_entities | 9.0 | 1.0 (0.0, 0.0) | 36.0 (31.0, 0.0) | 0.039 (0.16; 0) | 0 | 0 / 0 / 0 / 0 |
| lights | 12.0 | 5.0 (2.0, 0.0) | 1.0 (1.0, 0.0) | 0.022 (0.141; 0) | 0 | 0 / 0 / 0 / 0 |

Occlusion (package 2b), core full (reported; mode, check, fallbacks and draw calls gated above):

| scene | mode | sections drawn / without culling per frame (culled %) | first pass / tested late / revealed | pyramids/frame | wait ms/frame (when waiting, max; % frames) | readback bytes/frame | check: culled sections / visible pixels |
|---|---|---|---|---|---|---|---|
| spawn | two-phase | 248.0 / 319.0 (22.3) | 248.0 / 71.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 4331 / 0 |
| flythrough | two-phase | 300.81 / 385.27 (21.9) | 293.15 / 92.11 / 7.66 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 2646 / 0 |
| water_glass | two-phase | 53.0 / 141.0 (62.4) | 53.0 / 88.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 10912 / 0 |
| nether | two-phase | 37.0 / 187.0 (80.2) | 37.0 / 150.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 21300 / 0 |
| mobs | two-phase | 32.0 / 111.0 (71.2) | 32.0 / 79.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 11139 / 0 |
| outline | two-phase | 6.0 / 29.0 (79.3) | 6.0 / 23.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 3450 / 0 |
| occlusion | two-phase | 9.0 / 45.0 (80.0) | 9.0 / 36.0 / 0.0 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 5364 / 0 |
| occlusion_move | two-phase | 22.36 / 51.31 (56.4) | 22.31 / 29.01 / 0.05 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 4310 / 0 |
| occlusion_corner | two-phase | 60.76 / 81.85 (25.8) | 60.69 / 21.17 / 0.08 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 3161 / 0 |
| translucent_move | two-phase | 15.67 / 133.19 (88.2) | 15.65 / 117.54 / 0.02 | 1.0 | 0.0 (0.0, 0.02; 100.0) | 14400.0 | 16213 / 0 |
| water_glass_oit | two-phase | 53.0 / 141.0 (62.4) | 53.0 / 88.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 6072 / 0 |
| translucent_move_oit | two-phase | 15.67 / 132.87 (88.2) | 15.64 / 117.23 / 0.03 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 9970 / 0 |
| flat_plants | two-phase | 9.0 / 145.0 (93.8) | 9.0 / 136.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 15640 / 0 |
| renderer_off | two-phase | 11.0 / 104.0 (89.4) | 11.0 / 93.0 / 0.0 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 13950 / 0 |
| particles | two-phase | 8.0 / 12.0 (33.3) | 8.0 / 4.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 596 / 0 |
| animation | two-phase | 9.0 / 12.0 (25.0) | 9.0 / 3.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 450 / 0 |
| animated_items | two-phase | 6.0 / 12.0 (50.0) | 6.0 / 6.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 894 / 0 |
| block_entities | two-phase | 9.0 / 9.0 (0.0) | 9.0 / 0.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 0.0) | 14400.0 | 0 / 0 |
| lights | two-phase | 9.0 / 12.0 (25.0) | 9.0 / 3.0 / 0.0 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 447 / 0 |

Effects, core full (reported; draw calls per frame by what they draw for; vanilla = measure-full):

| scene | animation draws: vanilla / Quicksilver | particles | sky | weather | clouds | particles alive / drawn per frame | particle tick ms / extract ms | animated sprites (used outside terrain) | per tick changed / redrawn / left out | caught up / late | seen per frame |
|---|---|---|---|---|---|---|---|---|---|---|---|
| spawn | 115.0 / 5.0 | 0.248 / 0.159 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 84.018 / 0.159 | 0.037 / 0.01 | 56 (0) | 23.0 / 1.0 / 22.0 | 0 / 0 | 10.0 |
| flythrough | 115.0 / 5.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.112 / 0.0 | 0.004 / 0.002 | 56 (0) | 23.0 / 1.0 / 22.0 | 0 / 0 | 10.829 |
| water_glass | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 53.439 / 53.425 | 0.022 / 0.028 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| nether | 115.0 / 7.03 | 0.858 / 0.473 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 31.392 / 2.458 | 0.057 / 0.006 | 56 (1) | 23.0 / 2.0 / 21.0 | 0 / 0 | 7.0 |
| mobs | 115.0 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (1) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| outline | 76.603 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (1) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| occlusion | 77.181 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.004 / 0.002 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| occlusion_move | 77.052 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.002 / 0.001 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| occlusion_corner | 76.731 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.002 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| translucent_move | 94.917 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 13.093 / 13.089 | 0.011 / 0.013 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| water_glass_oit | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 56.72 / 56.658 | 0.022 / 0.027 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| translucent_move_oit | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 10.381 / 10.32 | 0.009 / 0.013 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| flat_plants | 115.0 / 0.0 | 0.985 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 3.481 / 3.296 | 0.018 / 0.013 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| renderer_off | 78.302 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.003 / 0.002 | 56 (2) | 23.0 / 0.0 / 23.0 | 0 / 0 | 4.0 |
| particles | 76.603 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 66.0 / 66.0 | 0.005 / 0.033 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| animation | 136.553 / 29.115 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 2.8 / 2.798 | 0.004 / 0.01 | 56 (2) | 40.58 / 8.293 / 32.288 | 3 / 0 | 9.985 |
| animated_items | 136.426 / 24.94 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.002 / 0.001 | 56 (8) | 40.608 / 7.04 / 33.568 | 0 / 0 | 8.0 |
| block_entities | 76.603 / 13.322 | 1.0 / 0.993 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 12.16 / 12.192 | 0.005 / 0.011 | 56 (8) | 23.0 / 4.0 / 19.0 | 0 / 0 | 8.0 |
| lights | 76.603 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.007 / 0.003 | 56 (3) | 23.0 / 0.0 / 23.0 | 0 / 0 | 3.0 |

GUI pass, core full (package 7, reported): draw calls/frame of the game's GUI pass (preparation: item atlas, picture-in-picture), elements, distinct states (fewest possible draws), draws if reordered without changing the picture (text counted as overlapping everything; in brackets as overlapping nothing, an upper bound); Quicksilver / vanilla (measure run):

| scene | GUI draws/frame | preparation draws/frame | elements/frame | states/frame | reordered draws/frame |
|---|---|---|---|---|---|
| spawn | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| flythrough | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| water_glass | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| nether | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| mobs | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| outline | 3.0 / 3.0 | 0.0 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 (pipelines 3.0, textures 2.0, scissors 1.0) | 3.0 / 3.0 (3.0 / 3.0) |
| occlusion | 3.0 / 3.0 | 0.0 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 (pipelines 3.0, textures 2.0, scissors 1.0) | 3.0 / 3.0 (3.0 / 3.0) |
| occlusion_move | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| occlusion_corner | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| translucent_move | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| water_glass_oit | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| translucent_move_oit | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| flat_plants | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| renderer_off | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| particles | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| animation | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| animated_items | 4.0 / 4.0 | 3.0 / 3.0 | 9.0 / 9.0 | 4.0 / 4.0 (pipelines 4.0, textures 3.0, scissors 1.0) | 4.0 / 4.0 (4.0 / 4.0) |
| block_entities | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| lights | 4.0 / 4.0 | 0.0 / 0.0 | 5.0 / 5.0 | 4.0 / 4.0 (pipelines 4.0, textures 3.0, scissors 1.0) | 4.0 / 4.0 (4.0 / 4.0) |

### Counts, core old-gpu

| scene | draw calls/frame (avg, or median where marked) | uploads/frame (median) | upload bytes/frame (median) | heap after GC MB | direct MB |
|---|---|---|---|---|---|
| spawn | 40.44 (base 49.0) | 12 (base 13) | 1380 (base 6372) | 291.31 (base 256.29) | 6.06 (against vanilla, below) |
| flythrough | 53.05 (reported, not gated) | 36 (reported, not gated) | 283068 (reported, not gated) | 312.94 (base 324.79) | 3.73 (against vanilla, below) |
| water_glass | 19.89 (base 20.0) | 13 (base 14) | 7316 (base 10264) | 269.72 (base 249.83) | 6.06 (against vanilla, below) |
| nether | 22.74 (base 33.79) | 10 (base 11) | 4392 (base 10656) | 291.1 (base 272.57) | 6.06 (against vanilla, below) |
| mobs | 18.72 (base 28.97) | 15 (base 16) | 610676 (base 1015892) | 290.73 (base 268.23) | 6.06 (against vanilla, below) |
| outline | 10.73 (base 19.67) | 16 (base 16) | 5012 (base 5012) | 289.5 (base 264.41) | 6.06 (against vanilla, below) |
| occlusion | 17.73 (base 22.67) | 15 (base 14) | 115228 (base 124172) | 245.75 (base 264.64) | 4.24 (against vanilla, below) |
| occlusion_move | 20.36 (reported, not gated) | 13 (reported, not gated) | 79984 (reported, not gated) | 242.54 (base 265.66) | 4.24 (against vanilla, below) |
| occlusion_corner | 10.67 (reported, not gated) | 12 (reported, not gated) | 1380 (reported, not gated) | 246.11 (base 267.41) | 4.24 (against vanilla, below) |
| translucent_move | 17.83 (reported, not gated) | 13 (reported, not gated) | 2948 (reported, not gated) | 248.98 (base 268.19) | 3.99 (against vanilla, below) |
| water_glass_oit | 25.0 (base 25.0) | 13 (base 14) | 7204 (base 7604) | 236.1 (base 245.78) | 3.48 (against vanilla, below) |
| translucent_move_oit | 25.0 (reported, not gated) | 13 (reported, not gated) | 2836 (reported, not gated) | 237.77 (base 248.15) | 3.48 (against vanilla, below) |
| flat_plants | 8.69 (base 33.0) | 13 (base 13) | 1716 (base 1716) | 241.08 (base 248.11) | 3.48 (against vanilla, below) |
| renderer_off | 12.67 (base 17.77) | 12 (base 12) | 1380 (base 1380) | 234.94 (base 240.73) | 3.46 (against vanilla, below) |
| particles | 10.67 (base 10.72) | 13 (base 13) | 8772 (base 16164) | 238.68 (base 261.4) | 3.99 (against vanilla, below) |
| animation | 45 median (avg 36.88) (base 49) | 13 (base 13) | 1716 (base 1716) | 235.59 (base 260.68) | 5.99 (against vanilla, below) |
| animated_items | 55 median (avg 43.93) (base 60) | 21 (base 22) | 21508 (base 21668) | 235.62 (base 239.53) | 5.99 (against vanilla, below) |
| block_entities | 35.11 (base 36.11) | 15 (base 15) | 94220 (base 95140) | 234.85 (base 236.55) | 5.99 (against vanilla, below) |
| lights | 14.67 (base 15.67) | 15 (base 15) | 33172 (base 33172) | 296.44 (base 265.68) | 5.99 (against vanilla, below) |

Draw calls against vanilla measured in the same run (measure-old), core old-gpu: average and median per frame; translucent scenes (ci/vanilla-draw-calls.json) at most vanilla's, the others at most vanilla's x 1.10 + 2:

| scene | Quicksilver avg / median (fps) | vanilla avg / median (fps) | gated on |
|---|---|---|---|
| spawn | 40.44 / 40 (11.04) | 900.0 / 900 (12.38) | median and average, x 1.10 + 2 |
| flythrough | 53.05 / 53 (8.12) | 994.73 / 1005 (5.49) | median and average, at most vanilla |
| water_glass | 19.89 / 20 (22.07) | 383.85 / 390 (20.78) | median, at most vanilla |
| nether | 22.74 / 26 (28.15) | 586.55 / 589 (20.19) | median, x 1.10 + 2 |
| mobs | 18.72 / 19 (27.63) | 306.99 / 335 (26.33) | median, x 1.10 + 2 |
| outline | 10.73 / 11 (30.0) | 129.33 / 168 (30.0) | median, x 1.10 + 2 |
| occlusion | 17.73 / 18 (30.01) | 158.59 / 197 (29.91) | median and average, x 1.10 + 2 |
| occlusion_move | 20.36 / 20 (29.98) | 168.16 / 202 (29.76) | median and average, x 1.10 + 2 |
| occlusion_corner | 10.67 / 11 (30.0) | 163.47 / 201 (29.86) | median and average, x 1.10 + 2 |
| translucent_move | 17.83 / 18 (24.0) | 369.06 / 368 (16.57) | median, at most vanilla |
| water_glass_oit | 25.0 / 25 (14.63) | 401.0 / 401 (8.37) | median, at most vanilla |
| translucent_move_oit | 25.0 / 25 (12.07) | 384.29 / 385 (8.55) | median and average, at most vanilla |
| flat_plants | 8.69 / 9 (28.7) | 391.82 / 392 (17.65) | median, x 1.10 + 2 |
| renderer_off | 12.67 / 13 (29.81) | 272.58 / 310 (29.49) | median, x 1.10 + 2 |
| particles | 10.67 / 11 (30.0) | 97.33 / 136 (29.99) | median and average, x 1.10 + 2 |
| animation | 36.88 / 45 (30.0) | 155.46 / 190 (30.0) | median, x 1.10 + 2 |
| animated_items | 43.93 / 55 (30.0) | 166.47 / 201 (30.01) | median, x 1.10 + 2 |
| block_entities | 35.11 / 42 (30.0) | 105.44 / 144 (30.0) | median and average, x 1.10 + 2 |
| lights | 14.67 / 15 (29.96) | 104.27 / 143 (29.99) | median and average, x 1.10 + 2 |

Direct buffers against vanilla measured in the same run (measure-old), core old-gpu (MB at the end of each scene; at most vanilla's + 4.0, one step of the JVM's direct pool). Gated without Netty's pooled network buffers where both runs' benches show them in the JVM's pool (run-time fix, 2026-11-26: when the pool takes another chunk is packet timing, the same code in both runs):

| scene | Quicksilver end / peak | vanilla end / peak | of which Netty (Quicksilver / vanilla, end) | gated: Quicksilver end / peak | gated: vanilla end / peak | limit end / peak | ceiling (baseline x 1.10 + 8.0) |
|---|---|---|---|---|---|---|---|
| spawn | 6.06 / 6.06 | 4.24 / 4.24 | 5.29 / 3.54 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| flythrough | 3.73 / 3.73 | 3.73 / 3.73 | 3.02 / 3.02 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| water_glass | 6.06 / 6.06 | 4.24 / 4.24 | 5.29 / 3.54 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| nether | 6.06 / 6.06 | 4.24 / 4.24 | 5.29 / 3.54 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| mobs | 6.06 / 6.06 | 4.24 / 4.24 | 5.29 / 3.54 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| outline | 6.06 / 6.06 | 4.24 / 4.24 | 5.29 / 3.54 | 0.77 / 0.77 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| occlusion | 4.24 / 4.24 | 4.24 / 4.24 | 3.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| occlusion_move | 4.24 / 4.24 | 4.24 / 4.24 | 3.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| occlusion_corner | 4.24 / 4.24 | 4.24 / 4.24 | 3.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| translucent_move | 3.99 / 3.99 | 4.24 / 4.24 | 3.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| water_glass_oit | 3.48 / 3.48 | 3.48 / 3.48 | 2.77 / 2.77 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| translucent_move_oit | 3.48 / 3.48 | 3.48 / 3.48 | 2.77 / 2.77 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| flat_plants | 3.48 / 3.48 | 3.73 / 3.73 | 2.77 / 3.02 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| renderer_off | 3.46 / 3.46 | 3.21 / 3.21 | 2.76 / 2.51 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.46 |
| particles | 3.99 / 3.99 | 4.24 / 4.24 | 3.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| animation | 5.99 / 5.99 | 4.24 / 4.24 | 5.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| animated_items | 5.99 / 5.99 | 4.24 / 4.24 | 5.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| block_entities | 5.99 / 5.99 | 4.24 / 4.24 | 5.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 17.06 |
| lights | 5.99 / 5.99 | 3.99 / 3.99 | 5.29 / 3.29 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.39 |

Terrain GPU memory, core old-gpu (MB; reserved in the Quicksilver run must not be more than vanilla's):

| scene | Quicksilver run reserved / used | of which Quicksilver's arenas | of which vanilla's heaps | vanilla (measure run) reserved / used |
|---|---|---|---|---|
| spawn | 64.0 / 23.128 | 64.0 / 23.128 | 0.0 / 0.0 | 416.0 / 38.599 |
| flythrough | 128.0 / 86.48 | 128.0 / 86.48 | 0.0 / 0.0 | 416.0 / 144.605 |
| water_glass | 48.0 / 12.577 | 48.0 / 12.577 | 0.0 / 0.0 | 416.0 / 21.555 |
| nether | 32.0 / 15.32 | 32.0 / 15.32 | 0.0 / 0.0 | 256.0 / 26.871 |
| mobs | 48.0 / 10.095 | 48.0 / 10.095 | 0.0 / 0.0 | 416.0 / 17.531 |
| outline | 48.0 / 1.426 | 48.0 / 1.426 | 0.0 / 0.0 | 256.0 / 2.486 |
| occlusion | 48.0 / 7.474 | 48.0 / 7.474 | 0.0 / 0.0 | 416.0 / 3.808 |
| occlusion_move | 48.0 / 3.53 | 48.0 / 3.53 | 0.0 / 0.0 | 416.0 / 5.806 |
| occlusion_corner | 48.0 / 1.931 | 48.0 / 1.931 | 0.0 / 0.0 | 128.0 / 3.436 |
| translucent_move | 48.0 / 13.354 | 48.0 / 13.354 | 0.0 / 0.0 | 416.0 / 22.698 |
| water_glass_oit | 48.0 / 12.482 | 48.0 / 12.482 | 0.0 / 0.0 | 416.0 / 21.555 |
| translucent_move_oit | 48.0 / 12.961 | 48.0 / 12.961 | 0.0 / 0.0 | 416.0 / 22.014 |
| flat_plants | 64.0 / 14.203 | 64.0 / 14.203 | 0.0 / 0.0 | 416.0 / 23.917 |
| renderer_off | 48.0 / 8.536 | 48.0 / 8.536 | 0.0 / 0.0 | 416.0 / 15.028 |
| particles | 48.0 / 0.131 | 48.0 / 0.131 | 0.0 / 0.0 | 128.0 / 0.235 |
| animation | 48.0 / 0.297 | 48.0 / 0.297 | 0.0 / 0.0 | 256.0 / 0.536 |
| animated_items | 48.0 / 0.146 | 48.0 / 0.146 | 0.0 / 0.0 | 128.0 / 0.26 |
| block_entities | 48.0 / 0.143 | 48.0 / 0.143 | 0.0 / 0.0 | 256.0 / 0.247 |
| lights | 32.0 / 0.483 | 32.0 / 0.483 | 0.0 / 0.0 | 256.0 / 0.849 |


Package 4b, core old-gpu: Quicksilver's terrain triangles per frame (with every face, as before 4b), and the largest upload bytes in one frame (all of the frame's uploads), frames over 50 ms and sections waiting; vanilla from measure-old:

| scene | triangles/frame (every face) | left out % | ranges per section layer | largest upload bytes in one frame: Quicksilver / vanilla | Quicksilver terrain bytes, largest frame (budget avg) | frames over 50 ms: Quicksilver / vanilla | sections waiting avg / max |
|---|---|---|---|---|---|---|---|
| spawn | 392859.845 (593752.355) | 33.834 | 1.783 | 621380 / 880688 | 618848 (2097152.0) | 220 / 247 | 0.0 / 0 |
| flythrough | 541878.148 (867245.667) | 37.517 | 1.089 | 2106476 / 7482732 | 2095704 (2097152.0) | 162 / 109 | 6.399 / 69 |
| water_glass | 112837.288 (196891.456) | 42.691 | 1.133 | 8996 / 11556 | 0 (2097152.0) | 125 / 56 | 0.0 / 0 |
| nether | 36135.961 (54347.272) | 33.509 | 1.94 | 233576 / 349904 | 228608 (2097152.0) | 137 / 74 | 0.0 / 0 |
| mobs | 61517.042 (109663.949) | 43.904 | 0.967 | 610676 / 612292 | 0 (2097152.0) | 31 / 11 | 0.0 / 0 |
| outline | 1057.763 (2295.826) | 53.927 | 1.0 | 7188 / 5476 | 0 (2097152.0) | 0 / 0 | 0.0 / 0 |
| occlusion | 4003.32 (6267.833) | 36.129 | 1.182 | 268864 / 781616 | 153728 (2097152.0) | 0 / 0 | 0.0 / 0 |
| occlusion_move | 53437.98 (94660.14) | 43.548 | 1.217 | 658156 / 1090540 | 584128 (2097152.0) | 0 / 1 | 0.0 / 0 |
| occlusion_corner | 27753.836 (60453.776) | 54.091 | 1.272 | 32932 / 57892 | 31552 (2097152.0) | 0 / 0 | 0.0 / 0 |
| translucent_move | 208920.856 (372337.616) | 43.889 | 1.186 | 759220 / 1325172 | 756608 (2097152.0) | 13 / 331 | 0.0 / 0 |
| water_glass_oit | 112967.555 (197118.76) | 42.691 | 1.133 | 8996 / 11220 | 0 (2097152.0) | 292 / 167 | 0.0 / 0 |
| translucent_move_oit | 208627.776 (371607.311) | 43.858 | 1.185 | 729668 / 1272548 | 724864 (2097152.0) | 241 / 170 | 0.0 / 0 |
| flat_plants | 5349.319 (8725.201) | 38.691 | 1.048 | 2276 / 3988 | 0 (2097152.0) | 142 / 352 | 0.0 / 0 |
| renderer_off | 20247.973 (38400.43) | 47.271 | 1.0 | 1380 / 160404 | 0 (2097152.0) | 11 / 1 | 0.0 / 0 |
| particles | 1698.831 (3676.127) | 53.787 | 1.0 | 8772 / 8964 | 0 (2097152.0) | 0 / 0 | 0.0 / 0 |
| animation | 2947.613 (5062.678) | 41.778 | 1.095 | 86232 / 149972 | 84608 (2097152.0) | 0 / 0 | 0.0 / 0 |
| animated_items | 2117.864 (4600.659) | 53.966 | 1.0 | 79144 / 122632 | 57728 (2097152.0) | 0 / 0 | 0.0 / 0 |
| block_entities | 3461.77 (4439.399) | 22.022 | 1.6 | 135600 / 167280 | 41472 (2097152.0) | 0 / 0 | 0.0 / 0 |
| lights | 11114.555 (14808.722) | 24.946 | 1.667 | 33172 / 33364 | 0 (2097152.0) | 1 / 1 | 0.0 / 0 |

Package 4c, core old-gpu: meshing ms per section over each bench (sections in brackets), Quicksilver's mesher against vanilla's compiler in measure-old:

| scene | Quicksilver ms/section (sections) | vanilla ms/section (sections) | Quicksilver / vanilla | while measuring: Quicksilver ms/section (sections) | to vanilla's compiler this bench | checked / mismatched since start-up | same sections, same thread: Quicksilver / vanilla's compiler ms (mean) | median (gated) |
|---|---|---|---|---|---|---|---|---|
| spawn | 4.312 (111) | 2.613 (140) | 1.65 | 3.892 (60) | 0 | 6179 / 0 | 5.357 / 7.485 | 3.524 / 5.289 |
| flythrough | 5.345 (1635) | 7.234 (1505) | 0.739 | 5.35 (1633) | 0 | 1485 / 0 | 5.504 / 8.166 | 3.141 / 5.237 |
| water_glass | 1.56 (17) | 1.141 (14) | 1.367 | None (0) | 0 | 6493 / 0 | 5.369 / 7.437 | 3.499 / 5.252 |
| nether | 2.859 (26) | 2.313 (29) | 1.236 | 2.831 (11) | 0 | 7128 / 0 | 5.218 / 7.226 | 3.399 / 5.094 |
| mobs | 3.209 (75) | 2.875 (68) | 1.116 | None (0) | 0 | 7367 / 0 | 5.214 / 7.211 | 3.382 / 5.07 |
| outline | 0.437 (13) | 0.605 (13) | 0.722 | None (0) | 0 | 7427 / 0 | 5.196 / 7.19 | 3.367 / 5.055 |
| occlusion | 2.193 (125) | 1.43 (50) | 1.534 | 2.965 (2) | 0 | 1194 / 0 | 8.729 / 12.382 | 5.067 / 8.405 |
| occlusion_move | 1.301 (58) | 2.428 (57) | 0.536 | 3.025 (19) | 0 | 1350 / 0 | 7.926 / 11.271 | 4.143 / 7.527 |
| occlusion_corner | 1.019 (110) | 1.365 (110) | 0.747 | 1.112 (1) | 0 | 1632 / 0 | 6.839 / 9.737 | 2.805 / 5.666 |
| translucent_move | 1.904 (118) | 4.838 (100) | 0.394 | 3.038 (34) | 0 | 657 / 0 | 7.123 / 9.326 | 3.039 / 4.931 |
| water_glass_oit | 2.588 (156) | 5.231 (151) | 0.495 | None (0) | 0 | 310 / 0 | 7.794 / 10.489 | 2.326 / 3.51 |
| translucent_move_oit | 2.4 (223) | 4.794 (214) | 0.501 | 3.018 (27) | 0 | 872 / 0 | 4.52 / 6.205 | 1.639 / 2.429 |
| flat_plants | 1.459 (91) | 1.527 (81) | 0.955 | None (0) | 0 | 473 / 0 | 5.594 / 7.23 | 1.973 / 2.877 |
| renderer_off | 0.923 (28) | 0.741 (30) | 1.246 | None (0) | 0 | 282 / 0 | 7.9 / 12.221 | 4.006 / 6.618 |
| particles | 0.194 (30) | 0.284 (30) | 0.683 | None (0) | 0 | 685 / 0 | 6.845 / 8.966 | 2.808 / 4.689 |
| animation | 1.172 (18) | 1.28 (18) | 0.916 | 2.62 (4) | 0 | 758 / 0 | 6.258 / 8.179 | 2.3 / 3.66 |
| animated_items | 0.224 (43) | 0.301 (32) | 0.744 | 0.622 (2) | 0 | 788 / 0 | 6.038 / 7.888 | 2.161 / 3.354 |
| block_entities | 0.569 (83) | 1.197 (78) | 0.475 | 1.141 (1) | 0 | 870 / 0 | 5.534 / 7.22 | 1.825 / 2.626 |
| lights | 2.547 (21) | 2.688 (21) | 0.948 | None (0) | 0 | 7787 / 0 | 5.397 / 7.461 | 3.204 / 4.699 |

Terrain module, core old-gpu (reported, not gated):

| scene | path | Quicksilver draws/frame | section layers/frame | bytes per vertex | live vertices | % vertices with a position / UV rounded | arena MB used / allocated | vanilla format would need MB | layers taken / kept by vanilla | meshing ms/section (vanilla mesher p95) |
|---|---|---|---|---|---|---|---|---|---|---|
| spawn | plain, one multi-draw per region and layer | 30.136 | 664.186 | 16 (vanilla 28) | 1396248 | 58.048 / 0.115 | 23.128 / 64.0 | 37.284 | 15314 / 0 | 3.892 (7.357) |
| flythrough | plain, one multi-draw per region and layer | 43.21 | 880.92 | 16 (vanilla 28) | 5232960 | 15.45 / 0.946 | 86.48 / 128.0 | 139.735 | 6744 / 0 | 5.35 (16.553) |
| water_glass | plain, one multi-draw per region and layer | 14.032 | 105.238 | 16 (vanilla 28) | 780768 | 55.261 / 0.111 | 12.577 / 48.0 | 20.849 | 15961 / 0 | None (None) |
| nether | plain, one multi-draw per region and layer | 12.069 | 54.634 | 16 (vanilla 28) | 961600 | 52.163 / 0.157 | 15.32 / 32.0 | 25.677 | 17022 / 0 | 2.831 (5.717) |
| mobs | plain, one multi-draw per region and layer | 8.014 | 60.108 | 16 (vanilla 28) | 624936 | 49.959 / 0.149 | 10.095 / 48.0 | 16.688 | 17605 / 0 | None (None) |
| outline | plain, one multi-draw per region and layer | 2.003 | 6.01 | 16 (vanilla 28) | 89288 | 49.673 / 0.149 | 1.426 / 48.0 | 2.384 | 17703 / 0 | None (None) |
| occlusion | plain, one multi-draw per region and layer | 4.067 | 11.458 | 16 (vanilla 28) | 421948 | 24.76 / 0.913 | 7.474 / 48.0 | 11.267 | 2813 / 0 | 2.965 (3.523) |
| occlusion_move | plain, one multi-draw per region and layer | 10.997 | 78.38 | 16 (vanilla 28) | 221576 | 21.777 / 0.799 | 3.53 / 48.0 | 5.917 | 3107 / 0 | 3.025 (9.731) |
| occlusion_corner | plain, one multi-draw per region and layer | 6.01 | 81.907 | 16 (vanilla 28) | 122728 | 19.367 / 0.711 | 1.931 / 48.0 | 3.277 | 3500 / 0 | 1.112 (1.11) |
| translucent_move | plain, one multi-draw per region and layer | 12.008 | 249.063 | 16 (vanilla 28) | 827752 | 10.905 / 0.072 | 13.354 / 48.0 | 22.103 | 1512 / 0 | 3.038 (7.579) |
| water_glass_oit | plain, one multi-draw per region and layer | 16.055 | 113.387 | 16 (vanilla 28) | 774952 | 8.575 / 0.043 | 12.482 / 48.0 | 20.693 | 889 / 0 | None (None) |
| translucent_move_oit | plain, one multi-draw per region and layer | 16.033 | 262.701 | 16 (vanilla 28) | 803104 | 6.941 / 0.114 | 12.961 / 48.0 | 21.445 | 2259 / 0 | 3.018 (6.941) |
| flat_plants | plain, one multi-draw per region and layer | 3.005 | 21.037 | 16 (vanilla 28) | 889480 | 5.554 / 0.0 | 14.203 / 64.0 | 23.752 | 1024 / 0 | None (None) |
| renderer_off | plain, one multi-draw per region and layer | 8.013 | 20.034 | 16 (vanilla 28) | 537384 | 1.798 / 0.017 | 8.536 / 48.0 | 14.35 | 537 / 0 | None (None) |
| particles | plain, one multi-draw per region and layer | 2.003 | 8.013 | 16 (vanilla 28) | 8416 | 10.806 / 0.072 | 0.131 / 48.0 | 0.225 | 1556 / 0 | None (None) |
| animation | plain, one multi-draw per region and layer | 2.003 | 10.513 | 16 (vanilla 28) | 19088 | 10.498 / 0.07 | 0.297 / 48.0 | 0.51 | 1656 / 0 | 2.62 (7.94) |
| animated_items | plain, one multi-draw per region and layer | 1.002 | 11.691 | 16 (vanilla 28) | 9304 | 10.397 / 0.071 | 0.146 / 48.0 | 0.248 | 1704 / 0 | 0.622 (0.918) |
| block_entities | plain, one multi-draw per region and layer | 3.005 | 10.017 | 16 (vanilla 28) | 8864 | 9.861 / 0.067 | 0.143 / 48.0 | 0.237 | 1863 / 0 | 1.141 (1.138) |
| lights | plain, one multi-draw per region and layer | 1.002 | 9.015 | 16 (vanilla 28) | 30052 | 18.945 / 0.105 | 0.483 / 32.0 | 0.802 | 16521 / 0 | None (None) |

Translucency, core old-gpu (package 3; the check, mixed frames and dry run gated above):

| scene | Quicksilver's translucent section layers/frame | its draws/frame | vanilla's own layers/frame | mixed frames | OIT stage draws | sorts (ms avg / p95 / max; on render thread) | new index lists uploaded | check: entries / unchecked / misses |
|---|---|---|---|---|---|---|---|---|
| spawn | 142.0 | 8.0 | 0.0 | 0 | 0 | 49 (0.074 / 0.048 / 2.206; 0) | 0 | 31382 / 0 / 0 |
| flythrough | 185.515 | 8.38 | 0.0 | 0 | 0 | 876 (0.038 / 0.039 / 6.551; 0) | 55 | 30239 / 0 / 0 |
| water_glass | 4.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1768 / 0 / 0 |
| nether | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| mobs | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| outline | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| occlusion | 2.0 | 2.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1202 / 0 / 0 |
| occlusion_move | 2.0 | 2.0 | 0.0 | 0 | 0 | 36 (0.007 / 0.009 / 0.01; 0) | 32 | 1202 / 0 / 0 |
| occlusion_corner | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| translucent_move | 7.0 | 2.0 | 0.0 | 0 | 0 | 180 (0.103 / 0.168 / 0.71; 0) | 180 | 3360 / 0 / 0 |
| water_glass_oit | 4.0 | 3.0 | 0.0 | 0 | 879 | 0 (None / None / None; 0) | 0 | 1172 / 0 / 0 |
| translucent_move_oit | 7.0 | 6.0 | 0.0 | 0 | 726 | 0 (None / None / None; 0) | 0 | 1694 / 0 / 0 |
| flat_plants | 3.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1722 / 0 / 0 |
| renderer_off | 2.0 | 2.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1192 / 0 / 0 |
| particles | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| animation | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| animated_items | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| block_entities | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| lights | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |

Visibility, core old-gpu (reported; pop-in and fallbacks gated above):

| scene | sections visible/frame | entities/frame (tested, hidden) | block entities/frame (tested, hidden) | cull ms/frame (max; frames over budget) | section layers missing | ray check: objects / rays / violations / unchecked |
|---|---|---|---|---|---|---|
| spawn | 350.738 | 1.0 (0.0, 0.0) | 11.0 (1.0, 0.0) | 0.036 (0.103; 0) | 0 | 0 / 0 / 0 / 0 |
| flythrough | 433.926 | 1.0 (0.0, 0.0) | 1.135 (0.0, 0.0) | 0.046 (7.209; 0) | 0 | 0 / 0 / 0 / 0 |
| water_glass | 141.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.008; 0) | 0 | 0 / 0 / 0 / 0 |
| nether | 300.0 | 1.0 (0.0, 0.0) | 1.0 (1.0, 0.0) | 0.013 (0.038; 0) | 0 | 0 / 0 / 0 / 0 |
| mobs | 111.0 | 65.0 (64.0, 0.0) | 0.0 (0.0, 0.0) | 0.135 (0.231; 0) | 0 | 0 / 0 / 0 / 0 |
| outline | 29.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.019; 0) | 0 | 0 / 0 / 0 / 0 |
| occlusion | 39.0 | 11.0 (10.0, 1.0) | 9.0 (9.0, 1.0) | 0.064 (0.176; 0) | 0 | 1202 / 639464 / 0 / 0 |
| occlusion_move | 52.358 | 10.0 (9.0, 2.363) | 6.0 (6.0, 2.278) | 0.056 (0.093; 0) | 0 | 2789 / 1509756 / 0 / 0 |
| occlusion_corner | 81.857 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.003; 0) | 0 | 0 / 0 / 0 / 0 |
| translucent_move | 135.146 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.002; 0) | 0 | 0 / 0 / 0 / 0 |
| water_glass_oit | 141.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| translucent_move_oit | 135.207 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| flat_plants | 147.0 | 1.0 (0.0, 0.0) | 1.0 (0.0, 0.0) | 0.001 (0.012; 0) | 0 | 0 / 0 / 0 / 0 |
| renderer_off | 104.0 | 2.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.026; 0) | 0 | 0 / 0 / 0 / 0 |
| particles | 12.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.0; 0) | 0 | 0 / 0 / 0 / 0 |
| animation | 12.0 | 1.0 (0.0, 0.0) | 2.595 (0.0, 0.0) | 0.001 (0.021; 0) | 0 | 0 / 0 / 0 / 0 |
| animated_items | 12.0 | 4.0 (1.0, 0.0) | 0.0 (0.0, 0.0) | 0.01 (0.042; 0) | 0 | 0 / 0 / 0 / 0 |
| block_entities | 9.0 | 1.0 (0.0, 0.0) | 36.0 (31.0, 0.0) | 0.038 (0.151; 0) | 0 | 0 / 0 / 0 / 0 |
| lights | 12.0 | 5.0 (2.0, 0.0) | 1.0 (1.0, 0.0) | 0.025 (0.322; 0) | 0 | 0 / 0 / 0 / 0 |

Occlusion (package 2b), core old-gpu (reported; mode, check, fallbacks and draw calls gated above):

| scene | mode | sections drawn / without culling per frame (culled %) | first pass / tested late / revealed | pyramids/frame | wait ms/frame (when waiting, max; % frames) | readback bytes/frame | check: culled sections / visible pixels |
|---|---|---|---|---|---|---|---|
| spawn | still | 279.15 / 319.72 (12.7) | 279.15 / 0.0 / 0.0 | 0.12 | 0.0 (0.0, 0.0; 0.0) | 1694.12 | 2367 / 0 |
| flythrough | still | 391.15 / 391.82 (0.2) | 391.15 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 0 / 0 |
| water_glass | still | 53.0 / 141.0 (62.4) | 53.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 9680 / 0 |
| nether | still | 44.18 / 187.0 (76.4) | 44.18 / 0.0 / 0.0 | 0.02 | 0.0 (0.0, 0.0; 0.0) | 229.79 | 20400 / 0 |
| mobs | still | 32.0 / 111.0 (71.2) | 32.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 10902 / 0 |
| outline | still | 6.0 / 29.0 (79.3) | 6.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 3450 / 0 |
| occlusion | still | 9.3 / 39.0 (76.2) | 9.3 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 47.92 | 4440 / 0 |
| occlusion_move | still | 52.19 / 52.32 (0.2) | 52.19 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 38 / 0 |
| occlusion_corner | still | 81.72 / 81.85 (0.2) | 81.72 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 26 / 0 |
| translucent_move | still | 134.56 / 135.01 (0.3) | 134.56 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 108 / 0 |
| water_glass_oit | still | 53.0 / 141.0 (62.4) | 53.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 6424 / 0 |
| translucent_move_oit | still | 133.78 / 134.67 (0.7) | 133.78 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 0 / 0 |
| flat_plants | still | 9.0 / 147.0 (93.9) | 9.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 19734 / 0 |
| renderer_off | still | 11.0 / 104.0 (89.4) | 11.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 13857 / 0 |
| particles | still | 8.0 / 12.0 (33.3) | 8.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 600 / 0 |
| animation | still | 9.5 / 12.0 (20.9) | 9.5 / 0.0 / 0.0 | 0.08 | 0.0 (0.0, 0.0; 0.0) | 1152.0 | 306 / 0 |
| animated_items | still | 11.66 / 12.0 (2.8) | 11.66 / 0.0 / 0.0 | 0.31 | 0.0 (0.0, 0.0; 0.0) | 4497.01 | 48 / 0 |
| block_entities | still | 9.0 / 9.0 (0.0) | 9.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 24.0 | 0 / 0 |
| lights | still | 9.0 / 12.0 (25.0) | 9.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 447 / 0 |

Effects, core old-gpu (reported; draw calls per frame by what they draw for; vanilla = measure-old):

| scene | animation draws: vanilla / Quicksilver | particles | sky | weather | clouds | particles alive / drawn per frame | particle tick ms / extract ms | animated sprites (used outside terrain) | per tick changed / redrawn / left out | caught up / late | seen per frame |
|---|---|---|---|---|---|---|---|---|---|---|---|
| spawn | 115.0 / 5.0 | 0.0 / 0.323 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 117.895 / 0.326 | 0.048 / 0.017 | 56 (0) | 23.0 / 1.0 / 22.0 | 0 / 0 | 10.0 |
| flythrough | 115.0 / 5.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.035 / 0.0 | 0.003 / 0.002 | 56 (0) | 23.0 / 1.0 / 22.0 | 0 / 0 | 10.828 |
| water_glass | 108.904 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 53.449 / 53.552 | 0.026 / 0.031 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| nether | 112.717 / 7.105 | 0.854 / 0.863 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 32.551 / 8.039 | 0.063 / 0.01 | 56 (1) | 23.0 / 2.0 / 21.0 | 0 / 0 | 7.0 |
| mobs | 87.234 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (1) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| outline | 76.667 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (1) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| occlusion | 76.923 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.004 / 0.002 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| occlusion_move | 77.181 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.004 / 0.001 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| occlusion_corner | 76.923 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| translucent_move | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 13.145 / 13.104 | 0.005 / 0.007 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| water_glass_oit | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 51.703 / 51.587 | 0.008 / 0.013 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| translucent_move_oit | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 12.293 / 12.256 | 0.004 / 0.007 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| flat_plants | 115.0 / 0.0 | 0.818 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 3.915 / 3.65 | 0.019 / 0.012 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| renderer_off | 77.903 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.002 / 0.002 | 56 (2) | 23.0 / 0.0 / 23.0 | 0 / 0 | 4.0 |
| particles | 76.667 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 66.0 / 66.0 | 0.002 / 0.022 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| animation | 136.793 / 29.132 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 2.8 / 2.798 | 0.004 / 0.006 | 56 (2) | 40.58 / 8.298 / 32.283 | 3 / 0 | 9.988 |
| animated_items | 136.793 / 24.89 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.003 / 0.001 | 56 (8) | 40.564 / 7.032 / 33.531 | 0 / 0 | 8.0 |
| block_entities | 76.667 / 13.322 | 0.985 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 9.43 / 9.428 | 0.003 / 0.007 | 56 (8) | 23.0 / 4.0 / 19.0 | 0 / 0 | 8.0 |
| lights | 76.603 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.005 / 0.003 | 56 (3) | 23.0 / 0.0 / 23.0 | 0 / 0 | 3.0 |

GUI pass, core old-gpu (package 7, reported): draw calls/frame of the game's GUI pass (preparation: item atlas, picture-in-picture), elements, distinct states (fewest possible draws), draws if reordered without changing the picture (text counted as overlapping everything; in brackets as overlapping nothing, an upper bound); Quicksilver / vanilla (measure run):

| scene | GUI draws/frame | preparation draws/frame | elements/frame | states/frame | reordered draws/frame |
|---|---|---|---|---|---|
| spawn | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| flythrough | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| water_glass | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| nether | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| mobs | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| outline | 3.0 / 3.0 | 0.0 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 (pipelines 3.0, textures 2.0, scissors 1.0) | 3.0 / 3.0 (3.0 / 3.0) |
| occlusion | 3.0 / 3.0 | 0.0 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 (pipelines 3.0, textures 2.0, scissors 1.0) | 3.0 / 3.0 (3.0 / 3.0) |
| occlusion_move | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| occlusion_corner | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| translucent_move | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| water_glass_oit | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| translucent_move_oit | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| flat_plants | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| renderer_off | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| particles | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| animation | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| animated_items | 4.0 / 4.0 | 3.0 / 3.0 | 9.0 / 9.0 | 4.0 / 4.0 (pipelines 4.0, textures 3.0, scissors 1.0) | 4.0 / 4.0 (4.0 / 4.0) |
| block_entities | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| lights | 4.0 / 4.0 | 0.0 / 0.0 | 5.0 / 5.0 | 4.0 / 4.0 (pipelines 4.0, textures 3.0, scissors 1.0) | 4.0 / 4.0 (4.0 / 4.0) |

### Counts, core vulkan

| scene | draw calls/frame (avg, or median where marked) | uploads/frame (median) | upload bytes/frame (median) | heap after GC MB | direct MB |
|---|---|---|---|---|---|
| spawn | 13.31 (base 14.05) | 14 (base 15) | 21400 (base 27764) | 290.78 (base 257.2) | 8.29 (against vanilla, below) |
| flythrough | 13.06 (reported, not gated) | 42 (reported, not gated) | 838444 (reported, not gated) | 311.37 (base 318.06) | 3.71 (against vanilla, below) |
| water_glass | 8.8 (base 9.0) | 15 (base 15) | 11952 (base 15108) | 270.36 (base 244.39) | 8.29 (against vanilla, below) |
| nether | 12.98 (base 15.71) | 12 (base 12) | 9804 (base 19912) | 291.63 (base 268.95) | 8.29 (against vanilla, below) |
| mobs | 12.72 (base 19.97) | 16 (base 17) | 613452 (base 1008176) | 291.12 (base 264.31) | 8.29 (against vanilla, below) |
| outline | 9.67 (base 10.67) | 18 (base 18) | 5596 (base 6356) | 289.82 (base 264.58) | 8.29 (against vanilla, below) |
| occlusion | 15.68 (base 15.67) | 17 (base 15) | 116208 (base 126356) | 243.0 (base 264.78) | 4.23 (against vanilla, below) |
| occlusion_move | 12.37 (reported, not gated) | 15 (reported, not gated) | 82544 (reported, not gated) | 242.66 (base 265.16) | 4.23 (against vanilla, below) |
| occlusion_corner | 5.67 (reported, not gated) | 14 (reported, not gated) | 4756 (reported, not gated) | 247.23 (base 266.66) | 4.23 (against vanilla, below) |
| translucent_move | 9.0 (reported, not gated) | 15 (reported, not gated) | 10840 (reported, not gated) | 248.84 (base 268.35) | 3.98 (against vanilla, below) |
| water_glass_oit | 14.0 (base 14.0) | 15 (base 15) | 11728 (base 15024) | 236.48 (base 245.99) | 3.71 (against vanilla, below) |
| translucent_move_oit | 14.0 (reported, not gated) | 15 (reported, not gated) | 10916 (reported, not gated) | 237.97 (base 248.38) | 3.71 (against vanilla, below) |
| flat_plants | 8.75 (base 18.96) | 15 (base 15) | 4476 (base 9864) | 240.69 (base 248.07) | 3.71 (against vanilla, below) |
| renderer_off | 7.69 (base 7.83) | 14 (base 14) | 3444 (base 7180) | 235.67 (base 241.13) | 3.46 (against vanilla, below) |
| particles | 9.67 (base 9.67) | 15 (base 15) | 9124 (base 17128) | 238.5 (base 261.4) | 3.98 (against vanilla, below) |
| animation | 45 median (avg 37.1) (base 49) | 15 (base 15) | 2128 (base 2056) | 235.51 (base 260.68) | 3.98 (against vanilla, below) |
| animated_items | 55 median (avg 44.16) (base 60) | 24 (base 23) | 22100 (base 21940) | 235.51 (base 239.74) | 3.98 (against vanilla, below) |
| block_entities | 34.1 (base 34.15) | 17 (base 17) | 95052 (base 94912) | 235.17 (base 236.53) | 3.98 (against vanilla, below) |
| lights | 14.68 (base 14.67) | 17 (base 17) | 33664 (base 33664) | 297.67 (base 265.79) | 8.23 (against vanilla, below) |

Draw calls against vanilla measured in the same run (measure-vk), core vulkan: average and median per frame; translucent scenes (ci/vanilla-draw-calls.json) at most vanilla's, the others at most vanilla's x 1.10 + 2:

| scene | Quicksilver avg / median (fps) | vanilla avg / median (fps) | gated on |
|---|---|---|---|
| spawn | 13.31 / 13 (12.71) | 123.15 / 123 (8.7) | median and average, x 1.10 + 2 |
| flythrough | 13.06 / 13 (6.16) | 123.06 / 123 (8.93) | median and average, at most vanilla + 2 |
| water_glass | 8.8 / 9 (24.09) | 124.0 / 124 (14.4) | median, at most vanilla |
| nether | 12.98 / 16 (27.1) | 120.76 / 121 (14.29) | median, x 1.10 + 2 |
| mobs | 12.72 / 13 (27.64) | 134.0 / 134 (17.87) | median, x 1.10 + 2 |
| outline | 9.67 / 10 (29.92) | 88.38 / 126 (29.59) | median, x 1.10 + 2 |
| occlusion | 15.68 / 16 (29.59) | 97.85 / 136 (29.78) | median and average, x 1.10 + 2 |
| occlusion_move | 12.37 / 13 (29.39) | 95.25 / 133 (29.66) | median and average, x 1.10 + 2 |
| occlusion_corner | 5.67 / 6 (29.7) | 83.03 / 121 (29.74) | median and average, x 1.10 + 2 |
| translucent_move | 9.0 / 9 (17.61) | 124.0 / 124 (18.9) | median, at most vanilla |
| water_glass_oit | 14.0 / 14 (10.0) | 129.0 / 129 (10.28) | median, at most vanilla |
| translucent_move_oit | 14.0 / 14 (8.33) | 129.0 / 129 (9.62) | median and average, at most vanilla |
| flat_plants | 8.75 / 9 (24.97) | 104.71 / 124 (23.74) | median, x 1.10 + 2 |
| renderer_off | 7.69 / 8 (29.01) | 91.15 / 123 (27.51) | median, x 1.10 + 2 |
| particles | 9.67 / 10 (29.87) | 86.72 / 125 (29.82) | median and average, x 1.10 + 2 |
| animation | 37.1 / 45 (29.79) | 144.98 / 179 (29.87) | median, x 1.10 + 2 |
| animated_items | 44.16 / 55 (29.69) | 156.11 / 190 (29.86) | median, x 1.10 + 2 |
| block_entities | 34.1 / 41 (29.85) | 97.47 / 136 (29.95) | median and average, x 1.10 + 2 |
| lights | 14.68 / 15 (29.45) | 93.79 / 132 (29.79) | median and average, x 1.10 + 2 |

Direct buffers against vanilla measured in the same run (measure-vk), core vulkan (MB at the end of each scene; at most vanilla's + 4.0, one step of the JVM's direct pool). Gated without Netty's pooled network buffers where both runs' benches show them in the JVM's pool (run-time fix, 2026-11-26: when the pool takes another chunk is packet timing, the same code in both runs):

| scene | Quicksilver end / peak | vanilla end / peak | of which Netty (Quicksilver / vanilla, end) | gated: Quicksilver end / peak | gated: vanilla end / peak | limit end / peak | ceiling (baseline x 1.10 + 8.0) |
|---|---|---|---|---|---|---|---|
| spawn | 8.29 / 8.29 | 3.98 / 3.98 | 7.54 / 3.29 | 0.75 / 0.75 | 0.69 / 0.69 | 4.69 / 4.69 | 12.38 |
| flythrough | 3.71 / 3.71 | 3.46 / 3.46 | 3.02 / 2.77 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 12.65 |
| water_glass | 8.29 / 8.29 | 3.98 / 3.98 | 7.54 / 3.29 | 0.75 / 0.75 | 0.69 / 0.69 | 4.69 / 4.69 | 12.65 |
| nether | 8.29 / 8.29 | 3.98 / 3.98 | 7.54 / 3.29 | 0.75 / 0.75 | 0.69 / 0.69 | 4.69 / 4.69 | 12.65 |
| mobs | 8.29 / 8.29 | 3.98 / 3.98 | 7.54 / 3.29 | 0.75 / 0.75 | 0.69 / 0.69 | 4.69 / 4.69 | 14.85 |
| outline | 8.29 / 8.29 | 3.98 / 3.98 | 7.54 / 3.29 | 0.75 / 0.75 | 0.69 / 0.69 | 4.69 / 4.69 | 12.08 |
| occlusion | 4.23 / 4.23 | 4.23 / 4.23 | 3.54 / 3.54 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 12.38 |
| occlusion_move | 4.23 / 4.23 | 4.23 / 4.23 | 3.54 / 3.54 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 12.65 |
| occlusion_corner | 4.23 / 4.23 | 4.23 / 4.23 | 3.54 / 3.54 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 12.08 |
| translucent_move | 3.98 / 3.98 | 4.23 / 4.23 | 3.29 / 3.54 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 14.01 |
| water_glass_oit | 3.71 / 3.71 | 3.46 / 3.46 | 3.02 / 2.77 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 11.81 |
| translucent_move_oit | 3.71 / 3.71 | 3.46 / 3.46 | 3.02 / 2.77 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 11.81 |
| flat_plants | 3.71 / 3.71 | 3.46 / 3.46 | 3.02 / 2.77 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 14.58 |
| renderer_off | 3.46 / 3.46 | 3.2 / 3.2 | 2.77 / 2.51 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 12.51 |
| particles | 3.98 / 3.98 | 4.23 / 4.23 | 3.29 / 3.54 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 14.58 |
| animation | 3.98 / 3.98 | 4.23 / 4.23 | 3.29 / 3.54 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 14.58 |
| animated_items | 3.98 / 3.98 | 4.23 / 4.23 | 3.29 / 3.54 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 14.58 |
| block_entities | 3.98 / 3.98 | 4.23 / 4.23 | 3.29 / 3.54 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 12.65 |
| lights | 8.23 / 8.23 | 3.98 / 3.98 | 7.54 / 3.29 | 0.69 / 0.69 | 0.69 / 0.69 | 4.69 / 4.69 | 13.8 |

Terrain GPU memory, core vulkan (MB; reserved in the Quicksilver run must not be more than vanilla's):

| scene | Quicksilver run reserved / used | of which Quicksilver's arenas | of which vanilla's heaps | vanilla (measure run) reserved / used |
|---|---|---|---|---|
| spawn | 64.0 / 23.297 | 64.0 / 23.297 | 0.0 / 0.0 | 416.0 / 38.793 |
| flythrough | 144.0 / 84.068 | 144.0 / 84.068 | 0.0 / 0.0 | 416.0 / 150.428 |
| water_glass | 64.0 / 12.727 | 64.0 / 12.727 | 0.0 / 0.0 | 416.0 / 21.555 |
| nether | 36.0 / 15.326 | 36.0 / 15.326 | 0.0 / 0.0 | 256.0 / 26.875 |
| mobs | 28.0 / 10.095 | 28.0 / 10.095 | 0.0 / 0.0 | 416.0 / 17.527 |
| outline | 28.0 / 1.426 | 28.0 / 1.426 | 0.0 / 0.0 | 256.0 / 2.486 |
| occlusion | 56.0 / 2.125 | 56.0 / 2.125 | 0.0 / 0.0 | 416.0 / 3.576 |
| occlusion_move | 56.0 / 3.417 | 56.0 / 3.417 | 0.0 / 0.0 | 416.0 / 5.691 |
| occlusion_corner | 56.0 / 1.931 | 56.0 / 1.931 | 0.0 / 0.0 | 128.0 / 3.436 |
| translucent_move | 36.0 / 13.361 | 36.0 / 13.361 | 0.0 / 0.0 | 416.0 / 22.816 |
| water_glass_oit | 28.0 / 12.482 | 28.0 / 12.482 | 0.0 / 0.0 | 416.0 / 21.555 |
| translucent_move_oit | 28.0 / 12.968 | 28.0 / 12.968 | 0.0 / 0.0 | 416.0 / 22.133 |
| flat_plants | 44.0 / 14.071 | 44.0 / 14.071 | 0.0 / 0.0 | 416.0 / 24.283 |
| renderer_off | 24.0 / 8.536 | 24.0 / 8.536 | 0.0 / 0.0 | 416.0 / 15.085 |
| particles | 36.0 / 0.131 | 36.0 / 0.131 | 0.0 / 0.0 | 128.0 / 0.235 |
| animation | 36.0 / 0.297 | 36.0 / 0.297 | 0.0 / 0.0 | 256.0 / 0.536 |
| animated_items | 36.0 / 0.146 | 36.0 / 0.146 | 0.0 / 0.0 | 128.0 / 0.26 |
| block_entities | 36.0 / 0.142 | 36.0 / 0.142 | 0.0 / 0.0 | 256.0 / 0.247 |
| lights | 8.0 / 0.492 | 8.0 / 0.492 | 0.0 / 0.0 | 256.0 / 0.836 |


Package 4b, core vulkan: Quicksilver's terrain triangles per frame (with every face, as before 4b), and the largest upload bytes in one frame (all of the frame's uploads), frames over 50 ms and sections waiting; vanilla from measure-vk:

| scene | triangles/frame (every face) | left out % | ranges per section layer | largest upload bytes in one frame: Quicksilver / vanilla | Quicksilver terrain bytes, largest frame (budget avg) | frames over 50 ms: Quicksilver / vanilla | sections waiting avg / max |
|---|---|---|---|---|---|---|---|
| spawn | 437460.079 (596185.772) | 26.624 | 1.19 | 365344 / 549644 | 341632 (2097152.0) | 254 / 173 | 0.0 / 0 |
| flythrough | 535164.066 (856141.934) | 37.491 | 1.086 | 2124116 / 7048316 | 2096328 (2097152.0) | 122 / 178 | 8.943 / 48 |
| water_glass | 112816.058 (196854.412) | 42.691 | 1.133 | 13632 / 16600 | 0 (2097152.0) | 126 / 288 | 0.0 / 0 |
| nether | 34943.63 (51613.183) | 32.297 | 1.889 | 134160 / 463016 | 118976 (2097152.0) | 15 / 285 | 0.0 / 0 |
| mobs | 61517.042 (109663.949) | 43.904 | 0.967 | 613452 / 616352 | 0 (2097152.0) | 20 / 357 | 0.0 / 0 |
| outline | 1057.763 (2295.826) | 53.927 | 1.0 | 5596 / 6356 | 0 (2097152.0) | 0 / 6 | 0.0 / 0 |
| occlusion | 3702.243 (5717.642) | 35.249 | 1.182 | 116208 / 425708 | 0 (2097152.0) | 7 / 0 | 0.0 / 0 |
| occlusion_move | 49655.465 (87154.245) | 43.026 | 1.236 | 691632 / 1143344 | 614976 (2097152.0) | 13 / 4 | 0.0 / 0 |
| occlusion_corner | 27768.179 (60484.442) | 54.09 | 1.272 | 36188 / 59512 | 31552 (2097152.0) | 1 / 4 | 0.0 / 0 |
| translucent_move | 209453.159 (373181.443) | 43.874 | 1.187 | 766944 / 1333780 | 756736 (2097152.0) | 348 / 314 | 0.0 / 0 |
| water_glass_oit | 113147.739 (197433.166) | 42.691 | 1.133 | 13408 / 16600 | 0 (2097152.0) | 199 / 205 | 0.0 / 0 |
| translucent_move_oit | 209230.747 (372450.133) | 43.823 | 1.186 | 734920 / 1279276 | 724864 (2097152.0) | 166 / 192 | 0.0 / 0 |
| flat_plants | 5350.701 (8727.455) | 38.691 | 1.048 | 4812 / 9744 | 0 (2097152.0) | 127 / 27 | 0.0 / 0 |
| renderer_off | 21136.622 (39993.575) | 47.15 | 1.001 | 100620 / 226476 | 93696 (2097152.0) | 11 / 17 | 0.0 / 0 |
| particles | 1698.836 (3676.137) | 53.787 | 1.0 | 9124 / 9204 | 0 (2097152.0) | 0 / 1 | 0.0 / 0 |
| animation | 2965.258 (5103.725) | 41.9 | 1.093 | 86704 / 150232 | 84608 (2097152.0) | 0 / 0 | 0.0 / 0 |
| animated_items | 2118.391 (4601.865) | 53.967 | 1.0 | 79736 / 122964 | 57728 (2097152.0) | 16 / 13 | 0.0 / 0 |
| block_entities | 3461.799 (4439.436) | 22.022 | 1.6 | 137076 / 168488 | 41472 (2097152.0) | 2 / 0 | 0.0 / 0 |
| lights | 11114.871 (14809.143) | 24.946 | 1.667 | 33664 / 33624 | 0 (2097152.0) | 13 / 2 | 0.0 / 0 |

Package 4c, core vulkan: meshing ms per section over each bench (sections in brackets), Quicksilver's mesher against vanilla's compiler in measure-vk:

| scene | Quicksilver ms/section (sections) | vanilla ms/section (sections) | Quicksilver / vanilla | while measuring: Quicksilver ms/section (sections) | to vanilla's compiler this bench | checked / mismatched since start-up | same sections, same thread: Quicksilver / vanilla's compiler ms (mean) | median (gated) |
|---|---|---|---|---|---|---|---|---|
| spawn | 2.097 (120) | 2.909 (124) | 0.721 | 1.977 (59) | 0 | 6171 / 0 | 2.947 / 4.308 | 1.957 / 2.86 |
| flythrough | 4.955 (1580) | 3.511 (1691) | 1.411 | 4.959 (1577) | 0 | 1474 / 0 | 6.27 / 8.939 | 3.753 / 5.671 |
| water_glass | 1.109 (15) | 1.906 (14) | 0.582 | None (0) | 0 | 6499 / 0 | 2.939 / 4.278 | 1.948 / 2.842 |
| nether | 2.015 (20) | 2.37 (29) | 0.85 | 1.798 (5) | 0 | 7143 / 0 | 2.921 / 4.209 | 1.923 / 2.785 |
| mobs | 1.808 (75) | 2.928 (68) | 0.617 | None (0) | 0 | 7381 / 0 | 2.913 / 4.192 | 1.917 / 2.776 |
| outline | 0.255 (12) | 0.357 (12) | 0.714 | None (0) | 0 | 7441 / 0 | 2.905 / 4.184 | 1.914 / 2.771 |
| occlusion | 1.355 (32) | 0.557 (45) | 2.433 | None (0) | 0 | 986 / 0 | 10.732 / 14.963 | 8.079 / 10.914 |
| occlusion_move | 1.996 (50) | 0.965 (66) | 2.068 | 3.895 (15) | 0 | 1144 / 0 | 9.584 / 13.341 | 6.652 / 9.633 |
| occlusion_corner | 1.211 (105) | 0.621 (110) | 1.95 | 1.162 (1) | 0 | 1429 / 0 | 8.188 / 11.222 | 4.826 / 7.454 |
| translucent_move | 3.083 (86) | 2.328 (109) | 1.324 | 3.798 (33) | 0 | 656 / 0 | 12.241 / 16.069 | 7.241 / 10.17 |
| water_glass_oit | 4.156 (155) | 2.636 (153) | 1.577 | None (0) | 0 | 310 / 0 | 12.491 / 15.647 | 5.746 / 7.297 |
| translucent_move_oit | 3.604 (216) | 3.139 (215) | 1.148 | 4.573 (25) | 0 | 884 / 0 | 6.842 / 8.908 | 3.089 / 4.348 |
| flat_plants | 2.15 (85) | 0.977 (93) | 2.201 | None (0) | 0 | 464 / 0 | 7.567 / 9.528 | 2.739 / 3.759 |
| renderer_off | 0.859 (25) | 0.537 (27) | 1.6 | 1.742 (1) | 0 | 279 / 0 | 7.623 / 9.61 | 3.961 / 5.919 |
| particles | 0.314 (30) | 0.193 (24) | 1.627 | None (0) | 0 | 683 / 0 | 11.783 / 15.464 | 6.761 / 9.602 |
| animation | 0.941 (18) | 0.67 (18) | 1.404 | 1.387 (4) | 0 | 756 / 0 | 10.732 / 14.064 | 5.603 / 8.343 |
| animated_items | 0.312 (43) | 0.286 (32) | 1.091 | 1.175 (2) | 0 | 786 / 0 | 10.346 / 13.551 | 5.334 / 7.598 |
| block_entities | 0.942 (80) | 0.701 (83) | 1.344 | 1.458 (1) | 0 | 868 / 0 | 9.464 / 12.38 | 3.905 / 6.437 |
| lights | 2.765 (21) | 1.776 (21) | 1.557 | None (0) | 0 | 7765 / 0 | 5.156 / 7.225 | 2.934 / 4.399 |

Terrain module, core vulkan (reported, not gated):

| scene | path | Quicksilver draws/frame | section layers/frame | bytes per vertex | live vertices | % vertices with a position / UV rounded | arena MB used / allocated | vanilla format would need MB | layers taken / kept by vanilla | meshing ms/section (vanilla mesher p95) |
|---|---|---|---|---|---|---|---|---|---|---|
| spawn | indirect, one multi-draw per arena and layer | 3.012 | 667.398 | 16 (vanilla 28) | 1405332 | 58.088 / 0.113 | 23.297 / 64.0 | 37.526 | 15353 / 0 | 1.977 (3.072) |
| flythrough | indirect, one multi-draw per arena and layer | 3.025 | 867.377 | 16 (vanilla 28) | 5089016 | 15.696 / 0.966 | 84.068 / 144.0 | 135.891 | 6612 / 0 | 4.959 (13.244) |
| water_glass | indirect, one multi-draw per arena and layer | 3.006 | 105.218 | 16 (vanilla 28) | 788876 | 55.344 / 0.11 | 12.727 / 64.0 | 21.065 | 16033 / 0 | None (None) |
| nether | indirect, one multi-draw per arena and layer | 2.004 | 51.989 | 16 (vanilla 28) | 961520 | 52.279 / 0.148 | 15.326 / 36.0 | 25.675 | 17098 / 0 | 1.798 (2.011) |
| mobs | indirect, one multi-draw per arena and layer | 2.004 | 60.108 | 16 (vanilla 28) | 624936 | 50.088 / 0.141 | 10.095 / 28.0 | 16.688 | 17678 / 0 | None (None) |
| outline | indirect, one multi-draw per arena and layer | 1.002 | 6.01 | 16 (vanilla 28) | 89288 | 49.807 / 0.141 | 1.426 / 28.0 | 2.384 | 17775 / 0 | None (None) |
| occlusion | indirect, one multi-draw per arena and layer | 2.003 | 11.019 | 16 (vanilla 28) | 132436 | 20.636 / 0.6 | 2.125 / 56.0 | 3.536 | 2138 / 0 | None (None) |
| occlusion_move | indirect, one multi-draw per arena and layer | 3.002 | 76.256 | 16 (vanilla 28) | 212028 | 17.647 / 0.509 | 3.417 / 56.0 | 5.662 | 2437 / 0 | 3.895 (9.505) |
| occlusion_corner | indirect, one multi-draw per arena and layer | 1.002 | 81.949 | 16 (vanilla 28) | 122728 | 15.295 / 0.441 | 1.931 / 56.0 | 3.277 | 2826 / 0 | 1.162 (1.16) |
| translucent_move | indirect, one multi-draw per arena and layer | 3.009 | 248.634 | 16 (vanilla 28) | 827752 | 9.129 / 0.084 | 13.361 / 36.0 | 22.103 | 1469 / 0 | 3.798 (10.296) |
| water_glass_oit | indirect, one multi-draw per arena and layer | 5.025 | 113.568 | 16 (vanilla 28) | 774952 | 8.547 / 0.042 | 12.482 / 28.0 | 20.693 | 887 / 0 | None (None) |
| translucent_move_oit | indirect, one multi-draw per arena and layer | 5.03 | 262.247 | 16 (vanilla 28) | 803076 | 6.82 / 0.111 | 12.968 / 28.0 | 21.444 | 2270 / 0 | 4.573 (11.558) |
| flat_plants | indirect, one multi-draw per arena and layer | 3.006 | 21.042 | 16 (vanilla 28) | 880560 | 5.661 / 0.0 | 14.071 / 44.0 | 23.513 | 995 / 0 | None (None) |
| renderer_off | indirect, one multi-draw per arena and layer | 3.005 | 21.209 | 16 (vanilla 28) | 537372 | 1.808 / 0.018 | 8.536 / 24.0 | 14.349 | 529 / 0 | 1.742 (1.74) |
| particles | indirect, one multi-draw per arena and layer | 1.002 | 8.013 | 16 (vanilla 28) | 8416 | 9.05 / 0.083 | 0.131 / 36.0 | 0.225 | 1511 / 0 | None (None) |
| animation | indirect, one multi-draw per arena and layer | 2.003 | 10.767 | 16 (vanilla 28) | 19088 | 8.783 / 0.081 | 0.297 / 36.0 | 0.51 | 1611 / 0 | 1.387 (1.88) |
| animated_items | indirect, one multi-draw per arena and layer | 1.002 | 11.697 | 16 (vanilla 28) | 9304 | 8.696 / 0.082 | 0.146 / 36.0 | 0.248 | 1659 / 0 | 1.175 (1.863) |
| block_entities | indirect, one multi-draw per arena and layer | 2.003 | 10.017 | 16 (vanilla 28) | 8864 | 8.25 / 0.077 | 0.142 / 36.0 | 0.237 | 1815 / 0 | 1.458 (1.456) |
| lights | indirect, one multi-draw per arena and layer | 1.002 | 9.015 | 16 (vanilla 28) | 30544 | 19.033 / 0.093 | 0.492 / 8.0 | 0.816 | 16459 / 0 | None (None) |

Translucency, core vulkan (package 3; the check, mixed frames and dry run gated above):

| scene | Quicksilver's translucent section layers/frame | its draws/frame | vanilla's own layers/frame | mixed frames | OIT stage draws | sorts (ms avg / p95 / max; on render thread) | new index lists uploaded | check: entries / unchecked / misses |
|---|---|---|---|---|---|---|---|---|
| spawn | 142.0 | 1.0 | 0.0 | 0 | 0 | 47 (0.028 / 0.046 / 0.054; 0) | 0 | 36210 / 0 / 0 |
| flythrough | 183.065 | 1.0 | 0.0 | 0 | 0 | 842 (0.029 / 0.042 / 3.076; 0) | 37 | 22517 / 0 / 0 |
| water_glass | 4.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1928 / 0 / 0 |
| nether | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| mobs | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| outline | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| occlusion | 2.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1186 / 0 / 0 |
| occlusion_move | 2.0 | 1.0 | 0.0 | 0 | 0 | 36 (0.009 / 0.03 / 0.031; 0) | 32 | 1176 / 0 / 0 |
| occlusion_corner | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| translucent_move | 7.0 | 1.0 | 0.0 | 0 | 0 | 180 (0.102 / 0.178 / 0.197; 0) | 180 | 2471 / 0 / 0 |
| water_glass_oit | 4.0 | 3.0 | 0.0 | 0 | 600 | 0 (None / None / None; 0) | 0 | 800 / 0 / 0 |
| translucent_move_oit | 7.0 | 3.0 | 0.0 | 0 | 501 | 0 (None / None / None; 0) | 0 | 1169 / 0 / 0 |
| flat_plants | 3.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1500 / 0 / 0 |
| renderer_off | 2.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1160 / 0 / 0 |
| particles | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| animation | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| animated_items | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| block_entities | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| lights | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |

Visibility, core vulkan (reported; pop-in and fallbacks gated above):

| scene | sections visible/frame | entities/frame (tested, hidden) | block entities/frame (tested, hidden) | cull ms/frame (max; frames over budget) | section layers missing | ray check: objects / rays / violations / unchecked |
|---|---|---|---|---|---|---|
| spawn | 350.494 | 1.0 (0.0, 0.0) | 11.0 (1.0, 0.0) | 0.028 (0.075; 0) | 0 | 0 / 0 / 0 / 0 |
| flythrough | 429.902 | 1.0 (0.0, 0.0) | 1.236 (0.0, 0.0) | 0.001 (0.011; 0) | 0 | 0 / 0 / 0 / 0 |
| water_glass | 141.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| nether | 300.0 | 1.0 (0.0, 0.0) | 1.0 (1.0, 0.0) | 0.016 (0.044; 0) | 0 | 0 / 0 / 0 / 0 |
| mobs | 111.0 | 65.0 (64.0, 0.0) | 0.0 (0.0, 0.0) | 0.12 (1.464; 0) | 0 | 0 / 0 / 0 / 0 |
| outline | 29.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.0; 0) | 0 | 0 / 0 / 0 / 0 |
| occlusion | 45.0 | 11.0 (10.0, 1.0) | 9.0 (9.0, 1.0) | 0.062 (0.176; 0) | 0 | 1186 / 630952 / 0 / 0 |
| occlusion_move | 51.354 | 10.0 (9.0, 2.369) | 6.0 (6.0, 2.282) | 0.056 (0.182; 0) | 0 | 2735 / 1480834 / 0 / 0 |
| occlusion_corner | 81.855 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.02; 0) | 0 | 0 / 0 / 0 / 0 |
| translucent_move | 134.156 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.002; 0) | 0 | 0 / 0 / 0 / 0 |
| water_glass_oit | 141.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| translucent_move_oit | 133.994 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| flat_plants | 145.0 | 1.0 (0.0, 0.0) | 1.0 (0.0, 0.0) | 0.001 (0.018; 0) | 0 | 0 / 0 / 0 / 0 |
| renderer_off | 104.0 | 2.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.02; 0) | 0 | 0 / 0 / 0 / 0 |
| particles | 12.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| animation | 12.0 | 1.0 (0.0, 0.0) | 2.595 (0.0, 0.0) | 0.001 (0.02; 0) | 0 | 0 / 0 / 0 / 0 |
| animated_items | 12.0 | 4.0 (1.0, 0.0) | 0.0 (0.0, 0.0) | 0.007 (0.029; 0) | 0 | 0 / 0 / 0 / 0 |
| block_entities | 9.0 | 1.0 (0.0, 0.0) | 36.0 (31.0, 0.0) | 0.044 (0.141; 0) | 0 | 0 / 0 / 0 / 0 |
| lights | 12.0 | 5.0 (2.0, 0.0) | 1.0 (1.0, 0.0) | 0.023 (0.099; 0) | 0 | 0 / 0 / 0 / 0 |

Occlusion (package 2b), core vulkan (reported; mode, check, fallbacks and draw calls gated above):

| scene | mode | sections drawn / without culling per frame (culled %) | first pass / tested late / revealed | pyramids/frame | wait ms/frame (when waiting, max; % frames) | readback bytes/frame | check: culled sections / visible pixels |
|---|---|---|---|---|---|---|---|
| spawn | still | 281.35 / 319.48 (11.9) | 281.35 / 0.0 / 0.0 | 0.11 | 0.0 (0.0, 0.0; 0.0) | 1581.18 | 2360 / 0 |
| flythrough | still | 383.46 / 383.91 (0.1) | 383.46 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 0 / 0 |
| water_glass | still | 53.0 / 141.0 (62.4) | 53.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 10560 / 0 |
| nether | still | 42.54 / 187.0 (77.3) | 42.54 / 0.0 / 0.0 | 0.01 | 0.0 (0.0, 0.0; 0.0) | 132.84 | 19500 / 0 |
| mobs | still | 32.0 / 111.0 (71.2) | 32.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 10902 / 0 |
| outline | still | 6.0 / 29.0 (79.3) | 6.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 3450 / 0 |
| occlusion | still | 9.0 / 45.0 (80.0) | 9.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 5328 / 0 |
| occlusion_move | still | 51.12 / 51.3 (0.4) | 51.12 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 0 / 0 |
| occlusion_corner | still | 81.76 / 81.85 (0.1) | 81.76 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 0 / 0 |
| translucent_move | still | 133.97 / 133.97 (0.0) | 133.97 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 40.79 | 0 / 0 |
| water_glass_oit | still | 53.0 / 141.0 (62.4) | 53.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 4312 / 0 |
| translucent_move_oit | still | 132.58 / 133.22 (0.5) | 132.58 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 0 / 0 |
| flat_plants | still | 9.0 / 145.0 (93.8) | 9.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 17000 / 0 |
| renderer_off | still | 11.64 / 104.0 (88.8) | 11.64 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 24.83 | 13299 / 0 |
| particles | still | 8.0 / 12.0 (33.3) | 8.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 600 / 0 |
| animation | still | 9.74 / 12.0 (18.8) | 9.74 / 0.0 / 0.0 | 0.08 | 0.0 (0.0, 0.0; 0.0) | 1157.79 | 333 / 0 |
| animated_items | still | 11.67 / 12.0 (2.8) | 11.67 / 0.0 / 0.0 | 0.31 | 0.0 (0.0, 0.0; 0.0) | 4404.71 | 48 / 0 |
| block_entities | still | 9.0 / 9.0 (0.0) | 9.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 24.12 | 0 / 0 |
| lights | still | 9.0 / 12.0 (25.0) | 9.0 / 0.0 / 0.0 | 0.0 | 0.0 (0.0, 0.0; 0.0) | 0.0 | 441 / 0 |

Effects, core vulkan (reported; draw calls per frame by what they draw for; vanilla = measure-vk):

| scene | animation draws: vanilla / Quicksilver | particles | sky | weather | clouds | particles alive / drawn per frame | particle tick ms / extract ms | animated sprites (used outside terrain) | per tick changed / redrawn / left out | caught up / late | seen per frame |
|---|---|---|---|---|---|---|---|---|---|---|---|
| spawn | 115.0 / 5.0 | 0.15 / 0.205 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 85.254 / 0.314 | 0.031 / 0.007 | 56 (0) | 23.0 / 1.0 / 22.0 | 0 / 0 | 10.0 |
| flythrough | 115.0 / 5.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.353 / 0.0 | 0.004 / 0.004 | 56 (0) | 23.0 / 1.0 / 22.0 | 0 / 0 | 10.829 |
| water_glass | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 52.563 / 52.587 | 0.018 / 0.021 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| nether | 115.0 / 7.301 | 0.761 / 0.941 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 45.778 / 13.685 | 0.071 / 0.011 | 56 (1) | 23.0 / 2.0 / 21.0 | 0 / 0 | 7.0 |
| mobs | 115.0 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (1) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| outline | 77.703 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (1) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| occlusion | 77.181 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.004 / 0.001 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| occlusion_move | 77.572 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.003 / 0.001 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| occlusion_corner | 77.311 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| translucent_move | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 12.246 / 12.261 | 0.008 / 0.01 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| water_glass_oit | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 51.733 / 51.765 | 0.013 / 0.02 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| translucent_move_oit | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 12.815 / 12.874 | 0.005 / 0.012 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| flat_plants | 95.874 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 3.678 / 3.412 | 0.016 / 0.01 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| renderer_off | 83.427 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.003 / 0.001 | 56 (2) | 23.0 / 0.0 / 23.0 | 0 / 0 | 4.0 |
| particles | 77.052 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 66.0 / 66.0 | 0.006 / 0.043 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| animation | 137.308 / 29.344 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 2.798 / 2.797 | 0.002 / 0.006 | 56 (2) | 40.564 / 8.292 / 32.272 | 3 / 0 | 9.987 |
| animated_items | 137.444 / 25.184 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.0 | 56 (8) | 40.564 / 7.032 / 33.531 | 0 / 0 | 8.0 |
| block_entities | 76.731 / 13.389 | 0.955 / 0.914 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 12.103 / 12.107 | 0.003 / 0.006 | 56 (8) | 23.0 / 4.0 / 19.0 | 0 / 0 | 8.0 |
| lights | 77.118 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.005 / 0.002 | 56 (3) | 23.0 / 0.0 / 23.0 | 0 / 0 | 3.0 |

GUI pass, core vulkan (package 7, reported): draw calls/frame of the game's GUI pass (preparation: item atlas, picture-in-picture), elements, distinct states (fewest possible draws), draws if reordered without changing the picture (text counted as overlapping everything; in brackets as overlapping nothing, an upper bound); Quicksilver / vanilla (measure run):

| scene | GUI draws/frame | preparation draws/frame | elements/frame | states/frame | reordered draws/frame |
|---|---|---|---|---|---|
| spawn | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| flythrough | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| water_glass | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| nether | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| mobs | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| outline | 3.0 / 3.0 | 0.0 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 (pipelines 3.0, textures 2.0, scissors 1.0) | 3.0 / 3.0 (3.0 / 3.0) |
| occlusion | 3.0 / 3.0 | 0.0 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 (pipelines 3.0, textures 2.0, scissors 1.0) | 3.0 / 3.0 (3.0 / 3.0) |
| occlusion_move | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| occlusion_corner | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| translucent_move | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| water_glass_oit | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| translucent_move_oit | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| flat_plants | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| renderer_off | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| particles | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| animation | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| animated_items | 4.0 / 4.0 | 3.0 / 3.0 | 9.0 / 9.0 | 4.0 / 4.0 (pipelines 4.0, textures 3.0, scissors 1.0) | 4.0 / 4.0 (4.0 / 4.0) |
| block_entities | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| lights | 4.0 / 4.0 | 0.0 / 0.0 | 5.0 / 5.0 | 4.0 / 4.0 (pipelines 4.0, textures 3.0, scissors 1.0) | 4.0 / 4.0 (4.0 / 4.0) |

### Counts, core old-gpu-2p

| scene | draw calls/frame (avg, or median where marked) | uploads/frame (median) | upload bytes/frame (median) | heap after GC MB | direct MB |
|---|---|---|---|---|---|
| spawn | 41.06 (base 49.0) | 12 (base 13) | 1380 (base 6372) | 263.25 (base 256.29) | 8.24 (against vanilla, below) |
| flythrough | 56.43 (reported, not gated) | 52 (reported, not gated) | 1496308 (reported, not gated) | 310.58 (base 324.79) | 3.73 (against vanilla, below) |
| water_glass | 20.9 (base 20.0) | 13 (base 14) | 7092 (base 10264) | 244.06 (base 249.83) | 8.24 (against vanilla, below) |
| nether | 23.68 (base 33.79) | 10 (base 11) | 3960 (base 10656) | 265.86 (base 272.57) | 8.24 (against vanilla, below) |
| mobs | 19.74 (base 28.97) | 15 (base 16) | 610676 (base 1015892) | 265.06 (base 268.23) | 8.24 (against vanilla, below) |
| outline | 11.72 (base 19.67) | 16 (base 16) | 5012 (base 5012) | 263.61 (base 264.41) | 8.24 (against vanilla, below) |
| occlusion | 18.7 (base 22.67) | 15 (base 14) | 115228 (base 124172) | 242.23 (base 264.64) | 3.99 (against vanilla, below) |
| occlusion_move | 16.43 (reported, not gated) | 13 (reported, not gated) | 79984 (reported, not gated) | 242.17 (base 265.66) | 3.99 (against vanilla, below) |
| occlusion_corner | 11.75 (reported, not gated) | 12 (reported, not gated) | 1380 (reported, not gated) | 246.44 (base 267.41) | 5.99 (against vanilla, below) |
| translucent_move | 11.09 (reported, not gated) | 13 (reported, not gated) | 2948 (reported, not gated) | 248.32 (base 268.19) | 4.24 (against vanilla, below) |
| water_glass_oit | 26.0 (base 25.0) | 13 (base 14) | 7092 (base 7604) | 235.76 (base 245.78) | 3.6 (against vanilla, below) |
| translucent_move_oit | 18.41 (reported, not gated) | 13 (reported, not gated) | 2948 (reported, not gated) | 237.52 (base 248.15) | 3.73 (against vanilla, below) |
| flat_plants | 9.76 (base 33.0) | 13 (base 13) | 1604 (base 1716) | 240.04 (base 248.11) | 3.48 (against vanilla, below) |
| renderer_off | 13.74 (base 17.77) | 12 (base 12) | 1380 (base 1380) | 234.99 (base 240.73) | 3.21 (against vanilla, below) |
| particles | 11.67 (base 10.72) | 13 (base 13) | 8772 (base 16164) | 237.98 (base 261.4) | 4.24 (against vanilla, below) |
| animation | 45 median (avg 37.81) (base 49) | 13 (base 13) | 1716 (base 1716) | 235.2 (base 260.68) | 4.24 (against vanilla, below) |
| animated_items | 56 median (avg 44.57) (base 60) | 22 (base 22) | 21668 (base 21668) | 234.86 (base 239.53) | 4.24 (against vanilla, below) |
| block_entities | 36.16 (base 36.11) | 15 (base 15) | 94580 (base 95140) | 234.18 (base 236.55) | 4.24 (against vanilla, below) |
| lights | 15.67 (base 15.67) | 15 (base 15) | 33172 (base 33172) | 281.79 (base 265.68) | 5.93 (against vanilla, below) |

Draw calls against vanilla measured in the same run (measure-old), core old-gpu-2p: average and median per frame; translucent scenes (ci/vanilla-draw-calls.json) at most vanilla's, the others at most vanilla's x 1.10 + 2:

| scene | Quicksilver avg / median (fps) | vanilla avg / median (fps) | gated on |
|---|---|---|---|
| spawn | 41.06 / 41 (10.73) | 900.0 / 900 (12.38) | median and average, x 1.10 + 2 |
| flythrough | 56.43 / 56 (5.02) | 994.73 / 1005 (5.49) | median and average, at most vanilla |
| water_glass | 20.9 / 21 (20.81) | 383.85 / 390 (20.78) | median, at most vanilla |
| nether | 23.68 / 27 (28.06) | 586.55 / 589 (20.19) | median, x 1.10 + 2 |
| mobs | 19.74 / 20 (27.1) | 306.99 / 335 (26.33) | median, x 1.10 + 2 |
| outline | 11.72 / 12 (29.99) | 129.33 / 168 (30.0) | median, x 1.10 + 2 |
| occlusion | 18.7 / 19 (28.58) | 158.59 / 197 (29.91) | median and average, x 1.10 + 2 |
| occlusion_move | 16.43 / 17 (28.36) | 168.16 / 202 (29.76) | median and average, x 1.10 + 2 |
| occlusion_corner | 11.75 / 12 (29.08) | 163.47 / 201 (29.86) | median and average, x 1.10 + 2 |
| translucent_move | 11.09 / 11 (28.84) | 369.06 / 368 (16.57) | median, at most vanilla |
| water_glass_oit | 26.0 / 26 (16.44) | 401.0 / 401 (8.37) | median, at most vanilla |
| translucent_move_oit | 18.41 / 18 (15.66) | 384.29 / 385 (8.55) | median and average, at most vanilla |
| flat_plants | 9.76 / 10 (23.57) | 391.82 / 392 (17.65) | median, x 1.10 + 2 |
| renderer_off | 13.74 / 14 (27.02) | 272.58 / 310 (29.49) | median, x 1.10 + 2 |
| particles | 11.67 / 12 (30.01) | 97.33 / 136 (29.99) | median and average, x 1.10 + 2 |
| animation | 37.81 / 45 (30.0) | 155.46 / 190 (30.0) | median, x 1.10 + 2 |
| animated_items | 44.57 / 56 (30.01) | 166.47 / 201 (30.01) | median, x 1.10 + 2 |
| block_entities | 36.16 / 43 (30.0) | 105.44 / 144 (30.0) | median and average, x 1.10 + 2 |
| lights | 15.67 / 16 (29.97) | 104.27 / 143 (29.99) | median and average, x 1.10 + 2 |

Direct buffers against vanilla measured in the same run (measure-old), core old-gpu-2p (MB at the end of each scene; at most vanilla's + 4.0, one step of the JVM's direct pool). Gated without Netty's pooled network buffers where both runs' benches show them in the JVM's pool (run-time fix, 2026-11-26: when the pool takes another chunk is packet timing, the same code in both runs):

| scene | Quicksilver end / peak | vanilla end / peak | of which Netty (Quicksilver / vanilla, end) | gated: Quicksilver end / peak | gated: vanilla end / peak | limit end / peak | ceiling (baseline x 1.10 + 8.0) |
|---|---|---|---|---|---|---|---|
| spawn | 8.24 / 8.24 | 4.24 / 4.24 | 7.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| flythrough | 3.73 / 3.73 | 3.73 / 3.73 | 3.02 / 3.02 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| water_glass | 8.24 / 8.24 | 4.24 / 4.24 | 7.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| nether | 8.24 / 8.24 | 4.24 / 4.24 | 7.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| mobs | 8.24 / 8.24 | 4.24 / 4.24 | 7.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| outline | 8.24 / 8.24 | 4.24 / 4.24 | 7.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| occlusion | 3.99 / 3.99 | 4.24 / 4.24 | 3.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| occlusion_move | 3.99 / 3.99 | 4.24 / 4.24 | 3.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| occlusion_corner | 5.99 / 5.99 | 4.24 / 4.24 | 5.29 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| translucent_move | 4.24 / 4.24 | 4.24 / 4.24 | 3.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| water_glass_oit | 3.6 / 3.6 | 3.48 / 3.48 | 2.9 / 2.77 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| translucent_move_oit | 3.73 / 3.73 | 3.48 / 3.48 | 3.02 / 2.77 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.1 |
| flat_plants | 3.48 / 3.48 | 3.73 / 3.73 | 2.77 / 3.02 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| renderer_off | 3.21 / 3.21 | 3.21 / 3.21 | 2.51 / 2.51 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.46 |
| particles | 4.24 / 4.24 | 4.24 / 4.24 | 3.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| animation | 4.24 / 4.24 | 4.24 / 4.24 | 3.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 12.66 |
| animated_items | 4.24 / 4.24 | 4.24 / 4.24 | 3.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 14.59 |
| block_entities | 4.24 / 4.24 | 4.24 / 4.24 | 3.54 / 3.54 | 0.71 / 0.71 | 0.71 / 0.71 | 4.71 / 4.71 | 17.06 |
| lights | 5.93 / 5.93 | 3.99 / 3.99 | 5.29 / 3.29 | 0.64 / 0.64 | 0.71 / 0.71 | 4.71 / 4.71 | 14.39 |

Terrain GPU memory, core old-gpu-2p (MB; reserved in the Quicksilver run must not be more than vanilla's):

| scene | Quicksilver run reserved / used | of which Quicksilver's arenas | of which vanilla's heaps | vanilla (measure run) reserved / used |
|---|---|---|---|---|
| spawn | 48.0 / 22.964 | 48.0 / 22.964 | 0.0 / 0.0 | 416.0 / 38.599 |
| flythrough | 128.0 / 83.985 | 128.0 / 83.985 | 0.0 / 0.0 | 416.0 / 144.605 |
| water_glass | 48.0 / 12.482 | 48.0 / 12.482 | 0.0 / 0.0 | 416.0 / 21.555 |
| nether | 32.0 / 15.33 | 32.0 / 15.33 | 0.0 / 0.0 | 256.0 / 26.871 |
| mobs | 48.0 / 10.094 | 48.0 / 10.094 | 0.0 / 0.0 | 416.0 / 17.531 |
| outline | 48.0 / 1.426 | 48.0 / 1.426 | 0.0 / 0.0 | 256.0 / 2.486 |
| occlusion | 48.0 / 2.117 | 48.0 / 2.117 | 0.0 / 0.0 | 416.0 / 3.808 |
| occlusion_move | 48.0 / 3.426 | 48.0 / 3.426 | 0.0 / 0.0 | 416.0 / 5.806 |
| occlusion_corner | 48.0 / 1.931 | 48.0 / 1.931 | 0.0 / 0.0 | 128.0 / 3.436 |
| translucent_move | 48.0 / 13.233 | 48.0 / 13.233 | 0.0 / 0.0 | 416.0 / 22.698 |
| water_glass_oit | 48.0 / 12.482 | 48.0 / 12.482 | 0.0 / 0.0 | 416.0 / 21.555 |
| translucent_move_oit | 48.0 / 12.84 | 48.0 / 12.84 | 0.0 / 0.0 | 416.0 / 22.014 |
| flat_plants | 64.0 / 14.003 | 64.0 / 14.003 | 0.0 / 0.0 | 416.0 / 23.917 |
| renderer_off | 48.0 / 8.536 | 48.0 / 8.536 | 0.0 / 0.0 | 416.0 / 15.028 |
| particles | 48.0 / 0.131 | 48.0 / 0.131 | 0.0 / 0.0 | 128.0 / 0.235 |
| animation | 48.0 / 0.297 | 48.0 / 0.297 | 0.0 / 0.0 | 256.0 / 0.536 |
| animated_items | 48.0 / 0.146 | 48.0 / 0.146 | 0.0 / 0.0 | 128.0 / 0.26 |
| block_entities | 48.0 / 0.142 | 48.0 / 0.142 | 0.0 / 0.0 | 256.0 / 0.247 |
| lights | 32.0 / 0.491 | 32.0 / 0.491 | 0.0 / 0.0 | 256.0 / 0.849 |


Package 4b, core old-gpu-2p: Quicksilver's terrain triangles per frame (with every face, as before 4b), and the largest upload bytes in one frame (all of the frame's uploads), frames over 50 ms and sections waiting; vanilla from measure-old:

| scene | triangles/frame (every face) | left out % | ranges per section layer | largest upload bytes in one frame: Quicksilver / vanilla | Quicksilver terrain bytes, largest frame (budget avg) | frames over 50 ms: Quicksilver / vanilla | sections waiting avg / max |
|---|---|---|---|---|---|---|---|
| spawn | 367077.925 (550452.318) | 33.313 | 1.778 | 344548 / 880688 | 343168 (2097152.0) | 214 / 247 | 0.0 / 0 |
| flythrough | 460655.62 (726188.18) | 36.565 | 1.088 | 2104836 / 7482732 | 2093056 (2097152.0) | 100 / 109 | 13.96 / 79 |
| water_glass | 112852.63 (196918.226) | 42.691 | 1.133 | 8996 / 11556 | 0 (2097152.0) | 129 / 56 | 0.0 / 0 |
| nether | 29504.593 (42401.582) | 30.416 | 2.0 | 193316 / 349904 | 189824 (2097152.0) | 140 / 74 | 0.0 / 0 |
| mobs | 61519.295 (109667.967) | 43.904 | 0.967 | 610676 / 612292 | 0 (2097152.0) | 33 / 11 | 0.0 / 0 |
| outline | 1057.763 (2295.826) | 53.927 | 1.0 | 6516 / 5476 | 0 (2097152.0) | 0 / 0 | 0.0 / 0 |
| occlusion | 3702.462 (5717.979) | 35.249 | 1.182 | 117728 / 781616 | 0 (2097152.0) | 4 / 0 | 0.0 / 0 |
| occlusion_move | 20837.869 (36416.466) | 42.779 | 1.274 | 707180 / 1090540 | 633152 (2097152.0) | 4 / 1 | 0.0 / 0 |
| occlusion_corner | 21825.0 (47197.089) | 53.758 | 1.214 | 32932 / 57892 | 31552 (2097152.0) | 1 / 0 | 0.0 / 0 |
| translucent_move | 21608.995 (27643.428) | 21.83 | 1.005 | 759460 / 1325172 | 756736 (2097152.0) | 91 / 331 | 0.0 / 0 |
| water_glass_oit | 112925.238 (197044.921) | 42.691 | 1.133 | 9556 / 11220 | 0 (2097152.0) | 328 / 167 | 0.0 / 0 |
| translucent_move_oit | 21670.62 (27738.575) | 21.876 | 1.005 | 729892 / 1272548 | 724864 (2097152.0) | 313 / 170 | 0.0 / 0 |
| flat_plants | 5351.338 (8728.493) | 38.691 | 1.048 | 1940 / 3988 | 0 (2097152.0) | 117 / 352 | 0.0 / 0 |
| renderer_off | 20251.433 (38406.993) | 47.271 | 1.0 | 91144 / 160404 | 89856 (2097152.0) | 135 / 1 | 0.0 / 0 |
| particles | 1698.831 (3676.127) | 53.787 | 1.0 | 8772 / 8964 | 0 (2097152.0) | 0 / 0 | 0.0 / 0 |
| animation | 2913.235 (4982.684) | 41.533 | 1.1 | 86324 / 149972 | 84608 (2097152.0) | 1 / 0 | 0.0 / 0 |
| animated_items | 1674.791 (3581.97) | 53.244 | 1.0 | 79396 / 122632 | 57728 (2097152.0) | 0 / 0 | 0.0 / 0 |
| block_entities | 3461.77 (4439.399) | 22.022 | 1.6 | 135692 / 167280 | 41472 (2097152.0) | 0 / 0 | 0.0 / 0 |
| lights | 11114.524 (14808.681) | 24.946 | 1.667 | 33172 / 33364 | 0 (2097152.0) | 0 / 1 | 0.0 / 0 |

Package 4c, core old-gpu-2p: meshing ms per section over each bench (sections in brackets), Quicksilver's mesher against vanilla's compiler in measure-old:

| scene | Quicksilver ms/section (sections) | vanilla ms/section (sections) | Quicksilver / vanilla | while measuring: Quicksilver ms/section (sections) | to vanilla's compiler this bench | checked / mismatched since start-up | same sections, same thread: Quicksilver / vanilla's compiler ms (mean) | median (gated) |
|---|---|---|---|---|---|---|---|---|
| spawn | 5.968 (436) | 2.613 (140) | 2.284 | 3.666 (47) | 0 | 1143 / 0 | 7.937 / 10.439 | 3.924 / 5.326 |
| flythrough | 7.302 (1456) | 7.234 (1505) | 1.009 | 7.308 (1453) | 0 | 1477 / 0 | 7.598 / 10.892 | 4.893 / 7.052 |
| water_glass | 1.715 (18) | 1.141 (14) | 1.503 | None (0) | 0 | 1460 / 0 | 7.192 / 9.387 | 3.796 / 5.009 |
| nether | 2.835 (17) | 2.313 (29) | 1.226 | 2.545 (9) | 0 | 2101 / 0 | 6.128 / 7.996 | 3.304 / 4.309 |
| mobs | 3.389 (68) | 2.875 (68) | 1.179 | None (0) | 0 | 2336 / 0 | 6.039 / 7.871 | 3.246 / 4.243 |
| outline | 0.382 (13) | 0.605 (13) | 0.631 | None (0) | 0 | 2396 / 0 | 5.993 / 7.793 | 3.213 / 4.219 |
| occlusion | 1.678 (30) | 1.43 (50) | 1.173 | None (0) | 0 | 728 / 0 | 13.537 / 18.171 | 10.276 / 13.734 |
| occlusion_move | 2.22 (58) | 2.428 (57) | 0.914 | 6.6 (15) | 0 | 880 / 0 | 11.634 / 15.662 | 8.519 / 11.25 |
| occlusion_corner | 1.938 (93) | 1.365 (110) | 1.42 | 1.068 (1) | 0 | 1142 / 0 | 9.631 / 12.88 | 6.266 / 8.457 |
| translucent_move | 1.693 (112) | 4.838 (100) | 0.35 | 3.13 (33) | 0 | 653 / 0 | 6.773 / 9.211 | 2.944 / 5.212 |
| water_glass_oit | 2.687 (157) | 5.231 (151) | 0.514 | None (0) | 0 | 310 / 0 | 7.373 / 9.701 | 3.282 / 3.944 |
| translucent_move_oit | 2.477 (228) | 4.794 (214) | 0.517 | 3.237 (32) | 0 | 874 / 0 | 4.125 / 5.658 | 1.574 / 2.382 |
| flat_plants | 2.555 (71) | 1.527 (81) | 1.673 | None (0) | 0 | 458 / 0 | 10.314 / 15.187 | 3.918 / 5.525 |
| renderer_off | 1.024 (28) | 0.741 (30) | 1.382 | 2.065 (1) | 0 | 275 / 0 | 6.573 / 11.276 | 2.886 / 5.102 |
| particles | 0.188 (30) | 0.284 (30) | 0.662 | None (0) | 0 | 680 / 0 | 6.52 / 8.858 | 2.696 / 4.849 |
| animation | 0.535 (18) | 1.28 (18) | 0.418 | 0.916 (4) | 0 | 753 / 0 | 5.933 / 8.057 | 2.058 / 3.716 |
| animated_items | 0.225 (32) | 0.301 (32) | 0.748 | 0.638 (2) | 0 | 783 / 0 | 5.727 / 7.773 | 1.961 / 3.171 |
| block_entities | 0.476 (60) | 1.197 (78) | 0.398 | 0.793 (1) | 0 | 865 / 0 | 5.243 / 7.11 | 1.578 / 2.358 |
| lights | 2.644 (21) | 2.688 (21) | 0.984 | None (0) | 0 | 1358 / 0 | 8.169 / 10.751 | 4.501 / 7.354 |

Terrain module, core old-gpu-2p (reported, not gated):

| scene | path | Quicksilver draws/frame | section layers/frame | bytes per vertex | live vertices | % vertices with a position / UV rounded | arena MB used / allocated | vanilla format would need MB | layers taken / kept by vanilla | meshing ms/section (vanilla mesher p95) |
|---|---|---|---|---|---|---|---|---|---|---|
| spawn | plain, one multi-draw per region and layer | 30.14 | 606.822 | 16 (vanilla 28) | 1387508 | 42.033 / 0.101 | 22.964 / 48.0 | 37.05 | 3734 / 0 | 3.666 (7.178) |
| flythrough | plain, one multi-draw per region and layer | 45.74 | 717.35 | 16 (vanilla 28) | 5076828 | 15.71 / 0.931 | 83.985 / 128.0 | 135.566 | 6347 / 0 | 7.308 (21.124) |
| water_glass | plain, one multi-draw per region and layer | 14.034 | 105.252 | 16 (vanilla 28) | 774952 | 36.483 / 0.091 | 12.482 / 48.0 | 20.693 | 4393 / 0 | None (None) |
| nether | plain, one multi-draw per region and layer | 12.021 | 43.077 | 16 (vanilla 28) | 961648 | 31.819 / 0.181 | 15.33 / 32.0 | 25.679 | 5445 / 0 | 2.545 (3.646) |
| mobs | plain, one multi-draw per region and layer | 8.015 | 60.111 | 16 (vanilla 28) | 624936 | 28.876 / 0.16 | 10.094 / 48.0 | 16.688 | 6006 / 0 | None (None) |
| outline | plain, one multi-draw per region and layer | 2.003 | 6.01 | 16 (vanilla 28) | 89288 | 28.471 / 0.159 | 1.426 / 48.0 | 2.384 | 6104 / 0 | None (None) |
| occlusion | plain, one multi-draw per region and layer | 4.007 | 11.019 | 16 (vanilla 28) | 132140 | 21.663 / 0.353 | 2.117 / 48.0 | 3.529 | 1581 / 0 | None (None) |
| occlusion_move | plain, one multi-draw per region and layer | 6.037 | 33.725 | 16 (vanilla 28) | 212856 | 17.971 / 0.29 | 3.426 / 48.0 | 5.684 | 1860 / 0 | 6.6 (11.214) |
| occlusion_corner | plain, one multi-draw per region and layer | 6.072 | 60.875 | 16 (vanilla 28) | 122728 | 15.172 / 0.245 | 1.931 / 48.0 | 3.277 | 2216 / 0 | 1.068 (1.064) |
| translucent_move | plain, one multi-draw per region and layer | 4.4 | 23.097 | 16 (vanilla 28) | 818672 | 9.4 / 0.078 | 13.233 / 48.0 | 21.861 | 1496 / 0 | 3.13 (8.712) |
| water_glass_oit | plain, one multi-draw per region and layer | 16.049 | 113.345 | 16 (vanilla 28) | 774952 | 8.583 / 0.045 | 12.482 / 48.0 | 20.693 | 895 / 0 | None (None) |
| translucent_move_oit | plain, one multi-draw per region and layer | 8.438 | 37.192 | 16 (vanilla 28) | 793984 | 7.023 / 0.117 | 12.84 / 48.0 | 21.202 | 2279 / 0 | 3.237 (11.709) |
| flat_plants | plain, one multi-draw per region and layer | 3.006 | 21.045 | 16 (vanilla 28) | 875576 | 4.903 / 0.0 | 14.003 / 64.0 | 23.38 | 952 / 0 | None (None) |
| renderer_off | plain, one multi-draw per region and layer | 8.015 | 20.037 | 16 (vanilla 28) | 537364 | 1.746 / 0.018 | 8.536 / 48.0 | 14.349 | 527 / 0 | 2.065 (2.062) |
| particles | plain, one multi-draw per region and layer | 2.003 | 8.013 | 16 (vanilla 28) | 8416 | 9.319 / 0.077 | 0.131 / 48.0 | 0.225 | 1538 / 0 | None (None) |
| animation | plain, one multi-draw per region and layer | 2.003 | 10.017 | 16 (vanilla 28) | 19088 | 9.047 / 0.075 | 0.297 / 48.0 | 0.51 | 1638 / 0 | 0.916 (1.367) |
| animated_items | plain, one multi-draw per region and layer | 1.002 | 6.01 | 16 (vanilla 28) | 9304 | 8.959 / 0.077 | 0.146 / 48.0 | 0.248 | 1685 / 0 | 0.638 (1.04) |
| block_entities | plain, one multi-draw per region and layer | 3.005 | 10.017 | 16 (vanilla 28) | 8864 | 8.574 / 0.073 | 0.142 / 48.0 | 0.237 | 1821 / 0 | 0.793 (0.79) |
| lights | plain, one multi-draw per region and layer | 1.002 | 9.015 | 16 (vanilla 28) | 30504 | 11.353 / 0.2 | 0.491 / 32.0 | 0.815 | 2489 / 0 | None (None) |

Translucency, core old-gpu-2p (package 3; the check, mixed frames and dry run gated above):

| scene | Quicksilver's translucent section layers/frame | its draws/frame | vanilla's own layers/frame | mixed frames | OIT stage draws | sorts (ms avg / p95 / max; on render thread) | new index lists uploaded | check: entries / unchecked / misses |
|---|---|---|---|---|---|---|---|---|
| spawn | 141.0 | 8.0 | 0.0 | 0 | 0 | 35 (0.029 / 0.052 / 0.097; 0) | 0 | 30315 / 0 / 0 |
| flythrough | 177.238 | 8.287 | 0.0 | 0 | 0 | 770 (0.031 / 0.056 / 5.804; 0) | 33 | 17901 / 0 / 0 |
| water_glass | 4.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1668 / 0 / 0 |
| nether | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| mobs | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| outline | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| occlusion | 2.0 | 2.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1146 / 0 / 0 |
| occlusion_move | 2.0 | 2.0 | 0.0 | 0 | 0 | 38 (0.01 / 0.017 / 0.029; 0) | 34 | 1136 / 0 / 0 |
| occlusion_corner | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| translucent_move | 7.0 | 2.0 | 0.0 | 0 | 0 | 180 (0.087 / 0.106 / 3.119; 0) | 180 | 4046 / 0 / 0 |
| water_glass_oit | 4.0 | 3.0 | 0.0 | 0 | 987 | 0 (None / None / None; 0) | 0 | 1316 / 0 / 0 |
| translucent_move_oit | 7.0 | 6.0 | 0.0 | 0 | 942 | 0 (None / None / None; 0) | 0 | 2198 / 0 / 0 |
| flat_plants | 3.0 | 1.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1416 / 0 / 0 |
| renderer_off | 2.0 | 2.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 1082 / 0 / 0 |
| particles | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| animation | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| animated_items | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| block_entities | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |
| lights | 0.0 | 0.0 | 0.0 | 0 | 0 | 0 (None / None / None; 0) | 0 | 0 / 0 / 0 |

Visibility, core old-gpu-2p (reported; pop-in and fallbacks gated above):

| scene | sections visible/frame | entities/frame (tested, hidden) | block entities/frame (tested, hidden) | cull ms/frame (max; frames over budget) | section layers missing | ray check: objects / rays / violations / unchecked |
|---|---|---|---|---|---|---|
| spawn | 351.0 | 1.0 (0.0, 0.0) | 11.0 (1.0, 0.0) | 0.032 (0.079; 0) | 0 | 0 / 0 / 0 / 0 |
| flythrough | 421.604 | 1.0 (0.0, 0.0) | 1.277 (0.0, 0.0) | 0.002 (0.005; 0) | 0 | 0 / 0 / 0 / 0 |
| water_glass | 141.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.02; 0) | 0 | 0 / 0 / 0 / 0 |
| nether | 300.0 | 1.0 (0.0, 0.0) | 1.0 (1.0, 0.0) | 0.011 (0.044; 0) | 0 | 0 / 0 / 0 / 0 |
| mobs | 111.0 | 65.0 (64.0, 0.0) | 0.0 (0.0, 0.0) | 0.138 (0.379; 0) | 0 | 0 / 0 / 0 / 0 |
| outline | 29.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| occlusion | 45.0 | 11.0 (10.0, 1.0) | 9.0 (8.984, 0.998) | 0.087 (2.23; 1) | 0 | 1145 / 609378 / 0 / 0 |
| occlusion_move | 51.359 | 10.0 (9.0, 2.357) | 6.0 (6.0, 2.273) | 0.069 (0.328; 0) | 0 | 2630 / 1423766 / 0 / 0 |
| occlusion_corner | 81.832 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.003; 0) | 0 | 0 / 0 / 0 / 0 |
| translucent_move | 134.304 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.014; 0) | 0 | 0 / 0 / 0 / 0 |
| water_glass_oit | 141.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.0 (0.001; 0) | 0 | 0 / 0 / 0 / 0 |
| translucent_move_oit | 134.102 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.012; 0) | 0 | 0 / 0 / 0 / 0 |
| flat_plants | 146.0 | 1.0 (0.0, 0.0) | 1.0 (0.0, 0.0) | 0.001 (0.004; 0) | 0 | 0 / 0 / 0 / 0 |
| renderer_off | 104.0 | 2.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.022; 0) | 0 | 0 / 0 / 0 / 0 |
| particles | 12.0 | 1.0 (0.0, 0.0) | 0.0 (0.0, 0.0) | 0.001 (0.013; 0) | 0 | 0 / 0 / 0 / 0 |
| animation | 12.0 | 1.0 (0.0, 0.0) | 2.595 (0.0, 0.0) | 0.003 (0.04; 0) | 0 | 0 / 0 / 0 / 0 |
| animated_items | 12.0 | 4.0 (1.0, 0.0) | 0.0 (0.0, 0.0) | 0.012 (0.045; 0) | 0 | 0 / 0 / 0 / 0 |
| block_entities | 9.0 | 1.0 (0.0, 0.0) | 36.0 (31.0, 0.0) | 0.039 (0.136; 0) | 0 | 0 / 0 / 0 / 0 |
| lights | 12.0 | 5.0 (2.0, 0.0) | 1.0 (1.0, 0.0) | 0.016 (0.055; 0) | 0 | 0 / 0 / 0 / 0 |

Occlusion (package 2b), core old-gpu-2p (reported; mode, check, fallbacks and draw calls gated above):

| scene | mode | sections drawn / without culling per frame (culled %) | first pass / tested late / revealed | pyramids/frame | wait ms/frame (when waiting, max; % frames) | readback bytes/frame | check: culled sections / visible pixels |
|---|---|---|---|---|---|---|---|
| spawn | two-phase | 247.0 / 320.0 (22.8) | 247.0 / 73.0 / 0.0 | 1.0 | 0.0 (0.0, 0.02; 100.0) | 14400.0 | 3942 / 0 |
| flythrough | two-phase | 295.18 / 372.08 (20.7) | 286.33 / 85.75 / 8.85 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 1929 / 0 |
| water_glass | two-phase | 53.0 / 141.0 (62.4) | 53.0 / 88.0 / 0.0 | 1.0 | 0.0 (0.0, 0.02; 100.0) | 14400.0 | 9152 / 0 |
| nether | two-phase | 37.0 / 187.0 (80.2) | 37.0 / 150.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 21000 / 0 |
| mobs | two-phase | 32.0 / 111.0 (71.2) | 32.0 / 79.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 10744 / 0 |
| outline | two-phase | 6.0 / 29.0 (79.3) | 6.0 / 23.0 / 0.0 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 3427 / 0 |
| occlusion | two-phase | 9.0 / 45.0 (80.0) | 9.0 / 36.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 5148 / 0 |
| occlusion_move | two-phase | 22.33 / 51.32 (56.5) | 22.27 / 29.04 / 0.06 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 4116 / 0 |
| occlusion_corner | two-phase | 60.74 / 81.82 (25.8) | 60.67 / 21.16 / 0.08 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 3059 / 0 |
| translucent_move | two-phase | 15.67 / 134.19 (88.3) | 15.65 / 118.54 / 0.02 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 17078 / 0 |
| water_glass_oit | two-phase | 53.0 / 141.0 (62.4) | 53.0 / 88.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 7216 / 0 |
| translucent_move_oit | two-phase | 15.66 / 133.66 (88.3) | 15.63 / 118.03 / 0.03 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 9211 / 0 |
| flat_plants | two-phase | 9.0 / 146.0 (93.8) | 9.0 / 137.0 / 0.0 | 1.0 | 0.0 (0.0, 0.06; 100.0) | 14400.0 | 16166 / 0 |
| renderer_off | two-phase | 11.0 / 104.0 (89.4) | 11.0 / 93.0 / 0.0 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 12555 / 0 |
| particles | two-phase | 8.0 / 12.0 (33.3) | 8.0 / 4.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 600 / 0 |
| animation | two-phase | 9.0 / 12.0 (25.0) | 9.0 / 3.0 / 0.0 | 1.0 | 0.0 (0.0, 0.08; 100.0) | 14400.0 | 450 / 0 |
| animated_items | two-phase | 6.0 / 12.0 (50.0) | 6.0 / 6.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 100.0) | 14400.0 | 900 / 0 |
| block_entities | two-phase | 9.0 / 9.0 (0.0) | 9.0 / 0.0 / 0.0 | 1.0 | 0.0 (0.0, 0.0; 0.0) | 14400.0 | 0 / 0 |
| lights | two-phase | 9.0 / 12.0 (25.0) | 9.0 / 3.0 / 0.0 | 1.0 | 0.0 (0.0, 0.01; 100.0) | 14400.0 | 450 / 0 |

Effects, core old-gpu-2p (reported; draw calls per frame by what they draw for; vanilla = measure-old):

| scene | animation draws: vanilla / Quicksilver | particles | sky | weather | clouds | particles alive / drawn per frame | particle tick ms / extract ms | animated sprites (used outside terrain) | per tick changed / redrawn / left out | caught up / late | seen per frame |
|---|---|---|---|---|---|---|---|---|---|---|---|
| spawn | 115.0 / 5.0 | 0.0 / 0.061 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 83.83 / 0.06 | 0.029 / 0.005 | 56 (0) | 23.0 / 1.0 / 22.0 | 0 / 0 | 10.0 |
| flythrough | 115.0 / 5.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.494 / 0.0 | 0.007 / 0.004 | 56 (0) | 23.0 / 1.0 / 22.0 | 0 / 0 | 10.802 |
| water_glass | 108.904 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 49.823 / 49.767 | 0.016 / 0.026 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| nether | 112.717 / 7.125 | 0.854 / 0.839 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 36.595 / 5.766 | 0.066 / 0.008 | 56 (1) | 23.0 / 2.0 / 21.0 | 0 / 0 | 7.0 |
| mobs | 87.234 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (1) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| outline | 76.667 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (1) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| occlusion | 76.923 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.006 / 0.003 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| occlusion_move | 77.181 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.003 / 0.001 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| occlusion_corner | 76.923 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| translucent_move | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 13.763 / 13.758 | 0.011 / 0.015 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| water_glass_oit | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 52.715 / 52.775 | 0.019 / 0.023 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| translucent_move_oit | 115.0 / 0.0 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 14.178 / 14.051 | 0.015 / 0.011 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 2.0 |
| flat_plants | 115.0 / 0.0 | 0.818 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 2.434 / 2.316 | 0.02 / 0.013 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 1.0 |
| renderer_off | 77.903 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.003 / 0.002 | 56 (2) | 23.0 / 0.0 / 23.0 | 0 / 0 | 4.0 |
| particles | 76.667 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 66.0 / 66.0 | 0.005 / 0.047 | 56 (0) | 23.0 / 0.0 / 23.0 | 0 / 0 | 0.0 |
| animation | 136.793 / 29.147 | 1.0 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 2.8 / 2.797 | 0.007 / 0.011 | 56 (2) | 40.608 / 8.298 / 32.31 | 3 / 0 | 9.987 |
| animated_items | 136.793 / 24.908 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.001 / 0.001 | 56 (8) | 40.58 / 7.033 / 33.548 | 0 / 0 | 8.0 |
| block_entities | 76.667 / 13.322 | 0.985 / 1.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 11.24 / 11.227 | 0.006 / 0.01 | 56 (8) | 23.0 / 4.0 / 19.0 | 0 / 0 | 8.0 |
| lights | 76.603 / 0.0 | 0.0 / 0.0 | 3.0 / 3.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.0 / 0.0 | 0.004 / 0.002 | 56 (3) | 23.0 / 0.0 / 23.0 | 0 / 0 | 3.0 |

GUI pass, core old-gpu-2p (package 7, reported): draw calls/frame of the game's GUI pass (preparation: item atlas, picture-in-picture), elements, distinct states (fewest possible draws), draws if reordered without changing the picture (text counted as overlapping everything; in brackets as overlapping nothing, an upper bound); Quicksilver / vanilla (measure run):

| scene | GUI draws/frame | preparation draws/frame | elements/frame | states/frame | reordered draws/frame |
|---|---|---|---|---|---|
| spawn | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| flythrough | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| water_glass | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| nether | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| mobs | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| outline | 3.0 / 3.0 | 0.0 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 (pipelines 3.0, textures 2.0, scissors 1.0) | 3.0 / 3.0 (3.0 / 3.0) |
| occlusion | 3.0 / 3.0 | 0.0 / 0.0 | 4.0 / 4.0 | 3.0 / 3.0 (pipelines 3.0, textures 2.0, scissors 1.0) | 3.0 / 3.0 (3.0 / 3.0) |
| occlusion_move | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| occlusion_corner | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| translucent_move | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| water_glass_oit | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| translucent_move_oit | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| flat_plants | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| renderer_off | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| particles | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| animation | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| animated_items | 4.0 / 4.0 | 3.0 / 3.0 | 9.0 / 9.0 | 4.0 / 4.0 (pipelines 4.0, textures 3.0, scissors 1.0) | 4.0 / 4.0 (4.0 / 4.0) |
| block_entities | 1.0 / 1.0 | 0.0 / 0.0 | 1.0 / 1.0 | 1.0 / 1.0 (pipelines 1.0, textures 1.0, scissors 1.0) | 1.0 / 1.0 (1.0 / 1.0) |
| lights | 4.0 / 4.0 | 0.0 / 0.0 | 5.0 / 5.0 | 4.0 / 4.0 (pipelines 4.0, textures 3.0, scissors 1.0) | 4.0 / 4.0 (4.0 / 4.0) |

## Bench-only jar (quicksilver-bench)

| run | scene | fps avg | frame time p99 ms | frames over 50 ms | draw calls/frame (median) | largest upload bytes in one frame | counters missing |
|---|---|---|---|---|---|---|---|
| bench-plain | spawn | 13.25 | 98.71 | 264 | 124 | 941004 | [] |
| bench-plain | flythrough | 8.63 | 291.28 | 172 | 123 | 7416376 | [] |
| bench-plain | water_glass | 25.65 | 51.12 | 8 | 124 | 16712 | [] |
| bench-plain | nether | 22.69 | 67.03 | 27 | 121 | 352924 | [] |
| bench-sodium | spawn | 10.28 | 119.75 | 205 | 147 | 2096 | [] |
| bench-sodium | flythrough | 6.29 | 348.92 | 126 | 159 | 267800 | [] |
| bench-sodium | water_glass | 18.69 | 73.79 | 337 | 135 | 13820 | [] |
| bench-sodium | nether | 24.82 | 54.31 | 11 | 129 | 263664 | [] |

## Single-player run (server-aware meshing)

| state | single player | server tick ms avg (budget) | ticks backed off / ticks | sections meshed while behind | most runs at once while behind | ms behind | of it no run meshing with work waiting | restarts |
|---|---|---|---|---|---|---|---|---|
| on | True | 54.223 (50.0) | 710 / 710 | 1462 | 1 | 40557.473 | 7.508 (0.0) | 1257 |

## Direct buffers per scene (gated against the same-run measure run and the ceiling, see the counts)

| run | scene | start MB | peak MB (tick) | end MB | rise |
|---|---|---|---|---|---|
| core-bench-plain | spawn | 4.24 | 4.24 (0) | 4.24 |  |
| core-bench-plain | water_glass | 4.24 | 4.24 (0) | 4.24 |  |
| core-bench-plain | nether | 4.24 | 4.24 (0) | 4.24 |  |
| core-bench-plain | flythrough | 3.73 | 3.73 (0) | 3.73 |  |
| core-bench-sodium | spawn | 4.24 | 4.24 (0) | 4.24 |  |
| core-bench-sodium | water_glass | 4.24 | 4.24 (0) | 4.24 |  |
| core-bench-sodium | nether | 4.12 | 4.12 (0) | 4.12 |  |
| core-bench-sodium | flythrough | 3.48 | 3.48 (0) | 3.48 |  |
| core-bench-suite | flythrough | 1.36 | 1.46 (1198) | 1.46 |  |
| core-bench-suite | spawn | 1.55 | 1.55 (0) | 1.55 |  |
| core-bench-suite | water_glass | 1.54 | 1.54 (0) | 1.42 |  |
| core-bench-suite | nether | 1.54 | 1.56 (467) | 1.56 |  |
| core-bench-suite | mobs | 1.69 | 1.69 (0) | 1.69 |  |
| core-measure-full | spawn | 3.99 | 3.99 (0) | 3.99 |  |
| core-measure-full | water_glass | 3.99 | 3.99 (0) | 3.99 |  |
| core-measure-full | translucent_move | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-full | nether | 3.99 | 3.99 (0) | 3.99 |  |
| core-measure-full | particles | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-full | mobs | 3.99 | 3.99 (0) | 3.99 |  |
| core-measure-full | outline | 3.99 | 3.99 (0) | 3.99 |  |
| core-measure-full | animation | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-full | animated_items | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-full | block_entities | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-full | water_glass_oit | 3.48 | 3.48 (0) | 3.48 |  |
| core-measure-full | translucent_move_oit | 3.48 | 3.48 (0) | 3.48 |  |
| core-measure-full | occlusion | 3.99 | 3.99 (0) | 3.99 |  |
| core-measure-full | lights | 3.99 | 3.99 (0) | 3.99 |  |
| core-measure-full | renderer_off | 3.21 | 3.21 (0) | 3.21 |  |
| core-measure-full | occlusion_move | 3.99 | 3.99 (0) | 3.99 |  |
| core-measure-full | occlusion_corner | 5.99 | 5.99 (0) | 5.99 |  |
| core-measure-full | flat_plants | 3.48 | 3.48 (0) | 3.48 |  |
| core-measure-full | flythrough | 3.73 | 3.73 (0) | 3.73 |  |
| core-measure-old | translucent_move | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | particles | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | animation | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | animated_items | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | block_entities | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | water_glass_oit | 3.48 | 3.48 (0) | 3.48 |  |
| core-measure-old | translucent_move_oit | 3.48 | 3.48 (0) | 3.48 |  |
| core-measure-old | occlusion | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | occlusion_move | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | occlusion_corner | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | flat_plants | 3.73 | 3.73 (0) | 3.73 |  |
| core-measure-old | flythrough | 3.73 | 3.73 (0) | 3.73 |  |
| core-measure-old | spawn | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | water_glass | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | nether | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | lights | 3.99 | 3.99 (0) | 3.99 |  |
| core-measure-old | mobs | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-old | renderer_off | 3.21 | 3.21 (0) | 3.21 |  |
| core-measure-old | outline | 4.24 | 4.24 (0) | 4.24 |  |
| core-measure-vk | translucent_move | 4.23 | 4.23 (0) | 4.23 |  |
| core-measure-vk | particles | 4.23 | 4.23 (0) | 4.23 |  |
| core-measure-vk | animation | 4.23 | 4.23 (0) | 4.23 |  |
| core-measure-vk | animated_items | 4.23 | 4.23 (0) | 4.23 |  |
| core-measure-vk | block_entities | 4.23 | 4.23 (0) | 4.23 |  |
| core-measure-vk | water_glass_oit | 3.46 | 3.46 (0) | 3.46 |  |
| core-measure-vk | translucent_move_oit | 3.46 | 3.46 (0) | 3.46 |  |
| core-measure-vk | occlusion | 4.23 | 4.23 (0) | 4.23 |  |
| core-measure-vk | occlusion_move | 4.23 | 4.23 (0) | 4.23 |  |
| core-measure-vk | occlusion_corner | 4.23 | 4.23 (0) | 4.23 |  |
| core-measure-vk | flat_plants | 3.46 | 3.46 (0) | 3.46 |  |
| core-measure-vk | flythrough | 3.46 | 3.46 (0) | 3.46 |  |
| core-measure-vk | lights | 3.98 | 3.98 (0) | 3.98 |  |
| core-measure-vk | renderer_off | 3.2 | 3.2 (0) | 3.2 |  |
| core-measure-vk | spawn | 3.98 | 3.98 (0) | 3.98 |  |
| core-measure-vk | water_glass | 3.98 | 3.98 (0) | 3.98 |  |
| core-measure-vk | nether | 3.98 | 3.98 (0) | 3.98 |  |
| core-measure-vk | mobs | 3.98 | 3.98 (0) | 3.98 |  |
| core-measure-vk | outline | 3.98 | 3.98 (0) | 3.98 |  |
| core-quicksilver-2p-old | spawn | 8.24 | 8.24 (0) | 8.24 |  |
| core-quicksilver-2p-old | water_glass | 8.24 | 8.24 (0) | 8.24 |  |
| core-quicksilver-2p-old | nether | 8.24 | 8.24 (0) | 8.24 |  |
| core-quicksilver-2p-old | occlusion | 3.99 | 3.99 (0) | 3.99 |  |
| core-quicksilver-2p-old | translucent_move | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-2p-old | mobs | 8.24 | 8.24 (0) | 8.24 | between scenes +4.00 |
| core-quicksilver-2p-old | particles | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-2p-old | occlusion_move | 3.99 | 3.99 (0) | 3.99 |  |
| core-quicksilver-2p-old | outline | 8.24 | 8.24 (0) | 8.24 | between scenes +4.25 |
| core-quicksilver-2p-old | animation | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-2p-old | occlusion_corner | 5.99 | 5.99 (0) | 5.99 |  |
| core-quicksilver-2p-old | animated_items | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-2p-old | flat_plants | 3.48 | 3.48 (0) | 3.48 |  |
| core-quicksilver-2p-old | block_entities | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-2p-old | flythrough | 3.73 | 3.73 (0) | 3.73 |  |
| core-quicksilver-2p-old | water_glass_oit | 3.6 | 3.6 (0) | 3.6 |  |
| core-quicksilver-2p-old | translucent_move_oit | 3.73 | 3.73 (0) | 3.73 |  |
| core-quicksilver-2p-old | lights | 5.93 | 5.93 (0) | 5.93 |  |
| core-quicksilver-2p-old | renderer_off | 3.21 | 3.21 (0) | 3.21 |  |
| core-quicksilver-full | spawn | 8.31 | 8.31 (0) | 8.31 |  |
| core-quicksilver-full | water_glass | 8.31 | 8.31 (0) | 8.31 |  |
| core-quicksilver-full | nether | 8.31 | 8.31 (0) | 8.31 |  |
| core-quicksilver-full | translucent_move | 3.99 | 3.99 (0) | 3.99 |  |
| core-quicksilver-full | mobs | 8.31 | 8.31 (0) | 8.31 | between scenes +4.32 |
| core-quicksilver-full | outline | 8.31 | 8.31 (0) | 8.31 |  |
| core-quicksilver-full | particles | 3.99 | 3.99 (0) | 3.99 |  |
| core-quicksilver-full | animation | 5.99 | 5.99 (0) | 5.99 |  |
| core-quicksilver-full | animated_items | 5.99 | 5.99 (0) | 5.99 |  |
| core-quicksilver-full | occlusion | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-full | block_entities | 5.99 | 5.99 (0) | 5.99 |  |
| core-quicksilver-full | water_glass_oit | 3.48 | 3.48 (0) | 3.48 |  |
| core-quicksilver-full | occlusion_move | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-full | translucent_move_oit | 3.48 | 3.48 (0) | 3.48 |  |
| core-quicksilver-full | occlusion_corner | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-full | flat_plants | 3.48 | 3.48 (0) | 3.48 |  |
| core-quicksilver-full | flythrough | 3.73 | 3.73 (0) | 3.73 |  |
| core-quicksilver-full | lights | 5.99 | 5.99 (0) | 5.99 |  |
| core-quicksilver-full | renderer_off | 3.46 | 3.46 (0) | 3.46 |  |
| core-quicksilver-old | spawn | 6.06 | 6.06 (0) | 6.06 |  |
| core-quicksilver-old | water_glass | 6.06 | 6.06 (0) | 6.06 |  |
| core-quicksilver-old | nether | 6.06 | 6.06 (0) | 6.06 |  |
| core-quicksilver-old | mobs | 6.06 | 6.06 (0) | 6.06 |  |
| core-quicksilver-old | outline | 6.06 | 6.06 (0) | 6.06 |  |
| core-quicksilver-old | lights | 5.99 | 5.99 (0) | 5.99 |  |
| core-quicksilver-old | renderer_off | 3.46 | 3.46 (0) | 3.46 |  |
| core-quicksilver-old | translucent_move | 3.99 | 3.99 (0) | 3.99 |  |
| core-quicksilver-old | particles | 3.99 | 3.99 (0) | 3.99 |  |
| core-quicksilver-old | animation | 5.99 | 5.99 (0) | 5.99 |  |
| core-quicksilver-old | animated_items | 5.99 | 5.99 (0) | 5.99 |  |
| core-quicksilver-old | block_entities | 5.99 | 5.99 (0) | 5.99 |  |
| core-quicksilver-old | water_glass_oit | 3.48 | 3.48 (0) | 3.48 |  |
| core-quicksilver-old | translucent_move_oit | 3.48 | 3.48 (0) | 3.48 |  |
| core-quicksilver-old | occlusion | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-old | occlusion_move | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-old | occlusion_corner | 4.24 | 4.24 (0) | 4.24 |  |
| core-quicksilver-old | flat_plants | 3.48 | 3.48 (0) | 3.48 |  |
| core-quicksilver-old | flythrough | 3.73 | 3.73 (0) | 3.73 |  |
| core-quicksilver-vk | translucent_move | 3.98 | 3.98 (0) | 3.98 |  |
| core-quicksilver-vk | spawn | 8.29 | 8.29 (0) | 8.29 | between scenes +4.31 |
| core-quicksilver-vk | particles | 3.98 | 3.98 (0) | 3.98 |  |
| core-quicksilver-vk | water_glass | 8.29 | 8.29 (0) | 8.29 | between scenes +4.31 |
| core-quicksilver-vk | animation | 3.98 | 3.98 (0) | 3.98 |  |
| core-quicksilver-vk | nether | 8.29 | 8.29 (0) | 8.29 | between scenes +4.31 |
| core-quicksilver-vk | animated_items | 3.98 | 3.98 (0) | 3.98 |  |
| core-quicksilver-vk | block_entities | 3.98 | 3.98 (0) | 3.98 |  |
| core-quicksilver-vk | mobs | 8.29 | 8.29 (0) | 8.29 | between scenes +4.31 |
| core-quicksilver-vk | outline | 8.29 | 8.29 (0) | 8.29 |  |
| core-quicksilver-vk | lights | 8.23 | 8.23 (0) | 8.23 |  |
| core-quicksilver-vk | water_glass_oit | 3.71 | 3.71 (0) | 3.71 |  |
| core-quicksilver-vk | renderer_off | 3.46 | 3.46 (0) | 3.46 |  |
| core-quicksilver-vk | translucent_move_oit | 3.71 | 3.71 (0) | 3.71 |  |
| core-quicksilver-vk | occlusion | 4.23 | 4.23 (0) | 4.23 |  |
| core-quicksilver-vk | occlusion_move | 4.23 | 4.23 (0) | 4.23 |  |
| core-quicksilver-vk | occlusion_corner | 4.23 | 4.23 (0) | 4.23 |  |
| core-quicksilver-vk | flat_plants | 3.71 | 3.71 (0) | 3.71 |  |
| core-quicksilver-vk | flythrough | 3.71 | 3.71 (0) | 3.71 |  |
| core-sp-quicksilver | flythrough | 1.38 | 1.39 (90) | 1.39 |  |
| core-speed-full | mobs | 4.06 | 4.06 (0) | 4.06 |  |
| core-speed-full | lights | 3.29 | 3.29 (0) | 3.29 |  |
| core-speed-full | flythrough | 7.79 | 7.79 (0) | 7.79 | between scenes +4.50 |
| core-speed-full | block_entities | 4.24 | 4.24 (0) | 4.24 |  |
| core-speed-full | spawn | 4.06 | 4.06 (0) | 4.06 |  |
| core-speed-full | water_glass | 4.06 | 4.06 (0) | 4.06 |  |
| core-speed-full | nether | 4.18 | 4.18 (0) | 4.18 |  |
| core-speed-old | mobs | 4.06 | 4.06 (0) | 4.06 |  |
| core-speed-old | lights | 3.48 | 3.48 (0) | 3.29 |  |
| core-speed-old | flythrough | 3.54 | 3.54 (0) | 3.54 |  |
| core-speed-old | spawn | 6.06 | 6.06 (0) | 6.06 |  |
| core-speed-old | block_entities | 3.99 | 3.99 (0) | 3.81 |  |
| core-speed-old | water_glass | 4.06 | 4.06 (0) | 4.06 |  |
| core-speed-old | nether | 4.18 | 4.18 (0) | 4.18 |  |
| create-quicksilver-smoke | create_smoke | 4.24 | 4.24 (0) | 4.24 |  |
| far-far-amplified | far_amplified | 3.35 | 3.35 (0) | 3.35 |  |
| far-far-default | far_flat | 3.73 | 3.73 (0) | 3.73 |  |
| far-far-default | far_seen1_default | 3.08 | 3.08 (0) | 3.08 |  |
| far-far-default | far_seen2_default | 3.27 | 3.27 (0) | 3.27 |  |
| far-far-flat | far_flat | 3.54 | 3.54 (0) | 3.54 |  |
| far-far-flight | far_flight | 8.31 | 8.31 (0) | 8.31 |  |
| far-far-flight | far_relog | 3.79 | 3.79 (0) | 3.79 |  |
| far-far-largebiomes | far_largebiomes | 3.6 | 3.6 (0) | 3.6 |  |
| far-far-nullscape | far_nullscape | 3.6 | 3.6 (0) | 3.6 |  |
| far-far-nullscape | far_end | 3.6 | 3.6 (0) | 3.6 |  |
| far-far-terralith | far_nether | 5.54 | 5.54 (0) | 5.54 |  |
| far-far-terralith | far_land | 5.35 | 5.35 (0) | 5.35 |  |
| far-far-terralith | far_cliff | 3.79 | 3.79 (0) | 3.79 |  |
| far-far-terralith | far_views | 3.6 | 3.6 (0) | 3.6 |  |
| far-far-vanilla | far_seen1_vanilla | 5.99 | 5.99 (0) | 5.99 |  |
| far-far-vanilla | far_seen2_vanilla | 3.79 | 3.79 (0) | 3.79 |  |

Rises of 4 MB or more: core-quicksilver-2p-old/mobs: between scenes +4.00; core-quicksilver-2p-old/outline: between scenes +4.25; core-quicksilver-full/mobs: between scenes +4.32; core-quicksilver-vk/spawn: between scenes +4.31; core-quicksilver-vk/water_glass: between scenes +4.31; core-quicksilver-vk/nether: between scenes +4.31; core-quicksilver-vk/mobs: between scenes +4.31; core-speed-full/flythrough: between scenes +4.50


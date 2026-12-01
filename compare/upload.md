# Terrain uploads: the worst frame (package B)

Package B: gates on the worst frame of terrain uploads (ci/upload-compare.py), in the plain-path runs (old GPU: Intel's path, where R1's spike was measured): there arenas are 16 MB, so a grow copies at most 8 MB. Baseline (run 45351034373, before package B): fly-through's slowest frame upload 28.8 ms (old GPU) and 41.8 ms (two-phase old GPU), each an arena growing to 64 MB (32 MB copied); with 16 MB arenas 3.7-10.7 ms. The indirect-path runs (full, Vulkan, single player) keep 64 MB arenas (fewer draws there) and are reported, not gated. The single-player run plays only the fly-through.

| run | scene | bytes/frame | budget | hard cap (max) | largest frame | under the cap (max) | frames over cap | upload ms max (less CPU wait; wait) | slowest mesh ms | arena grows (ahead) | grow ms max (slowest grow: on CPU, waiting for a CPU, blocked; grows at a frame's start) | limit ms | |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| quicksilver-2p-old | flythrough | 1141724.515 | 2097152.0 | 4194304 | 2093056 | 2093056 | 0 | 10.273 (10.264; 0.009) | 9.7 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | 20 | ok |
| quicksilver-2p-old | spawn | 26795.312 | 2097152.0 | 4194304 | 343168 | 343168 | 0 | 1.458 (1.458; 0.0) | 0.144 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | 20 | ok |
| quicksilver-2p-old | nether | 1430.588 | 2097152.0 | 4194304 | 189824 | 189824 | 0 | 0.331 (0.331; 0.0) | 0.089 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | 20 | ok |
| quicksilver-full | flythrough | 1015634.016 | 2097152.0 | 4194304 | 2095352 | 2095352 | 0 | 33.859 (33.809; 0.049) | 2.254 | 3 (3) | 33.438 (on CPU 33.672, waiting 0.049, blocked 0.0; 3 at frame start) | reported | |
| quicksilver-full | spawn | 20204.618 | 2097152.0 | 4194304 | 318400 | 318400 | 0 | 1.09 (1.09; 0.0) | 0.162 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | reported | |
| quicksilver-full | nether | 2119.411 | 2097152.0 | 4194304 | 211712 | 211712 | 0 | 0.35 (0.35; 0.0) | 0.069 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | reported | |
| quicksilver-old | flythrough | 795798.528 | 2097152.0 | 4194304 | 2095704 | 2095704 | 0 | 7.7 (7.673; 0.027) | 6.924 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | 20 | ok |
| quicksilver-old | spawn | 32246.443 | 2097152.0 | 4194304 | 618848 | 618848 | 0 | 3.03 (1.354; 0.009) | 0.194 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | 20 | ok |
| quicksilver-old | nether | 1765.106 | 2097152.0 | 4194304 | 228608 | 228608 | 0 | 0.253 (0.253; 0.0) | 0.07 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | 20 | ok |
| quicksilver-vk | flythrough | 995304.195 | 2097152.0 | 4194304 | 2096328 | 2096328 | 0 | 6.059 (3.374; 0.0) | 5.078 | 2 (2) | 0.221 (on CPU 0.0, waiting 0.0, blocked 0.221; 2 at frame start) | reported | |
| quicksilver-vk | spawn | 24433.224 | 2097152.0 | 4194304 | 341632 | 341632 | 0 | 3.219 (3.219; 0.0) | 0.144 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | reported | |
| quicksilver-vk | nether | 768.827 | 2097152.0 | 4194304 | 118976 | 118976 | 0 | 0.279 (0.279; 0.0) | 0.059 | 0 (0) | 0.0 (on CPU -1.0, waiting -1.0, blocked -1.0; 0 at frame start) | reported | |
| sp-quicksilver | flythrough | 755726.382 | 2097152.0 | 4194304 | 2088952 | 2088584 | 0 | 43.249 (39.618; 3.631) | 4.698 | 2 (2) | 42.916 (on CPU 39.357, waiting 3.631, blocked 0.0; 2 at frame start) | reported | |

## Upload failures

none

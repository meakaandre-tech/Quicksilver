# Changelog

All notable changes to Quicksilver. Versions are `<version>+<Minecraft version>`.

## 1.0.0-beta.1 (Minecraft 26.3)

The first public **beta**. Everything in 1.0.0 below, released as a beta first: Quicksilver has been benchmarked on only
one real PC so far (a school laptop, R1), so this beta asks players for bench results from their own PCs.

**Please run `/qs bench` and post the result** as a
[Bench result](https://github.com/meakaandre-tech/Quicksilver/issues/new?template=bench-result.yml) issue.

- **New: `/qs bench` for everyone.** With no scene it plays five scenes (flythrough, spawn, water_glass, nether, mobs) in
  a new temporary world, never in your own worlds, in about 9 minutes, after you confirm. It writes one summary file
  (FPS, 1% lows, frames over 50 ms, your settings, Quicksilver and Minecraft versions, OS, CPU, GPU and driver, RAM and
  max heap, window size, other mods; no names or addresses) and shows a **Copy to clipboard** button. Nothing is
  uploaded. The bench-only jar has it too, to compare vanilla and Sodium on the same PC.
- **New: a beta note.** On a beta build's first start, one chat line asks you to run the bench (Video Settings >
  Quicksilver > Beta turns it off).
- **New: issue forms** for bench results and bug reports; questions go to Discussions.
- **Faster Fancy reflections**: the frame they read is copied with a texture copy instead of a full-screen pass.
- **Fixed:** the mob texture atlas placed textures in the order they first appeared, so the same mob could sample its
  texture a pixel differently from one session to the next; each texture now has a fixed place.

**Known in this beta:** only one real-hardware test so far (R1, before most of the speed work); far terrain, the pixel
art look, the shader look and dynamic lights are new and tested only in CI; Create and Flywheel are only smoke-tested;
Quicksilver doesn't run alongside Sodium or Iris (it turns itself off next to them).

## 1.0.0 (Minecraft 26.3)

Planned as the first release, for Minecraft 26.3 on Fabric (needs Fabric API); published first as 1.0.0-beta.1 above.

- **Renderer:** terrain meshed on worker threads into a compact 16-byte vertex format, packed into a few large GPU
  buffers and drawn with few draw calls; faces turned away from the camera skipped; uploads spread over frames;
  occlusion culling of terrain hidden behind terrain; vanilla's translucent order kept; Quicksilver's own Fabric
  Renderer API implementation (modded and connected-texture models); mobs drawn through a shared texture atlas;
  animated textures updated only when seen; OpenGL and Vulkan.
- **Speed options:** fog culling and fewer glass draws on by default (invisible); opaque leaves, simple water, far
  detail, entity, block entity and particle distances and particle density as opt-in options.
- **Presets and settings screen:** Low-end, Balanced (default) and Quality; a settings screen in Video Settings, Mod
  Menu and `/qs settings`, with a tooltip on every option; `config/quicksilver.properties`.
- **Dynamic lights** (off by default): held, dropped, burning and glowing light sources light their surroundings; Fast
  and Fancy levels; light levels from data files.
- **Shader look** (off by default; Fast or Fancy): a built-in, pixel-locked shader look. Fast: pixel water (ripples
  in texture-pixel steps, sky reflection, sun and moon glint), waving plants in pixel steps, warmer sunsets and a richer
  daytime sky. Fancy: also blocky sun and moon shadows, water reflections and god rays. Each effect on its own switch.
- **Light glow** (off by default): a soft glow around torches, lava, glowstone and other light sources.
- **Pixel art look** (off by default): vanilla's colours in chunky pixels with dithering and outlines.
- **Far terrain** (off by default; 128 chunks in Quality): terrain out to 256 chunks worked out from the world's own
  generator, without loading chunks; real chunks replace it; works with world-gen mods such as Terralith. Water in its
  biome's colour with blended shores, snow and ice where the game would put them, stone cliffs, relief shading and a
  light haze, trees shaped by kind, villages, mansions and ocean monuments as outlines. Kept on disk per world (capped),
  so it shows at once on a second visit. Fills the gaps where the game draws no terrain (for example far below the
  camera over the ocean); not drawn underground. Servers running Quicksilver share their seed only with
  `far-terrain-share=on`; on any other server far terrain shows the land the player has seen there, remembered between
  visits on the player's computer.
- **Server and memory modules:** faster entity lookups, mob AI and block entity ticks, cheaper chunk saving, smaller
  block-state tables; each checks its hooks at start-up and leaves the job to vanilla otherwise.
- **Bench:** `/qs bench` and a bench-only jar to compare vanilla, Sodium and Quicksilver.
- **Compatibility:** with Sodium or Iris installed, Quicksilver turns itself off with one clear message instead of
  failing to start; Create and Flywheel smoke-tested.

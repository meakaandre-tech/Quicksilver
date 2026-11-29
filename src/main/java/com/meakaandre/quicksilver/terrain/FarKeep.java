package com.meakaandre.quicksilver.terrain;

import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;

/**
 * 12c follow-up (2026-11-29): which real sections past far terrain's hand-over band may be left out under far terrain
 * ({@code FarLayer.covers}). Far terrain is a height field of natural ground with far trees on it, so a real section is
 * left out only where it holds nothing far terrain doesn't stand for: natural ground blocks and plants, as a height field
 * (no air under ground in a column: overhangs, rooms and caves open to the sky), and no block entity. Anything else (a
 * player's build, any block of a mod, glass, planks, torches, farmland) keeps the section drawn.
 *
 * <p>Worked out on the render thread from the client's chunk the first time a section past the band is a candidate, at
 * most {@link #PER_FRAME} sections a frame (one that isn't known yet stays drawn), and kept on the section's terrain
 * entry: a block change remeshes the section (and its neighbours across an edge), which makes a new entry. Upright logs
 * and huge mushrooms count as plants (far terrain's trees stand for them); a log lying down counts as ground.
 */
public final class FarKeep {
    private FarKeep() {
    }

    /** Sections worked out per frame at most (each reads 18 x 256 block states). */
    static final int PER_FRAME = 12;
    private static int budget;
    private static int keptThisFrame, lastKept;

    private static final byte AIR = 0, GROUND = 1, PLANT = 2, OTHER = 3, LOG = 4, FLUID = 5;
    private static final ConcurrentHashMap<Block, Byte> KIND = new ConcurrentHashMap<>();

    /** Once a frame (with {@code FarLayer.coverFrom}). */
    static void beginFrame() {
        budget = PER_FRAME;
        lastKept = keptThisFrame;
        keptThisFrame = 0;
    }

    /** Bench: real sections past the band kept drawn under far terrain in the last frame, as far terrain doesn't stand for them. */
    public static int lastKept() {
        return lastKept;
    }

    /**
     * Whether the section of this entry may be left out under far terrain (render thread). Unknown and over this
     * frame's budget: no (drawn).
     */
    static boolean cullable(TerrainStore.Entry e) {
        if (com.meakaandre.quicksilver.speed.Speed.CI_FAR_COVER_ALL.on()) return true;
        if (e.farKeep == 0) {
            if (budget <= 0) return false;
            budget--;
            e.farKeep = represented(e.originX >> 4, e.originY >> 4, e.originZ >> 4) ? (byte) 1 : (byte) 2;
        }
        if (e.farKeep == 2) {
            keptThisFrame++;
            if (com.meakaandre.quicksilver.speed.Speed.counting) com.meakaandre.quicksilver.speed.Speed.SECTIONS_KEPT_FAR.increment();
            return false;
        }
        return true;
    }

    private static boolean represented(int sx, int sy, int sz) {
        var level = Minecraft.getInstance().level;
        if (level == null) return false;
        LevelChunk chunk = level.getChunkSource().getChunk(sx, sz, false);
        if (chunk == null) return false;
        int idx = level.getSectionIndexFromSectionY(sy);
        LevelChunkSection[] sections = chunk.getSections();
        if (idx < 0 || idx >= sections.length) return false;
        LevelChunkSection here = sections[idx];
        if (here == null || here.hasOnlyAir()) return true;
        if (buried(level, chunk, sy)) return true;
        LevelChunkSection below = idx > 0 ? sections[idx - 1] : null;
        LevelChunkSection above = idx + 1 < sections.length ? sections[idx + 1] : null;
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                boolean ground = above != null && solid(kind(above.getBlockState(x, 0, z)));
                for (int y = 15; y >= 0; y--) {
                    BlockState s = here.getBlockState(x, y, z);
                    byte k = kind(s);
                    if (k == OTHER || s.hasBlockEntity()) return why(s.hasBlockEntity() ? "entity:" : "block:", s);
                    if (solid(k)) {
                        ground = true;
                    } else if (ground && k != FLUID) {
                        // air (or a plant) under ground: an overhang, a room, a cave's mouth (water or lava under ground,
                        // ice over a frozen river or sea, is the surface far terrain draws: run 46262405905 kept half
                        // its spawn sections for it)
                        return why("overhang:", s);
                    }
                }
                // ground at the section's bottom over air in the section below: an overhang across the edge
                if (below != null && solid(kind(here.getBlockState(x, 0, z)))) {
                    byte kb = kind(below.getBlockState(x, 15, z));
                    if (!solid(kb) && kb != FLUID) return why("edge:", below.getBlockState(x, 15, z));
                }
            }
        }
        return true;
    }

    /**
     * 12c follow-up (run 46251575696: the keep rule held 23 sections a frame at spawn that 12c culled, and far terrain's
     * speed gate failed): a section wholly under the ground of every one of its columns, at least {@link #BURIED} blocks
     * below the lowest column's top, can't be seen past far terrain's surface whatever it holds (caves, a cellar), so it
     * may be left out. Columns topped by water or lava don't count as ground (what's under them can be seen), and a
     * dimension with a ceiling (the nether) never takes this path (its heightmaps are the roof).
     */
    static final int BURIED = 4;

    private static boolean buried(net.minecraft.client.multiplayer.ClientLevel level, LevelChunk chunk, int sy) {
        if (level.dimensionType().hasCeiling()) return false;
        int top = (sy << 4) + 15;
        int ox = chunk.getPos().getMinBlockX(), oz = chunk.getPos().getMinBlockZ();
        net.minecraft.core.BlockPos.MutableBlockPos p = new net.minecraft.core.BlockPos.MutableBlockPos();
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int y = chunk.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
                if (y - BURIED < top) return false;
                if (!chunk.getBlockState(p.set(ox + x, y, oz + z)).getFluidState().isEmpty()) return false;
            }
        }
        return true;
    }

    /** CI (bench): why sections were kept, by reason and the block that decided it, counted once per section worked out. */
    private static final ConcurrentHashMap<String, Integer> WHY = new ConcurrentHashMap<>();

    private static boolean why(String reason, BlockState s) {
        WHY.merge(reason + BuiltInRegistries.BLOCK.getKey(s.getBlock()).getPath(), 1, Integer::sum);
        return false;
    }

    /** The ten most frequent reasons sections were kept since the session started ("reason:block=count, ..."). */
    public static String why() {
        return WHY.entrySet().stream().sorted((a, b) -> b.getValue() - a.getValue()).limit(10)
            .map(e -> e.getKey() + "=" + e.getValue()).collect(java.util.stream.Collectors.joining(", "));
    }

    private static boolean solid(byte k) {
        return k == GROUND;
    }

    private static byte kind(BlockState s) {
        if (s.isAir()) return AIR;
        Block b = s.getBlock();
        Byte k = KIND.get(b);
        if (k == null) {
            k = classify(b);
            KIND.put(b, k);
        }
        if (k == LOG) {
            // a tree's trunk stands upright (far terrain's trees stand for it); a log lying down is a branch or a build,
            // judged as ground (so one over air keeps its section drawn)
            var axis = s.getOptionalValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.AXIS);
            return axis.isPresent() && axis.get() == net.minecraft.core.Direction.Axis.Y ? PLANT : GROUND;
        }
        return k;
    }

    /** Natural ground (a height field far terrain draws), plants (far trees and the top block's colour stand for them), or anything else. */
    private static byte classify(Block b) {
        var id = BuiltInRegistries.BLOCK.getKey(b);
        if (id == null || !id.getNamespace().equals("minecraft")) return OTHER;
        String p = id.getPath();
        if (p.contains("glazed") || p.startsWith("stripped_") || p.startsWith("polished_") || p.contains("brick")
            || p.contains("planks") || p.contains("slab") || p.contains("stairs") || p.contains("wall") || p.contains("fence")
            || p.contains("door") || p.contains("smooth_sandstone") || p.contains("cut_") || p.contains("chiseled")) return OTHER;
        switch (p) {
            case "stone", "granite", "diorite", "andesite", "deepslate", "tuff", "calcite",
                 "dripstone_block", "dirt", "coarse_dirt", "rooted_dirt", "podzol", "mycelium", "grass_block", "mud", "clay",
                 "gravel", "sand", "red_sand", "sandstone", "red_sandstone", "terracotta", "snow_block", "powder_snow", "ice",
                 "packed_ice", "blue_ice", "bedrock", "netherrack", "soul_sand", "soul_soil", "basalt", "smooth_basalt",
                 "blackstone", "crimson_nylium", "warped_nylium", "magma_block", "end_stone", "moss_block", "pale_moss_block",
                 "amethyst_block", "budding_amethyst", "suspicious_sand", "suspicious_gravel", "muddy_mangrove_roots",
                 "obsidian", "glowstone", "sculk", "pumpkin", "melon" -> {
                return GROUND;
            }
            // huge mushrooms and huge fungi: their caps overhang like a tree's crown (far trees stand for them)
            case "mushroom_stem", "brown_mushroom_block", "red_mushroom_block", "nether_wart_block", "warped_wart_block", "shroomlight" -> {
                return PLANT;
            }
            default -> {
            }
        }
        if (p.endsWith("_log") || p.endsWith("_stem")) return LOG;
        if (p.endsWith("_terracotta") || p.endsWith("_ore") || p.endsWith("_coral_block")) return GROUND;
        if (p.endsWith("_leaves") || p.endsWith("_tulip") || p.endsWith("_coral") || p.endsWith("_coral_fan")
            || p.endsWith("_mushroom") || p.endsWith("_roots") || p.endsWith("_fungus") || p.endsWith("_vines")
            || p.endsWith("_vines_plant") || p.endsWith("_sapling") || p.endsWith("_propagule")) return PLANT;
        switch (p) {
            case "short_grass", "tall_grass", "fern", "large_fern", "dead_bush", "bush", "firefly_bush", "short_dry_grass",
                 "tall_dry_grass", "dandelion", "poppy", "blue_orchid", "allium", "azure_bluet", "oxeye_daisy", "cornflower",
                 "lily_of_the_valley", "sunflower", "lilac", "rose_bush", "peony", "pink_petals", "wildflowers", "leaf_litter",
                 "cactus_flower", "seagrass", "tall_seagrass", "kelp", "kelp_plant", "sugar_cane", "cactus", "vine",
                 "glow_lichen", "lily_pad", "bamboo", "sweet_berry_bush", "moss_carpet", "pale_moss_carpet",
                 "pale_hanging_moss", "open_eyeblossom", "closed_eyeblossom", "pointed_dripstone", "hanging_roots",
                 "cave_vines", "cave_vines_plant", "spore_blossom", "azalea", "flowering_azalea", "big_dripleaf",
                 "big_dripleaf_stem", "small_dripleaf", "snow", "nether_sprouts", "sea_pickle", "cocoa", "mangrove_roots",
                 "sculk_vein" -> {
                return PLANT;
            }
            case "water", "lava", "bubble_column" -> {
                return FLUID;
            }
            default -> {
                return OTHER;
            }
        }
    }
}

package com.meakaandre.quicksilver.probe;

/**
 * The machine's CPU name and memory, read once (OSHI, which the game itself ships for its crash reports). Used by the
 * speed bench (which runner type a CI measurement came from) and the player bench's summary. Read-only; any failure
 * gives "unknown" / 0.
 */
public final class Machine {
    private static volatile String cpu;
    private static volatile long ramBytes = -1;

    private Machine() {
    }

    /** The CPU's own name ("AMD EPYC 7763 64-Core Processor"), or "unknown". */
    public static String cpuName() {
        String c = cpu;
        if (c == null) {
            try {
                c = new oshi.SystemInfo().getHardware().getProcessor().getProcessorIdentifier().getName();
                if (c == null || c.isBlank()) c = "unknown";
                c = c.trim().replaceAll("\\s+", " ");
            } catch (Throwable t) {
                c = "unknown";
            }
            cpu = c;
        }
        return c;
    }

    /** The machine's total memory in bytes, or 0 when it can't be read. */
    public static long ramBytes() {
        long r = ramBytes;
        if (r < 0) {
            try {
                r = new oshi.SystemInfo().getHardware().getMemory().getTotal();
            } catch (Throwable t) {
                r = 0;
            }
            ramBytes = r;
        }
        return r;
    }
}

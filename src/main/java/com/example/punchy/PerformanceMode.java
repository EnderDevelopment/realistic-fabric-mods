package com.example.punchy;

/**
 * Performance profiles tuned for low-end hardware (Intel Iris Xe, 8 GB shared VRAM, 16 GB RAM).
 * Each profile applies a coherent set of vanilla client options.
 */
public enum PerformanceMode {
    LOW(
            "Low",
            6,   // render distance in chunks
            6,   // simulation distance in chunks
            0.75, // entity distance scaling
            1,   // biome blend radius steps
            ParticleLevel.MINIMAL,
            CloudLevel.OFF,
            false, // entity shadows
            60     // framerate limit
    ),
    MEDIUM(
            "Medium",
            10,
            10,
            1.0,
            2,
            ParticleLevel.DECREASED,
            CloudLevel.FAST,
            false,
            60
    ),
    HIGH(
            "High",
            16,
            12,
            1.25,
            4,
            ParticleLevel.ALL,
            CloudLevel.PRETTY,
            true,
            120
    );

    /** Vanilla particle setting. */
    public enum ParticleLevel { ALL, DECREASED, MINIMAL }

    /** Vanilla cloud setting. */
    public enum CloudLevel { OFF, FAST, PRETTY }

    public final String label;
    public final int renderDistance;
    public final int simulationDistance;
    public final double entityDistanceScaling;
    public final int biomeBlendRadius;
    public final ParticleLevel particles;
    public final CloudLevel clouds;
    public final boolean entityShadows;
    public final int framerateLimit;

    PerformanceMode(String label, int renderDistance, int simulationDistance, double entityDistanceScaling,
                    int biomeBlendRadius, ParticleLevel particles, CloudLevel clouds,
                    boolean entityShadows, int framerateLimit) {
        this.label = label;
        this.renderDistance = renderDistance;
        this.simulationDistance = simulationDistance;
        this.entityDistanceScaling = entityDistanceScaling;
        this.biomeBlendRadius = biomeBlendRadius;
        this.particles = particles;
        this.clouds = clouds;
        this.entityShadows = entityShadows;
        this.framerateLimit = framerateLimit;
    }

    /** The next profile in LOW - MEDIUM - HIGH - LOW order. */
    public PerformanceMode next() {
        PerformanceMode[] values = values();
        return values[(ordinal() + 1) % values.length];
    }
}

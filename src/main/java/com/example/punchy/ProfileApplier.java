package com.example.punchy;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ParticleStatus;

/**
 * Applies a {@link PerformanceMode} to the vanilla client options.
 * Kept separate from the client entrypoint so it has one responsibility.
 */
public final class ProfileApplier {

    private ProfileApplier() {
    }

    public static void apply(MinecraftAccess mc, PerformanceMode mode) {
        mc.setRenderDistance(mode.renderDistance);
        mc.setSimulationDistance(mode.simulationDistance);
        mc.setEntityDistanceScaling(mode.entityDistanceScaling);
        mc.setBiomeBlendRadius(mode.biomeBlendRadius);
        mc.setParticleStatus(toVanilla(mode.particles));
        mc.setClouds(mode.clouds);
        mc.setEntityShadows(mode.entityShadows);
        mc.setFramerateLimit(mode.framerateLimit);
        mc.saveOptions();
    }

    public static ParticleStatus toVanilla(PerformanceMode.ParticleLevel level) {
        return switch (level) {
            case ALL -> ParticleStatus.ALL;
            case DECREASED -> ParticleStatus.DECREASED;
            case MINIMAL -> ParticleStatus.MINIMAL;
        };
    }

    /** Bridging helper so the client class supplies its option instances. */
    public interface MinecraftAccess {
        void setRenderDistance(int chunks);
        void setSimulationDistance(int chunks);
        void setEntityDistanceScaling(double scaling);
        void setBiomeBlendRadius(int radius);
        void setParticleStatus(ParticleStatus status);
        void setClouds(PerformanceMode.CloudLevel level);
        void setEntityShadows(boolean shadows);
        void setFramerateLimit(int fps);
        void saveOptions();
    }
}

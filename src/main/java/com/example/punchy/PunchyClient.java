package com.example.punchy;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/**
 * Client entrypoint: registers the profile toggle key and applies the selected
 * performance profile when it is pressed, plus a HUD overlay showing the active profile.
 */
public final class PunchyClient implements ClientModInitializer {
    private static KeyMapping toggleKey;
    private static PerformanceMode current = PerformanceMode.MEDIUM;
    private static int overlayTicks = 0;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.punchy.toggle", GLFW.GLFW_KEY_P, net.minecraft.client.KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                current = current.next();
                ProfileApplier.apply(new VanillaAccess(client), current);
                overlayTicks = 60;
            }
            if (overlayTicks > 0) {
                overlayTicks--;
            }
        });

        ProfileHud.register();
    }

    public static PerformanceMode currentMode() {
        return current;
    }

    public static boolean overlayVisible() {
        return overlayTicks > 0;
    }

    public static Component overlayText() {
        return Component.literal("Punchy profile: " + current.label);
    }

    /** Adapter that pushes values into the vanilla options of the running client. */
    private static final class VanillaAccess implements ProfileApplier.MinecraftAccess {
        private final Minecraft mc;

        VanillaAccess(Minecraft mc) {
            this.mc = mc;
        }

        @Override
        public void setRenderDistance(int chunks) {
            mc.options.renderDistance().set(chunks);
        }

        @Override
        public void setSimulationDistance(int chunks) {
            mc.options.simulationDistance().set(chunks);
        }

        @Override
        public void setEntityDistanceScaling(double scaling) {
            mc.options.entityDistanceScaling().set(scaling);
        }

        @Override
        public void setBiomeBlendRadius(int radius) {
            mc.options.biomeBlendRadius().set(radius);
        }

        @Override
        public void setParticleStatus(net.minecraft.server.level.ParticleStatus status) {
            mc.options.particles().set(status);
        }

        @Override
        public void setClouds(PerformanceMode.CloudLevel level) {
            mc.options.cloudStatus().set(switch (level) {
                case OFF -> net.minecraft.client.CloudStatus.OFF;
                case FAST -> net.minecraft.client.CloudStatus.FAST;
                case PRETTY -> net.minecraft.client.CloudStatus.FANCY;
            });
        }

        @Override
        public void setEntityShadows(boolean shadows) {
            mc.options.entityShadows().set(shadows);
        }

        @Override
        public void setFramerateLimit(int fps) {
            mc.options.framerateLimit().set(fps);
        }

        @Override
        public void saveOptions() {
            mc.options.save();
        }
    }
}

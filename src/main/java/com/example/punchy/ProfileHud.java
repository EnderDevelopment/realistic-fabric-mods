package com.example.punchy;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

/**
 * Draws a short overlay text with the active Punchy profile after each toggle.
 * One responsibility: HUD feedback only.
 */
@Environment(EnvType.CLIENT)
public final class ProfileHud {

    private ProfileHud() {
    }

    public static void register() {
        HudRenderCallback.EVENT.register((graphics, deltaTracker) -> render(graphics));
    }

    private static void render(GuiGraphics graphics) {
        if (!PunchyClient.overlayVisible()) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        Component text = PunchyClient.overlayText();
        int width = graphics.guiWidth();
        int x = (width - mc.font.width(text)) / 2;
        graphics.drawString(mc.font, text, x, 6, 0xFFFFFFFF, true);
    }
}

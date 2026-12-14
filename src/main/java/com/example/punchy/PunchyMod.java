package com.example.punchy;

import net.fabricmc.api.ModInitializer;

public final class PunchyMod implements ModInitializer {
    public static final String MOD_ID = "punchy";

    @Override
    public void onInitialize() {
        ModCommands.init();
    }
}

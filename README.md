# Punchy — a Minecraft Fabric performance-profile mod

Punchy is a lightweight client performance mod for Minecraft Java Edition 1.21.11 running on Fabric Loader, built to keep vanilla gameplay smooth on low-end hardware such as Intel Iris Xe integrated graphics with 16 GB of RAM. It ships three tuned performance profiles (Low, Medium, High) that instantly adjust render distance, simulation distance, entity distance scaling, biome blend radius, particles, clouds, entity shadows and the framerate limit, and it lets you cycle between them with a single keypress. A short HUD overlay confirms the active profile, and a `/punchy` command reports it in chat. All changes are applied directly to vanilla client options and saved immediately, so there is no config file to edit and no restart required.

## Install

1. Install Fabric Loader (0.20.1 or newer) for Minecraft 1.21.11.
2. Install Java 21 or newer.
3. Download Fabric API and place it in your `.minecraft/mods` folder.
4. Place the Punchy jar in the same `mods` folder.
5. Launch Minecraft with the Fabric 1.21.11 profile.

## Use

1. In-game, press **P** (rebindable in Options → Controls, under the Punchy category) to cycle profiles: Low → Medium → High → Low.
2. Watch the HUD overlay at the top of the screen showing the active profile (visible for about 3 seconds after each toggle).
3. Profile details:
   - **Low** — 6 chunk render and simulation distance, minimal particles, clouds off, no entity shadows, entity distance 0.75, 60 FPS cap. Best for integrated graphics.
   - **Medium** — 10 chunk render and simulation distance, decreased particles, fast clouds, no entity shadows, entity distance 1.0, 60 FPS cap.
   - **High** — 16 chunk render / 12 chunk simulation distance, all particles, fancy clouds, entity shadows on, entity distance 1.25, 120 FPS cap.
4. Type `/punchy` in chat to confirm which profile is active.
5. Options are written to `options.txt` on every toggle, so they persist between sessions.

Note: Punchy only tunes vanilla client settings. It does not include, bundle or replace third-party mods such as Voxy, Create, Terralith, Biomes O' Plenty or Macaw's mods, and it does not modify world generation, blocks or items.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/3e2a95ab-8a8a-46ce-96ea-ba9de4e2613c?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=3e2a95ab-8a8a-46ce-96ea-ba9de4e2613c

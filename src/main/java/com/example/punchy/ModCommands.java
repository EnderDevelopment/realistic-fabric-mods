package com.example.punchy;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("punchy").executes(context -> {
                    context.getSource().sendSuccess(
                            () -> Component.literal("Punchy: hold the toggle key client-side to switch performance profiles."),
                            false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}

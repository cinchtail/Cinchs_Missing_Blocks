package net.cinchtail.cinchsmissingblocks.network;

import net.cinchtail.cinchsmissingblocks.config.ModConfigs;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;

public class ClientConfigSync {

    public static void register() {

        ClientPlayNetworking.registerGlobalReceiver(
                ConfigSyncPayload.TYPE,
                (payload, ctx) -> {

                    boolean serverValue = payload.enableTuffBrickPillar();
                    boolean clientValue = ModConfigs.enableTuffBrickPillar;

                    if (serverValue != clientValue) {

                        ctx.client().execute(() -> {

                            Minecraft mc = ctx.client();

                            if (mc.player == null || mc.level == null) {
                                return;
                            }

                            Component message = Component.literal(
                                    "Config Mismatch\n\n" +
                                            "Your Cinch's Missing Blocks config does not match the server.\n\n" +
                                            "Server requires: \"enableTuffBrickPillar\": " + serverValue + "\n" +
                                            "Your config: \"enableTuffBrickPillar\": " + clientValue + "\n\n" +
                                            "Please update your config and reconnect.\n\n" +
                                            "Your config is located in .minecraft/config/cinchsmissingblocks.json."
                            );

                            mc.disconnect(new TitleScreen(), false);

                            mc.setScreenAndShow(
                                    new DisconnectedScreen(
                                            new TitleScreen(),
                                            Component.literal("Disconnected"),
                                            message
                                    )
                            );
                        });
                    }
                }
        );
    }
}
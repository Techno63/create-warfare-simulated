package com.julian.createwarfare.gui;

import net.minecraft.client.Minecraft;

public final class ClientGuiPayloadHandler {

    private ClientGuiPayloadHandler() {
    }

    public static void handle(CWGuiBuilder.OpenPayload payload) {
        Minecraft.getInstance().setScreen(CWGuiScreen.fromPayload(payload));
    }
}

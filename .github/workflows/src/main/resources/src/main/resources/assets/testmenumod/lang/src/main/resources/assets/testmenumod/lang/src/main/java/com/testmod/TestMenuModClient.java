package com.testmod;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class TestMenuModClient implements ClientModInitializer {
    public static final String MOD_ID = "testmenumod";

    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(MOD_ID, "main")
    );

    private static final KeyMapping OPEN_MENU_KEY = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.testmenumod.open_menu",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_RSHIFT,
                    CATEGORY
            )
    );

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_MENU_KEY.consumeClick()) {
                if (client.player == null) {
                    continue;
                }
                if (client.gui.screen() == null) {
                    client.gui.setScreen(new TestMenuScreen());
                }
            }
        });
    }
}

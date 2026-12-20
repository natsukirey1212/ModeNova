package com.testmod;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class TestMenuModClient implements ClientModInitializer {
    private static final String MOD_ID = "testmenumod";
    private static final String CATEGORY_PATH = "main";
    private static final String KEY_OPEN_MENU = "key.testmenumod.open_menu";

    @Override
    public void onInitializeClient() {
        ModuleManager.init();

        KeyMapping.Category category = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(MOD_ID, CATEGORY_PATH));
        KeyMapping openMenu = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            KEY_OPEN_MENU, InputConstants.Type.KEYBOARD, InputConstants.KEY_RSHIFT, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ModuleManager.tick(client);
            while (openMenu.consumeClick()) {
                if (client.gui.screen() == null) {
                    client.gui.setScreen(new TestMenuScreen());
                }
            }
        });
    }
}

package com.testmod;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class TestMenuScreen extends Screen {
    private static final String MESSAGE = "все работает";

    public TestMenuScreen() {
        super(Component.literal(MESSAGE));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        int x = (this.width - this.font.width(MESSAGE)) / 2;
        int y = (this.height - this.font.lineHeight) / 2;
        graphics.text(this.font, MESSAGE, x, y, 0xFFFFFFFF, true);
    }
}

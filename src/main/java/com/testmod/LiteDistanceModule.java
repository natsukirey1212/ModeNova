package com.testmod;

import net.minecraft.client.Minecraft;

public final class LiteDistanceModule extends ClientModule {
    private static final int LITE_RENDER_DISTANCE = 6;

    private int previousDistance = -1;

    public LiteDistanceModule() {
        super("Lite Distance", "Дальность прорисовки 6 чанков", Category.OPTIMIZATION);
    }

    @Override
    protected void onEnable() {
        Minecraft mc = Minecraft.getInstance();
        previousDistance = mc.options.renderDistance().get();
        mc.options.renderDistance().set(LITE_RENDER_DISTANCE);
    }

    @Override
    protected void onDisable() {
        if (previousDistance > 0) {
            Minecraft.getInstance().options.renderDistance().set(previousDistance);
            previousDistance = -1;
        }
    }
}

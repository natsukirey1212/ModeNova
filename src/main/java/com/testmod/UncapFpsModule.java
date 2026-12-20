package com.testmod;

import net.minecraft.client.Minecraft;

public final class UncapFpsModule extends ClientModule {
    private static final int UNLIMITED_FPS_VALUE = 260;

    private int previousLimit = -1;

    public UncapFpsModule() {
        super("Uncap FPS", "Снимает лимит кадров", Category.OPTIMIZATION);
    }

    @Override
    protected void onEnable() {
        Minecraft mc = Minecraft.getInstance();
        previousLimit = mc.options.framerateLimit().get();
        mc.options.framerateLimit().set(UNLIMITED_FPS_VALUE);
    }

    @Override
    protected void onDisable() {
        if (previousLimit > 0) {
            Minecraft.getInstance().options.framerateLimit().set(previousLimit);
            previousLimit = -1;
        }
    }
}

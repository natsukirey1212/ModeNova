package com.testmod;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.Minecraft;

public final class ModuleManager {
    private static final List<ClientModule> MODULES = new ArrayList<>();

    private ModuleManager() {
    }

    public static void init() {
        if (!MODULES.isEmpty()) {
            return;
        }
        MODULES.add(new FullbrightModule());
        MODULES.add(new UncapFpsModule());
        MODULES.add(new LiteDistanceModule());
    }

    public static List<ClientModule> inCategory(Category category) {
        List<ClientModule> result = new ArrayList<>();
        for (ClientModule module : MODULES) {
            if (module.category() == category) {
                result.add(module);
            }
        }
        return result;
    }

    public static void tick(Minecraft mc) {
        for (ClientModule module : MODULES) {
            if (module.isEnabled()) {
                module.onTick(mc);
            }
        }
    }
}

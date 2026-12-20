package com.testmod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public final class FullbrightModule extends ClientModule {
    private static final int EFFECT_DURATION_TICKS = 100_000;
    private static final int REFRESH_BELOW_TICKS = 2_000;
    private static final int EFFECT_AMPLIFIER = 0;

    public FullbrightModule() {
        super("Fullbright", "Максимальная яркость без ламп", Category.RENDER);
    }

    @Override
    public void onTick(Minecraft mc) {
        LocalPlayer player = mc.player;
        if (player == null) {
            return;
        }
        MobEffectInstance current = player.getEffect(MobEffects.NIGHT_VISION);
        if (current == null || current.getDuration() < REFRESH_BELOW_TICKS) {
            player.addEffect(new MobEffectInstance(
                MobEffects.NIGHT_VISION, EFFECT_DURATION_TICKS, EFFECT_AMPLIFIER, false, false, false));
        }
    }

    @Override
    protected void onDisable() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            player.removeEffect(MobEffects.NIGHT_VISION);
        }
    }
}

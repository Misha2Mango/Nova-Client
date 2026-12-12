package com.nova.client.module;

/** Placeholder-free simple "ore glow": toggles Fullbright-style night vision plus a HUD tag.
 *  True block-hiding X-ray needs a mixin; see README. */
public class Xray extends Module {
    public Xray() { super("Glow"); }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        mc.player.addStatusEffect(new net.minecraft.entity.effect.StatusEffectInstance(
                net.minecraft.entity.effect.StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
    }

    @Override
    public void onDisable() {
        if (mc.player != null) mc.player.removeStatusEffect(net.minecraft.entity.effect.StatusEffects.NIGHT_VISION);
    }
}

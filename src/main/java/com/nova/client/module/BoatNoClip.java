package com.nova.client.module;

import net.minecraft.entity.Entity;
import net.minecraft.registry.tag.EntityTypeTags;

/** Lets your boat pass through blocks. Pair it with BoatFly to travel through terrain. */
public class BoatNoClip extends Module {
    public BoatNoClip() { super("BoatNoClip"); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p == null) return;
        Entity boat = p.getVehicle();
        if (boat != null && boat.getType().isIn(EntityTypeTags.BOAT)) {
            boat.noClip = true;
        }
    }

    @Override
    public void onDisable() {
        if (mc.player != null && mc.player.getVehicle() != null) {
            mc.player.getVehicle().noClip = false;
        }
    }
}

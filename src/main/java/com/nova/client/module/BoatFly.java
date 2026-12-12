package com.nova.client.module;

import net.minecraft.entity.Entity;
import net.minecraft.registry.tag.EntityTypeTags;

public class BoatFly extends Module {
    public static final double SPEED = 1.2;     // horizontal speed
    public static final double VERTICAL = 0.6;  // up/down speed

    public BoatFly() { super("BoatFly"); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p == null) return;
        Entity boat = p.getVehicle();
        if (boat == null || !boat.getType().isIn(EntityTypeTags.BOAT)) return;

        var o = mc.options;
        double f = (o.forwardKey.isPressed() ? 1 : 0) - (o.backKey.isPressed() ? 1 : 0);
        double l = (o.leftKey.isPressed() ? 1 : 0) - (o.rightKey.isPressed() ? 1 : 0);
        double vy = (o.jumpKey.isPressed() ? VERTICAL : 0) - (o.sneakKey.isPressed() ? VERTICAL : 0);

        double vx = 0, vz = 0;
        if (f != 0 || l != 0) {
            double len = Math.sqrt(f * f + l * l);
            f /= len; l /= len;
            double yaw = Math.toRadians(p.getYaw());
            vx = (-Math.sin(yaw) * f + Math.cos(yaw) * l) * SPEED;
            vz = (Math.cos(yaw) * f + Math.sin(yaw) * l) * SPEED;
        }

        boat.setYaw(p.getYaw());
        boat.setNoGravity(true);
        boat.setVelocity(vx, vy, vz);
        boat.fallDistance = 0;
    }

    @Override
    public void onDisable() {
        if (mc.player != null && mc.player.getVehicle() != null) {
            mc.player.getVehicle().setNoGravity(false);
        }
    }
}

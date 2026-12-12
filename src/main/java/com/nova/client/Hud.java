package com.nova.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.font.TextRenderer;

import java.util.Comparator;
import java.util.List;

public class Hud {
    public static void render(DrawContext ctx, ModuleManager mgr) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        TextRenderer tr = mc.textRenderer;
        int w = mc.getWindow().getScaledWidth();
        int h = mc.getWindow().getScaledHeight();

        // Rainbow watermark
        long t = System.currentTimeMillis();
        String title = "Nova Client";
        int x = 4;
        for (int i = 0; i < title.length(); i++) {
            int rgb = java.awt.Color.HSBtoRGB(((t / 20) % 360 + i * 12) / 360f, 0.65f, 1f) & 0xFFFFFF;
            String ch = String.valueOf(title.charAt(i));
            ctx.drawTextWithShadow(tr, ch, x, 4, 0xFF000000 | rgb);
            x += tr.getWidth(ch);
        }

        // Array list (enabled modules, longest first, right aligned)
        List<ModuleManager.Bound> on = mgr.modules.stream()
                .filter(b -> b.module().isEnabled())
                .sorted(Comparator.comparingInt((ModuleManager.Bound b) -> -tr.getWidth(b.module().name)))
                .toList();
        int y = 4, i = 0;
        for (ModuleManager.Bound b : on) {
            String n = b.module().name;
            int tw = tr.getWidth(n);
            int rgb = java.awt.Color.HSBtoRGB(((t / 20) % 360 + i * 25) / 360f, 0.6f, 1f) & 0xFFFFFF;
            ctx.fill(w - tw - 8, y - 1, w - 2, y + 10, 0x90000000);
            ctx.fill(w - 2, y - 1, w, y + 10, 0xFF000000 | rgb);
            ctx.drawTextWithShadow(tr, n, w - tw - 5, y, 0xFF000000 | rgb);
            y += 11; i++;
        }

        // Info (bottom left): FPS + coords
        var p = mc.player;
        String info = String.format("FPS %d   XYZ %.1f %.1f %.1f", mc.getCurrentFps(), p.getX(), p.getY(), p.getZ());
        ctx.drawTextWithShadow(tr, info, 4, h - 12, 0xFFFFFFFF);
    }
}

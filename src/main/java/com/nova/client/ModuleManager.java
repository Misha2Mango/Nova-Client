package com.nova.client;

import com.nova.client.module.Module;
import com.nova.client.module.*;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private static final KeyBinding.Category CATEGORY =
            KeyBinding.Category.create(net.minecraft.util.Identifier.of("novaclient", "main"));

    public record Bound(Module module, KeyBinding key) {}
    public final List<Bound> modules = new ArrayList<>();

    public void init() {
        add(new Fly(), GLFW.GLFW_KEY_G);
        add(new Speed(), GLFW.GLFW_KEY_H);
        add(new Sprint(), GLFW.GLFW_KEY_R);
        add(new Fullbright(), GLFW.GLFW_KEY_B);
        add(new Nofall(), GLFW.GLFW_KEY_N);
        add(new Xray(), GLFW.GLFW_KEY_X);
        add(new BoatFly(), GLFW.GLFW_KEY_J);
        add(new BoatNoClip(), GLFW.GLFW_KEY_K);
    }

    private void add(Module m, int defaultKey) {
        KeyBinding kb = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nova." + m.name.toLowerCase(), InputUtil.Type.KEYSYM, defaultKey, CATEGORY));
        modules.add(new Bound(m, kb));
    }

    public void tick() {
        for (Bound b : modules) {
            while (b.key().wasPressed()) b.module().toggle();
            if (b.module().isEnabled()) b.module().onTick();
        }
    }
}

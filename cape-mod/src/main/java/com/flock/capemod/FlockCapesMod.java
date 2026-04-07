package com.flock.capemod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import com.flock.capemod.screen.CapeSelectionScreen;

public class FlockCapesMod implements ClientModInitializer {
    public static final String MOD_ID = "flock-capes";

    @Override
    public void onInitializeClient() {
        CapeManager.init();

        KeyBinding openCapeMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.flock-capes.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_C,
                "category.flock-capes.general"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openCapeMenuKey.wasPressed()) {
                if (client.player != null && CapeManager.isPlayerWhitelisted(client.player.getUuid())) {
                    client.setScreen(new CapeSelectionScreen());
                }
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                CapeManager.tick();
            }
        });
    }
}

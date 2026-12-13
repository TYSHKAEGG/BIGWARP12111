package ru.bigwarp;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class BigWarp implements ClientModInitializer {
    static KeyMapping menuKey, editKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category cat = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("bigwarp", "main"));
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.bigwarp.menu", InputConstants.Type.KEYSYM, InputConstants.KEY_G, cat));
        editKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.bigwarp.edit", InputConstants.Type.KEYSYM, InputConstants.KEY_LALT, cat));
        Points.load();
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (menuKey.consumeClick()) {
                if (mc.player != null && mc.screen == null) {
                    mc.setScreen(new WheelScreen(editKey.isDown()));
                }
            }
        });
    }

    static void sound(SoundEvent s, float pitch, float volume) {
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(s, pitch, volume));
    }
}

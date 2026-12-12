package com.avi.client.mixin;

import com.avi.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundSource;

public class SoundManager {
    public static void playNotification() {
        Minecraft.getInstance().getSoundManager().play(
                SimpleSoundInstance.forUI(
                        ModSounds.NOTIFICATION,
                        1.0F
                )
        );
    }
}

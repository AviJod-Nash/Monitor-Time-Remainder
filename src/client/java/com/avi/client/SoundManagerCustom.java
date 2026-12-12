
package com.avi.client;

import com.avi.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundSource;

public class SoundManagerCustom {

    public static void playNotification() {
        Minecraft.getInstance().getSoundManager().play(
                SimpleSoundInstance.forPreview(
                        ModSounds.NOTIFICATION,
                        SoundSource.MASTER,
                        1.0F
                )
        );
    }
}

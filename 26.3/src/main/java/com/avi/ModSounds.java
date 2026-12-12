package com.avi;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent NOTIFICATION =
            register("notification");

    private static SoundEvent register(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(MonitorTimeRemainder.MOD_ID, name);

        return Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                id,
                SoundEvent.createVariableRangeEvent(id)
        );
    }

    public static void initialize() {
    }
}

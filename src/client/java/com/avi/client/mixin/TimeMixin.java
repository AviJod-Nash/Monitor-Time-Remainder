package com.avi.client.mixin;

import com.avi.client.GTimer;
import net.minecraft.client.Minecraft;
import net.minecraft.world.ticks.WorldGenTickAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class TimeMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void updateTimer(CallbackInfo info) {
        GTimer.INSTANCE.tick();
    }
}

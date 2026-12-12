package com.avi.client.mixin;

import com.avi.client.GTime;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class TimeMixin {
	@Inject(at = @At("TAIL"), method = "tick")
	private void ticktime(CallbackInfo info) {
		GTime.INSTANCE.tick();
	}
}
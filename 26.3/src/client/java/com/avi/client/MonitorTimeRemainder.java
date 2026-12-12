package com.avi.client;

import com.avi.ModSounds;
import net.fabricmc.api.ClientModInitializer;

public class MonitorTimeRemainder implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModSounds.initialize();
		Configuration.loadConfig();
	}
}
package com.avi.client;

import com.avi.ModSounds;
import net.fabricmc.api.ClientModInitializer;

public class MonitorTimeReminderClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ConfigClient.loadConfig();
		ModSounds.initialize();
	}
}
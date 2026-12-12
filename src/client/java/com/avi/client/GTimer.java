package com.avi.client;

import com.avi.client.notification.NotificationMessages;
import net.minecraft.client.Minecraft;

public class GTimer {

    public static final GTimer INSTANCE = new GTimer();

    long gameTimeN  = ConfigClient.GAME_TIME * 60_000_000_000L;
    long breakTimeN = ConfigClient.BREAK_TIME * 60_000_000_000L;

    private long startTime;
    private long breakTime;

    private boolean running = false;
    private boolean onBreak = false;

    public void Start() {
        startTime = System.nanoTime();
        running = true;
        onBreak = false;
    }

    public void tick() {
        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null) {
            running = false;
            return;
        }

        if (!running) {
            Start();
            return;
        }

        long now = System.nanoTime();

        if (!onBreak) {
            if (now - startTime >= gameTimeN) {
                onBreak = true;
                breakTime = now;
                mc.player.sendSystemMessage(NotificationMessages.getRandomMessages());
                SoundManagerCustom.playNotification();
            }
        } else if (now - breakTime >= breakTimeN) {
            startTime = now;
            onBreak = false;
        }
    }
}

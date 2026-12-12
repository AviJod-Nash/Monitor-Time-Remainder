package com.avi.client;

import net.minecraft.network.chat.Component;

import java.util.Random;

public class NotificationMessages {

    private static final Random RANDOM = new Random();

    private static final String[] MESSAGES = {
            "message.mtr.timer.1",
            "message.mtr.timer.2",
            "message.mtr.timer.3",
            "message.mtr.timer.4",
            "message.mtr.timer.5"
    };

    public static Component getRandomMessage() {
        int index = RANDOM.nextInt(MESSAGES.length);

        return Component.translatable(MESSAGES[index]);
    }
}
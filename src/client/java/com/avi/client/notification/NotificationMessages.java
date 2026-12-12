package com.avi.client.notification;

import net.minecraft.network.chat.Component;
import java.util.Random;

public class NotificationMessages {
    private static final Random RANDOM = new Random();

    private static final String[] MESSAGES = {
            "mtr.messages.msg1",
            "mtr.messages.msg2",
            "mtr.messages.msg3",
            "mtr.messages.msg4",
            "mtr.messages.msg5",
    };

    public static Component getRandomMessages() {
        int index = RANDOM.nextInt(MESSAGES.length);
        return Component.translatable(MESSAGES[index]);
    }
}

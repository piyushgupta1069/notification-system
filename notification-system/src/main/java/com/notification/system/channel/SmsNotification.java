package com.notification.system.channel;

import com.notification.system.exception.NotificationFailedException;
import com.notification.system.model.Notification;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component("SMS")
public class SmsNotification implements NotificationChannel {

    private static final Random random = new Random();

    @Override
    public void send(Notification notification) {
        if (random.nextBoolean()) {
            throw new NotificationFailedException("SMS gateway failure");
        }

        System.out.println(
                "SMS sent to " + notification.getRecipient()
                        + " : " + notification.getMessage()
        );
    }
}

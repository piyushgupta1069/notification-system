package com.notification.system.channel;

import com.notification.system.model.Notification;
import org.springframework.stereotype.Component;

@Component("PUSH")
public class PushNotification implements NotificationChannel {

    @Override
    public void send(Notification notification) {
        System.out.println(
                "PUSH sent to " + notification.getRecipient()
                        + " : " + notification.getMessage()
        );
    }
}

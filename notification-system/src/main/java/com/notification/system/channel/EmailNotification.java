package com.notification.system.channel;

import com.notification.system.model.Notification;
import org.springframework.stereotype.Component;

@Component("EMAIL")
public class EmailNotification implements NotificationChannel {

    @Override
    public void send(Notification notification) {
        System.out.println(
                "EMAIL sent to " + notification.getRecipient()
                        + " : " + notification.getMessage()
        );
    }
}

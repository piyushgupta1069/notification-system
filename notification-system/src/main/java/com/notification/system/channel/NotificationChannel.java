package com.notification.system.channel;

import com.notification.system.model.Notification;

public interface NotificationChannel {
    void send(Notification notification);
}

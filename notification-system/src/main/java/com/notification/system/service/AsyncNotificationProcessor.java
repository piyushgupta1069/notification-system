package com.notification.system.service;

import com.notification.system.dto.NotificationRequest;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class AsyncNotificationProcessor {

    private final NotificationService notificationService;

    public AsyncNotificationProcessor(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Async
    public void processAsync(NotificationRequest request) {
        notificationService.processNotification(request);
    }
}

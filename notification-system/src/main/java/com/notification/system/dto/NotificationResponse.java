package com.notification.system.dto;

import com.notification.system.model.enums.NotificationStatus;

import java.time.LocalDateTime;

public class NotificationResponse {

    public Long id;
    public String recipient;
    public String message;
    public String channel;
    public NotificationStatus status;
    public int retryCount;
    public LocalDateTime createdAt;
}

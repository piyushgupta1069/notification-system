package com.notification.system.controller;

import com.notification.system.dto.NotificationRequest;
import com.notification.system.dto.NotificationResponse;
import com.notification.system.service.AsyncNotificationProcessor;
import com.notification.system.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService service;
    private final AsyncNotificationProcessor asyncProcessor;

    public NotificationController(NotificationService service,  AsyncNotificationProcessor asyncProcessor) {
        this.service = service;
        this.asyncProcessor = asyncProcessor;

    }

    @PostMapping
    public String send(@RequestBody NotificationRequest request) {
        asyncProcessor.processAsync(request);
        return "Notification request accepted and processing asynchronously";
    }

    @GetMapping
    public List<NotificationResponse> getAll() {
        return service.getAllNotifications();
    }

}

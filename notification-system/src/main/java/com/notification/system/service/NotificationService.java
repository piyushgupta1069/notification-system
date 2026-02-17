package com.notification.system.service;

import com.notification.system.channel.NotificationChannel;
import com.notification.system.dto.NotificationRequest;
import com.notification.system.dto.NotificationResponse;
import com.notification.system.exception.NotificationFailedException;
import com.notification.system.factory.NotificationFactory;
import com.notification.system.model.Notification;
import com.notification.system.model.entity.NotificationEntity;
import com.notification.system.model.enums.NotificationStatus;
import com.notification.system.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationFactory factory;
    private final NotificationRepository repository;

    public NotificationService(NotificationFactory factory, NotificationRepository repository) {
        this.factory = factory;
        this.repository = repository;
    }

    public List<NotificationResponse> getAllNotifications() {

        return repository.findAll()
                .stream()
                .map(entity -> {
                    NotificationResponse response = new NotificationResponse();
                    response.id = entity.getId();
                    response.recipient = entity.getRecipient();
                    response.message = entity.getMessage();
                    response.channel = entity.getChannel();
                    response.status = entity.getStatus();
                    response.retryCount = entity.getRetryCount();
                    response.createdAt = entity.getCreatedAt();
                    return response;
                })
                .toList();
    }

    public void processNotification(NotificationRequest request) {

        for (String type : request.channels) {

            Notification notification =
                    new Notification(request.recipient, request.message);

            NotificationEntity entity = new NotificationEntity();
            entity.setRecipient(request.recipient);
            entity.setMessage(request.message);
            entity.setChannel(type);
            entity.setStatus(NotificationStatus.PENDING);
            entity.setRetryCount(0);
            entity.setCreatedAt(LocalDateTime.now());

            entity = repository.save(entity);

            try {
                NotificationChannel channel = factory.getChannel(type);
                channel.send(notification);

                entity.setStatus(NotificationStatus.SENT);

            } catch (NotificationFailedException ex) {

                entity.setRetryCount(entity.getRetryCount() + 1);
                entity.setStatus(NotificationStatus.FAILED);

            }

            repository.save(entity);
        }
    }

}

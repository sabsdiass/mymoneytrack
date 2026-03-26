package com.mymoneytrack.mymoneytrack.notification.application;

import com.mymoneytrack.mymoneytrack.notification.domain.model.Notification;
import com.mymoneytrack.mymoneytrack.notification.domain.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CreateNotificationService {

    private final NotificationRepository repository;

    public Notification execute(String message, String type, String createdBy, String targetRole) {

        Notification notification = new Notification();

        notification.setMessage(message);
        notification.setType(type);
        notification.setCreatedBy(createdBy);
        notification.setTargetRole(targetRole);
        notification.setCreatedAt(LocalDateTime.now());

        return repository.save(notification);
    }
}
package com.mymoneytrack.mymoneytrack.notification.application;

import com.mymoneytrack.mymoneytrack.notification.domain.model.Notification;
import com.mymoneytrack.mymoneytrack.notification.domain.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReadNotificationService {

    private final NotificationRepository repository;

    public List<Notification> execute(String role) {
        return repository.findByTargetRoleOrderByCreatedAtDesc(role);
    }
}
package com.mymoneytrack.mymoneytrack.notification.infrastructure;

import com.mymoneytrack.mymoneytrack.notification.application.ReadNotificationService;
import com.mymoneytrack.mymoneytrack.notification.domain.model.Notification;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final ReadNotificationService service;

    @GetMapping
    public List<Notification> getNotifications() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String role = auth.getAuthorities().stream()
                .findFirst()
                .map(r -> r.getAuthority().replace("ROLE_", ""))
                .orElse("USER");

        return service.execute(role);
    }
}
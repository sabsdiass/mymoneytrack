package com.mymoneytrack.mymoneytrack.create.application;

import com.mymoneytrack.mymoneytrack.domain.model.Movement;
import com.mymoneytrack.mymoneytrack.domain.repository.MovementRepository;
import com.mymoneytrack.mymoneytrack.notification.application.CreateNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateMovementService {

    private final MovementRepository repository;
    private final CreateNotificationService notificationService;

    public Movement execute(Movement movement) {

        Movement saved = repository.save(movement);

        // PEGAR USUÁRIO LOGADO
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String role = auth.getAuthorities().stream()
                .findFirst()
                .map(r -> r.getAuthority().replace("ROLE_", ""))
                .orElse("USER");

        // SE FOR ADMIN OU SUPER ELE CRIA NOTIFICAÇÃO PRO USER
        if (role.equals("ADMIN") || role.equals("SUPERADMIN")) {

            String actor = role.equals("SUPERADMIN") ? "SUPER" : role;

            String message = actor + " created: " + movement.getDescription();

            notificationService.execute(
                    message,
                    "info",
                    actor,
                    "USER"
            );
        }

        return saved;
    }
}
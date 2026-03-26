package com.mymoneytrack.mymoneytrack.delete.application;

import com.mymoneytrack.mymoneytrack.domain.model.Movement;
import com.mymoneytrack.mymoneytrack.domain.repository.MovementRepository;
import com.mymoneytrack.mymoneytrack.notification.application.CreateNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteMovementService {

    private final MovementRepository repository;
    private final CreateNotificationService notificationService;

    public void execute(Long id) {

        // BUSCA O MOVEMENT ANTES DE APAGAR
        Movement movement = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movement not found"));

        String description = movement.getDescription();

        // DELETA
        repository.deleteById(id);

        // PEGA ROLE DO USUÁRIO LOGADO
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String role = auth.getAuthorities().stream()
                .findFirst()
                .map(r -> r.getAuthority().replace("ROLE_", ""))
                .orElse("USER");

        // SÓ ADMIN OU SUPER GERAM NOTIFICAÇÃO
        if (role.equals("ADMIN") || role.equals("SUPERADMIN")) {

            String actor = role.equals("SUPERADMIN") ? "SUPER" : role;

            String message = actor + " deleted: " + description;

            notificationService.execute(
                    message,
                    "warning",
                    actor,
                    "USER"
            );
        }
    }
}
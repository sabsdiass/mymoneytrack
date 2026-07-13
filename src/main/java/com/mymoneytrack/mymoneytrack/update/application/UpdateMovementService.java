package com.mymoneytrack.mymoneytrack.update.application;

import com.mymoneytrack.mymoneytrack.domain.model.Movement;
import com.mymoneytrack.mymoneytrack.domain.repository.MovementRepository;
import com.mymoneytrack.mymoneytrack.notification.application.CreateNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateMovementService {

    private final MovementRepository repository;
    private final CreateNotificationService notificationService;

    public Movement execute(Long id, Movement updatedData) {

        return repository.findById(id).map(movement -> {

            movement.setDescription(updatedData.getDescription());
            movement.setAmount(updatedData.getAmount());
            movement.setCategory(updatedData.getCategory());
            movement.setDate(updatedData.getDate());

            Movement saved = repository.save(movement);

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();

            String role = auth.getAuthorities().stream()
                    .findFirst()
                    .map(r -> r.getAuthority().replace("ROLE_", ""))
                    .orElse("USER");

            // SUPER tem a autorização de editar o movimento
            if (role.equals("SUPERADMIN")) {

                String actor = "SUPER";
                String message = actor + " updated: " + saved.getDescription();

                notificationService.execute(
                        message,
                        "info",
                        actor,
                        "USER"
                );
            }

            return saved;

        }).orElseThrow(() -> new RuntimeException("Registro não encontrado!"));
    }
}
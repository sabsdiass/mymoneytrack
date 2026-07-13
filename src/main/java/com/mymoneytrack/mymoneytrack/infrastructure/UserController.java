package com.mymoneytrack.mymoneytrack.infrastructure;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @GetMapping("/me")
    public Map<String, String> getLoggedUser() {
        // Pega o usuário que está autenticado no momento
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        Map<String, String> user = new HashMap<>();

        if (auth != null && auth.isAuthenticated()) {
            // Pega o nome do usuário (e-mail ou username)
            user.put("name", auth.getName());

            // Uso do replace para tirar o prefixo "ROLE_" e aparecer limpo no topo
            String role = auth.getAuthorities().stream()
                    .findFirst()
                    .map(r -> r.getAuthority().replace("ROLE_", ""))
                    .orElse("USER");

            user.put("role", role);
        } else {
            user.put("name", "Visitante");
            user.put("role", "GUEST");
        }

        return user;
    }
}
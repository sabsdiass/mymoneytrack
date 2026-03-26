package com.mymoneytrack.mymoneytrack.infrastructure.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. DESATIVAR CSRF: Essencial para que o JS (Fetch) envie dados sem erro 403
                .csrf(csrf -> csrf.disable())

                // 2. H2-CONSOLE: Permite que os frames do banco de dados apareçam no navegador
                .headers(headers -> headers.frameOptions(f -> f.disable()))

                // 3. REGRAS DE AUTORIZAÇÃO (O "CRACHÁ")
                .authorizeHttpRequests(auth -> auth
                        // LIBERAR a porta de entrada (index), CSS, JS e Imagens
                        .requestMatchers("/index.html", "/css/**", "/js/**", "/images/**").permitAll()
                        .requestMatchers(new AntPathRequestMatcher("/h2-console/**")).permitAll()

                        // REGRAS DAS ROLES (MULTIROL):
                        // Somente SUPERADMIN tem permissão para Editar (PUT)
                        .requestMatchers(HttpMethod.PUT, "/api/movements/**").hasRole("SUPERADMIN")

                        // ADMIN e SUPERADMIN podem Deletar (DELETE)
                        .requestMatchers(HttpMethod.DELETE, "/api/movements/**").hasAnyRole("ADMIN", "SUPERADMIN")

                        // Qualquer outra página (como o dashboard.html) exige estar logado
                        .anyRequest().authenticated()
                )

                // 4. CONFIGURAÇÃO DO FLUXO DE LOGIN
                .formLogin(form -> form
                        .loginPage("/index.html")           // Sua Landing Page com formulário de login
                        .loginProcessingUrl("/login")       // O destino do "action" do seu formulário
                        .defaultSuccessUrl("/dashboard.html", true) // Onde o usuário cai após o login
                        .permitAll()
                )

                // 5. CONFIGURAÇÃO DE LOGOUT
                .logout(logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                        .logoutSuccessUrl("/index.html")    // Volta para o início após sair
                        .permitAll()
                )

                // Mantém suporte para autenticação básica (bom para testar no Postman/Insomnia)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    // 6. USUÁRIOS DE TESTE (DIRETO NA MEMÓRIA)
    @Bean
    public UserDetailsService userDetailsService() {
        // Papel: Básico
        UserDetails basico = User.withDefaultPasswordEncoder()
                .username("user@teste.com")
                .password("123")
                .roles("USER")
                .build();

        // Papel: Admin
        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin@teste.com")
                .password("123")
                .roles("ADMIN")
                .build();

        // Papel: SuperAdmin
        UserDetails superAdmin = User.withDefaultPasswordEncoder()
                .username("super@teste.com")
                .password("123")
                .roles("SUPERADMIN")
                .build();

        return new InMemoryUserDetailsManager(basico, admin, superAdmin);
    }
}
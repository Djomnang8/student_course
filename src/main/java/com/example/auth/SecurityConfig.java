package com.example.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Désactivation du CSRF (nécessaire pour les APIs Stateless)
                .csrf(csrf -> csrf.disable())

                // 2. Configuration de la session en mode STATELESS (pas de session côté serveur)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 3. Définition des règles d'accès aux URLs
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()      // Permet l'accès au login sans token
                        .requestMatchers("/api/auth/**").permitAll()  // Sécurité supplémentaire selon vos routes
                        .anyRequest().authenticated()                 // Toutes les autres routes demandent un jeton
                )

                // 4. AJOUT DU FILTRE JWT : On dit à Spring d'exécuter JwtFilter avant le filtre de login standard
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
package com.example.auth;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Filtre qui intercepte chaque requête HTTP pour vérifier la présence
 * et la validité d'un jeton JWT dans l'en-tête Authorization.
 */
@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Récupération de l'en-tête Authorization
        String authHeader = request.getHeader("Authorization");

        // 2. Vérification si l'en-tête contient un Bearer Token
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7); // On retire "Bearer " pour avoir juste le jeton

            // 3. Validation du jeton
            if (jwtUtils.validateToken(token)) {
                String email = jwtUtils.getEmailFromToken(token);

                // 4. Création de l'objet d'authentification pour Spring Security
                // On passe l'email, pas de mot de passe (null), et une liste d'autorités vide pour l'instant
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(email, null, new ArrayList<>());

                // 5. Enregistrement de l'utilisateur dans le contexte de sécurité
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // 6. Passage au filtre suivant (ou au contrôleur)
        filterChain.doFilter(request, response);
    }
}
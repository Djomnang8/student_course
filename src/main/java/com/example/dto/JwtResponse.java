package com.example.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Objet envoyé au client après une connexion réussie.
 */
@Data @AllArgsConstructor
public class JwtResponse {
    private String token;
    private String email;
}
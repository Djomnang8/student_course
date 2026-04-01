package com.example.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Objet envoyé en réponse au client.
 * Ne contient pas le mot de passe pour des raisons de sécurité.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EtudiantReponseDto {
    private Long id;
    private String nom;
    private String email;
    private String nomFiliere; // On renvoie le nom plutôt que l'objet complet
}
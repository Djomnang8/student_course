package com.example.dto;
import lombok.Data;

/**
 * Objet reçu lors de la création ou mise à jour d'un étudiant.
 */
@Data
public class EtudiantRequestDto {
    private String nom;
    private String email;
    private String motdepasse;
    private Long filiereId; // ID pour lier l'étudiant à une filière existante
}
package com.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * Entité représentant une filière d'étude.
 */
@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFiliere;

    private String name;

    /**
     * Une filière contient plusieurs étudiants.
     * 'mappedBy' indique que c'est le champ 'filiere' dans l'entité Etudiant qui gère la relation.
     */
    @OneToMany(mappedBy = "filiere")
    private List<Etudiant> etudiants;
}
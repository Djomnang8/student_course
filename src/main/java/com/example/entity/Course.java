package com.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

/**
 * Entité représentant un Cours (UV/Matière) dans le système.
 */
@Entity
@Data @NoArgsConstructor @AllArgsConstructor
@Table(name = "course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nom du cours (ex: "Développement Web", "Génie Logiciel"). */
    @Column(name = "course_name")
    private String courseName;

    /** * Relation bidirectionnelle Many-to-Many avec l'entité Etudiant.
     * 'mappedBy = "courses"' indique que l'entité Etudiant est le propriétaire de la relation
     * et définit la table de jointure.
     */
    @ManyToMany(mappedBy = "courses")
    private Set<Etudiant> etudiants;
}
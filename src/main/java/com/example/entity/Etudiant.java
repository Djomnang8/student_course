package com.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

/**
 * Entité représentant un Étudiant dans le système.
 * Les annotations @Getter et @Setter garantissent la génération des méthodes getId, getNom, etc.
 */
@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "etudiant")
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(unique = true, nullable = false)
    private String email;

    /** Stockage en texte clair (non haché) */
    private String motdepasse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_filiere")
    private Filiere filiere;

    @ManyToMany
    @JoinTable(
            name = "student_course",
            joinColumns = @JoinColumn(name = "sid"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses;
}
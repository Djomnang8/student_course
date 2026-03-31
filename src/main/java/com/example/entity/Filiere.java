package com.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Filiere {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFiliere;
    private String name;

    @OneToMany(mappedBy = "filiere")
    private List<Etudiant> etudiants;
}
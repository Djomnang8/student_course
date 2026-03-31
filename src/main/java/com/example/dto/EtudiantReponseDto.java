package com.example.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class EtudiantReponseDto {
    private Long id;
    private String nom;
    private String email;
    private String nomFiliere;
}
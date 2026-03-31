package com.example.dto;
import lombok.Data;

@Data
public class EtudiantRequestDto {
    private String nom;
    private String email;
    private String motdepasse;
    private Long filiereId;
}
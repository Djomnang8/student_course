package com.example.service;

import com.example.dto.EtudiantReponseDto;
import com.example.dto.EtudiantRequestDto;
import java.util.List;

/**
 * Interface définissant les opérations métier pour la gestion des étudiants.
 */
public interface EtudiantService {
    List<EtudiantReponseDto> getAllEtudiants();
    EtudiantReponseDto getEtudiantById(Long id);
    EtudiantReponseDto createEtudiant(EtudiantRequestDto dto);
    EtudiantReponseDto updateEtudiant(Long id, EtudiantRequestDto dto);
    void deleteEtudiant(Long id);
}
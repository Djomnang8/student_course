package com.example.service;

import com.example.dto.EtudiantReponseDto;
import com.example.dto.EtudiantRequestDto;
import java.util.List;

public interface EtudiantService {
    List<EtudiantReponseDto> getAllEtudiants();
    EtudiantReponseDto getEtudiantById(Long id);
    EtudiantReponseDto createEtudiant(EtudiantRequestDto dto);
    EtudiantReponseDto updateEtudiant(Long id, EtudiantRequestDto dto);
    void deleteEtudiant(Long id);
}
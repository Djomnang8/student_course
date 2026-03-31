package com.example.service;

import com.example.dto.EtudiantReponseDto;
import com.example.dto.EtudiantRequestDto;
import com.example.entity.Etudiant;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EtudiantServiceImpl implements EtudiantService {

    @Autowired private EtudiantRepository etudiantRepository;

    private EtudiantReponseDto mapToResponse(Etudiant etudiant) {
        return new EtudiantReponseDto(
                etudiant.getId(),
                etudiant.getNom(),
                etudiant.getEmail(),
                etudiant.getFiliere() != null ? etudiant.getFiliere().getName() : "Aucune"
        );
    }

    @Override
    public List<EtudiantReponseDto> getAllEtudiants() {
        return etudiantRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EtudiantReponseDto getEtudiantById(Long id) {
        Etudiant etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant non trouvé"));
        return mapToResponse(etudiant);
    }

    @Override
    public EtudiantReponseDto createEtudiant(EtudiantRequestDto dto) {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom(dto.getNom());
        etudiant.setEmail(dto.getEmail());
        etudiant.setMotdepasse(dto.getMotdepasse());
        return mapToResponse(etudiantRepository.save(etudiant));
    }

    @Override
    public EtudiantReponseDto updateEtudiant(Long id, EtudiantRequestDto dto) {
        Etudiant etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant non trouvé"));
        etudiant.setNom(dto.getNom());
        etudiant.setEmail(dto.getEmail());
        return mapToResponse(etudiantRepository.save(etudiant));
    }

    @Override
    public void deleteEtudiant(Long id) {
        etudiantRepository.deleteById(id);
    }
}
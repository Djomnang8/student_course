package com.example.controller;

import com.example.dto.EtudiantReponseDto;
import com.example.dto.EtudiantRequestDto;
import com.example.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Point d'entrée de l'API pour les étudiants.
 * URL de base : /api/etudiants
 */
@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    /**
     * Récupère la liste de tous les étudiants.
     */
    @GetMapping
    public List<EtudiantReponseDto> getAll() {
        return etudiantService.getAllEtudiants();
    }

    /**
     * Récupère un étudiant par son ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EtudiantReponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(etudiantService.getEtudiantById(id));
    }

    /**
     * Crée un nouvel étudiant.
     */
    @PostMapping
    public ResponseEntity<EtudiantReponseDto> create(@RequestBody EtudiantRequestDto dto) {
        EtudiantReponseDto created = etudiantService.createEtudiant(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    /**
     * Supprime un étudiant.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
        return ResponseEntity.ok("Étudiant supprimé avec succès");
    }
}
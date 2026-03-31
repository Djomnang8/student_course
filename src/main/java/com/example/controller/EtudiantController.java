package com.example.controller;

import com.example.dto.EtudiantReponseDto;
import com.example.dto.EtudiantRequestDto;
import com.example.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping
    public List<EtudiantReponseDto> getAll() {
        return etudiantService.getAllEtudiants();
    }

    @PostMapping
    public ResponseEntity<EtudiantReponseDto> create(@RequestBody EtudiantRequestDto dto) {
        return ResponseEntity.ok(etudiantService.createEtudiant(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
        return ResponseEntity.ok("Étudiant supprimé avec succès");
    }
}
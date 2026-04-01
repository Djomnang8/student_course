package com.example.controller;

import com.example.dto.JwtResponse;
import com.example.dto.LoginRequest;
import com.example.entity.Etudiant;
import com.example.repository.EtudiantRepository;
import com.example.auth.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired private EtudiantRepository etudiantRepository;
    @Autowired private JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        // Recherche via getEmail() de LoginRequest
        Etudiant etudiant = etudiantRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Comparaison directe en texte clair (non haché)
        if (loginRequest.getPassword().equals(etudiant.getMotdepasse())) {
            String token = jwtUtils.generateToken(etudiant.getEmail());
            return ResponseEntity.ok(new JwtResponse(token, etudiant.getEmail()));
        }

        return ResponseEntity.status(401).body("Identifiants incorrects");
    }
}
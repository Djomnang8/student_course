package com.example.repository;

import com.example.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Interface Repository pour l'entité Etudiant.
 * Hérite de JpaRepository pour bénéficier des méthodes CRUD standards (save, findAll, delete, etc.).
 */
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    /**
     * Recherche un étudiant par son adresse email.
     * @param email L'email à rechercher.
     * @return Un Optional contenant l'étudiant s'il existe, sinon vide.
     */
    Optional<Etudiant> findByEmail(String email);
}
package com.example.test;

import com.example.dto.EtudiantReponseDto;
import com.example.dto.EtudiantRequestDto;
import com.example.entity.Etudiant;
import com.example.entity.Filiere;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.EtudiantRepository;
import com.example.service.EtudiantServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitaires pour EtudiantServiceImpl utilisant Mockito pour simuler le Repository.
 */
@ExtendWith(MockitoExtension.class)
public class EtudiantServiceTest {

    @Mock
    private EtudiantRepository etudiantRepository;

    @InjectMocks
    private EtudiantServiceImpl etudiantService;

    private Etudiant etudiant;
    private EtudiantRequestDto requestDto;

    @BeforeEach
    void setUp() {
        // Initialisation d'un objet de test
        etudiant = new Etudiant();
        etudiant.setId(1L);
        etudiant.setNom("Joyce");
        etudiant.setEmail("joyce@example.com");

        Filiere f = new Filiere();
        f.setName("Génie Logiciel");
        etudiant.setFiliere(f);

        requestDto = new EtudiantRequestDto();
        requestDto.setNom("Joyce");
        requestDto.setEmail("joyce@example.com");
        requestDto.setMotdepasse("password123");
    }

    // ==========================================
    // TESTS QUI VONT RÉUSSIR (JUSTES)
    // ==========================================

    @Test
    void testGetEtudiantById_Success() {
        // Simulation du comportement du repository
        when(etudiantRepository.findById(1L)).thenReturn(Optional.of(etudiant));

        // Appel de la méthode
        EtudiantReponseDto result = etudiantService.getEtudiantById(1L);

        // Vérifications
        assertNotNull(result);
        assertEquals("Joyce", result.getNom());
        assertEquals("Génie Logiciel", result.getNomFiliere());
        verify(etudiantRepository).findById(1L);
    }

    @Test
    void testGetEtudiantById_NotFound_ThrowsException() {
        // Simulation d'une absence en base
        when(etudiantRepository.findById(99L)).thenReturn(Optional.empty());

        // Vérifie que l'exception personnalisée est bien lancée
        assertThrows(ResourceNotFoundException.class, () -> {
            etudiantService.getEtudiantById(99L);
        });
    }

    @Test
    void testCreateEtudiant_Success() {
        when(etudiantRepository.save(any(Etudiant.class))).thenReturn(etudiant);

        EtudiantReponseDto result = etudiantService.createEtudiant(requestDto);

        assertNotNull(result);
        assertEquals("joyce@example.com", result.getEmail());
        verify(etudiantRepository).save(any(Etudiant.class));
    }

    // ==========================================
    // TESTS QUI VONT ÉCHOUER (FAUX)
    // ==========================================

    @Test
    void testGetEtudiantById_WrongName_ShouldFail() {
        when(etudiantRepository.findById(1L)).thenReturn(Optional.of(etudiant));

        EtudiantReponseDto result = etudiantService.getEtudiantById(1L);

        // Ce test va échouer car le nom attendu est "Alice" mais l'objet contient "Joyce"
        assertEquals("Alice", result.getNom(), "Le nom ne correspond pas !");
    }

    @Test
    void testDeleteEtudiant_ShouldFailIfVerifyIncorrect() {
        // Ce test échouera si la méthode deleteById n'est pas appelée exactement 2 fois
        // Or, le service ne l'appelle qu'une seule fois
        etudiantService.deleteEtudiant(1L);

        verify(etudiantRepository, times(2)).deleteById(1L);
    }

    @Test
    void testMapToResponse_LogicError_ShouldFail() {
        when(etudiantRepository.findById(1L)).thenReturn(Optional.of(etudiant));

        EtudiantReponseDto result = etudiantService.getEtudiantById(1L);

        // Ce test échouera car l'ID attendu est 500 alors que l'entité a l'ID 1
        assertEquals(500L, result.getId());
    }
}
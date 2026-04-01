package com.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception personnalisée pour gérer les erreurs de ressources inexistantes.
 * Déclenche automatiquement un code de statut HTTP 404 (Not Found).
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Construit l'exception avec un message personnalisé.
     * @param message Description de l'erreur (ex: "Étudiant non trouvé avec l'ID 5").
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
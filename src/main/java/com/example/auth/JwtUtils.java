package com.example.auth;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Composant utilitaire pour la gestion des JSON Web Tokens (JWT).
 * Cette classe utilise la version 0.12.x de JJWT pour générer,
 * extraire et valider les jetons de sécurité.
 */
@Component
public class JwtUtils {

    // Génération d'une clé sécurisée conforme aux standards actuels
    private final SecretKey key = Jwts.SIG.HS256.key().build();

    // Durée de validité : 24 heures (en millisecondes)
    private final long jwtExpirationMs = 86400000;

    /**
     * Génère un jeton JWT signé pour un utilisateur donné.
     * * @param email L'identifiant (subject) de l'utilisateur.
     * @return Une chaîne de caractères représentant le jeton JWT.
     */
    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email) // Remplaçant de setSubject()
                .issuedAt(new Date()) // Remplaçant de setIssuedAt()
                .expiration(new Date((new Date()).getTime() + jwtExpirationMs))
                .signWith(key) // Utilise la clé secrète générée
                .compact();
    }

    /**
     * Extrait l'email (subject) contenu dans un jeton JWT.
     * * @param token Le jeton fourni par le client dans l'en-tête Authorization.
     * @return L'email de l'utilisateur si le jeton est valide.
     */
    public String getEmailFromToken(String token) {
        return Jwts.parser()
                .verifyWith(key) // Remplaçant de parserBuilder() et setSigningKey()
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    /**
     * Valide l'intégrité et la date d'expiration d'un jeton JWT.
     * * @param token Le jeton à vérifier.
     * @return true si le jeton est authentique et valide, false sinon.
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            // Loggez l'erreur ici si nécessaire (ex: SignatureException, ExpiredJwtException)
            return false;
        }
    }
}
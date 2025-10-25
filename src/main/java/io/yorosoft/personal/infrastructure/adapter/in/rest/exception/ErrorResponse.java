package io.yorosoft.personal.infrastructure.adapter.in.rest.exception;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * DTO Response pour les erreurs
 * Utilise un Record pour la concision et l'immutabilité
 */
public record ErrorResponse(
    LocalDateTime timestamp,
    int status,
    String error,
    String message,
    String path,
    Map<String, String> validationErrors
) {
    // Constructeur secondaire pour les erreurs sans validation
    public ErrorResponse(LocalDateTime timestamp, int status, String error, String message, String path) {
        this(timestamp, status, error, message, path, null);
    }
}

package io.yorosoft.personal.domain.exception;

/**
 * Exception métier : ressource non trouvée
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
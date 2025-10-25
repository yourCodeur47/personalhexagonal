package io.yorosoft.personal.domain.exception;

/**
 * Exception métier : ressource dupliquée
 */
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}

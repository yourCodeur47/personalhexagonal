package io.yorosoft.personal.infrastructure.adapter.in.rest.dto;

import io.yorosoft.personal.domain.model.AuditAction;

import java.time.LocalDateTime;

/**
 * DTO Response pour retourner un log d'audit
 * Utilise un Record pour la concision et l'immutabilité
 */
public record AuditLogResponseDTO(
    Long id,
    AuditAction action,
    String entityType,
    Long entityId,
    String methodName,
    String parameters,
    String result,
    String errorMessage,
    LocalDateTime timestamp,
    Long executionTime,
    Boolean success,
    String ipAddress,
    String userAgent
) {
}

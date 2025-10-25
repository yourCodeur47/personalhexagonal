package io.yorosoft.personal.domain.port.in;

import io.yorosoft.personal.domain.model.AuditAction;
import io.yorosoft.personal.domain.model.AuditLog;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Port d'entrée : Récupérer les logs d'audit
 * Use cases de lecture des audits
 */
public interface GetAuditLogUseCase {
    AuditLog getAuditLogById(Long id);
    List<AuditLog> getAllAuditLogs();
    List<AuditLog> getRecentAuditLogs(int limit);
    List<AuditLog> getAuditLogsByEntity(String entityType, Long entityId);
    List<AuditLog> getAuditLogsByAction(AuditAction action);
    List<AuditLog> getAuditLogsByEntityType(String entityType);
    List<AuditLog> getAuditLogsByDateRange(LocalDateTime start, LocalDateTime end);
    List<AuditLog> getFailedAuditLogs();
    long countAuditLogs();
}

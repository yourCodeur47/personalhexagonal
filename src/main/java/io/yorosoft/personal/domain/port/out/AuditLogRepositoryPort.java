package io.yorosoft.personal.domain.port.out;

import io.yorosoft.personal.domain.model.AuditAction;
import io.yorosoft.personal.domain.model.AuditLog;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Port de sortie : Accès aux données AuditLog
 * Interface que l'infrastructure devra implémenter
 */
public interface AuditLogRepositoryPort {
    AuditLog save(AuditLog auditLog);
    Optional<AuditLog> findById(Long id);
    List<AuditLog> findAll();
    List<AuditLog> findTop100ByOrderByTimestampDesc();
    List<AuditLog> findByEntityTypeAndEntityId(String entityType, Long entityId);
    List<AuditLog> findByAction(AuditAction action);
    List<AuditLog> findByEntityType(String entityType);
    List<AuditLog> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
    List<AuditLog> findBySuccessFalse();
    long count();
}

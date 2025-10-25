package io.yorosoft.personal.domain.port.in;

import io.yorosoft.personal.domain.model.AuditLog;

/**
 * Port d'entrée : Créer un log d'audit
 * Use case de création d'audit
 */
public interface CreateAuditLogUseCase {
    AuditLog createAuditLog(AuditLog auditLog);
}

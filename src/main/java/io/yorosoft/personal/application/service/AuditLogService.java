package io.yorosoft.personal.application.service;

import io.yorosoft.personal.domain.exception.ResourceNotFoundException;
import io.yorosoft.personal.domain.model.AuditAction;
import io.yorosoft.personal.domain.model.AuditLog;
import io.yorosoft.personal.domain.port.in.CreateAuditLogUseCase;
import io.yorosoft.personal.domain.port.in.GetAuditLogUseCase;
import io.yorosoft.personal.domain.port.out.AuditLogRepositoryPort;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service applicatif : Implémentation des use cases AuditLog
 * Orchestre la logique métier des audits
 */
public class AuditLogService implements CreateAuditLogUseCase, GetAuditLogUseCase {

    private final AuditLogRepositoryPort auditLogRepository;

    public AuditLogService(AuditLogRepositoryPort auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    public AuditLog createAuditLog(AuditLog auditLog) {
        if (auditLog.getTimestamp() == null) {
            auditLog.setTimestamp(LocalDateTime.now());
        }
        return auditLogRepository.save(auditLog);
    }

    @Override
    public AuditLog getAuditLogById(Long id) {
        return auditLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Log d'audit non trouvé avec l'ID : " + id));
    }

    @Override
    public List<AuditLog> getAllAuditLogs() {
        return auditLogRepository.findAll();
    }

    @Override
    public List<AuditLog> getRecentAuditLogs(int limit) {
        return auditLogRepository.findTop100ByOrderByTimestampDesc();
    }

    @Override
    public List<AuditLog> getAuditLogsByEntity(String entityType, Long entityId) {
        return auditLogRepository.findByEntityTypeAndEntityId(entityType, entityId);
    }

    @Override
    public List<AuditLog> getAuditLogsByAction(AuditAction action) {
        return auditLogRepository.findByAction(action);
    }

    @Override
    public List<AuditLog> getAuditLogsByEntityType(String entityType) {
        return auditLogRepository.findByEntityType(entityType);
    }

    @Override
    public List<AuditLog> getAuditLogsByDateRange(LocalDateTime start, LocalDateTime end) {
        return auditLogRepository.findByTimestampBetween(start, end);
    }

    @Override
    public List<AuditLog> getFailedAuditLogs() {
        return auditLogRepository.findBySuccessFalse();
    }

    @Override
    public long countAuditLogs() {
        return auditLogRepository.count();
    }
}

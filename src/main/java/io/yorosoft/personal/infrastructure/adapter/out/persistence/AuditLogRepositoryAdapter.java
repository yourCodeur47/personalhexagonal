package io.yorosoft.personal.infrastructure.adapter.out.persistence;

import io.yorosoft.personal.domain.model.AuditAction;
import io.yorosoft.personal.domain.model.AuditLog;
import io.yorosoft.personal.domain.port.out.AuditLogRepositoryPort;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter de persistence : Implémentation du port AuditLogRepositoryPort
 * Fait le pont entre le domaine et Spring Data JPA
 */
@Component
public class AuditLogRepositoryAdapter implements AuditLogRepositoryPort {

    private final SpringDataAuditLogRepository repository;

    public AuditLogRepositoryAdapter(SpringDataAuditLogRepository repository) {
        this.repository = repository;
    }

    @Override
    public AuditLog save(AuditLog auditLog) {
        AuditLogJpaEntity entity = AuditLogMapper.toEntity(auditLog);
        AuditLogJpaEntity savedEntity = repository.save(entity);
        return AuditLogMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<AuditLog> findById(Long id) {
        return repository.findById(id)
                .map(AuditLogMapper::toDomain);
    }

    @Override
    public List<AuditLog> findAll() {
        return repository.findAll().stream()
                .map(AuditLogMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<AuditLog> findTop100ByOrderByTimestampDesc() {
        return repository.findTop100ByOrderByTimestampDesc().stream()
                .map(AuditLogMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<AuditLog> findByEntityTypeAndEntityId(String entityType, Long entityId) {
        return repository.findByEntityTypeAndEntityId(entityType, entityId).stream()
                .map(AuditLogMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<AuditLog> findByAction(AuditAction action) {
        return repository.findByAction(action).stream()
                .map(AuditLogMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<AuditLog> findByEntityType(String entityType) {
        return repository.findByEntityType(entityType).stream()
                .map(AuditLogMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<AuditLog> findByTimestampBetween(LocalDateTime start, LocalDateTime end) {
        return repository.findByTimestampBetween(start, end).stream()
                .map(AuditLogMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<AuditLog> findBySuccessFalse() {
        return repository.findBySuccessFalse().stream()
                .map(AuditLogMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public long count() {
        return repository.count();
    }
}

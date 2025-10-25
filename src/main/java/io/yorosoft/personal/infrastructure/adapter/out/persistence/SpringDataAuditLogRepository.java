package io.yorosoft.personal.infrastructure.adapter.out.persistence;

import io.yorosoft.personal.domain.model.AuditAction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository Spring Data JPA pour AuditLogJpaEntity
 */
public interface SpringDataAuditLogRepository extends JpaRepository<AuditLogJpaEntity, Long> {

    List<AuditLogJpaEntity> findTop100ByOrderByTimestampDesc();
    List<AuditLogJpaEntity> findByEntityTypeAndEntityId(String entityType, Long entityId);
    List<AuditLogJpaEntity> findByAction(AuditAction action);
    List<AuditLogJpaEntity> findByEntityType(String entityType);
    List<AuditLogJpaEntity> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
    List<AuditLogJpaEntity> findBySuccessFalse();
}

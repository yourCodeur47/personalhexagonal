package io.yorosoft.personal.infrastructure.adapter.out.persistence;

import io.yorosoft.personal.domain.model.AuditLog;

/**
 * Mapper entre AuditLog (domaine) et AuditLogJpaEntity (infrastructure)
 */
public class AuditLogMapper {

    public static AuditLog toDomain(AuditLogJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return new AuditLog(
                entity.getId(),
                entity.getAction(),
                entity.getEntityType(),
                entity.getEntityId(),
                entity.getMethodName(),
                entity.getParameters(),
                entity.getResult(),
                entity.getErrorMessage(),
                entity.getTimestamp(),
                entity.getExecutionTime(),
                entity.getSuccess(),
                entity.getIpAddress(),
                entity.getUserAgent()
        );
    }

    public static AuditLogJpaEntity toEntity(AuditLog domain) {
        if (domain == null) {
            return null;
        }

        return new AuditLogJpaEntity(
                domain.getId(),
                domain.getAction(),
                domain.getEntityType(),
                domain.getEntityId(),
                domain.getMethodName(),
                domain.getParameters(),
                domain.getResult(),
                domain.getErrorMessage(),
                domain.getTimestamp(),
                domain.getExecutionTime(),
                domain.getSuccess(),
                domain.getIpAddress(),
                domain.getUserAgent()
        );
    }
}

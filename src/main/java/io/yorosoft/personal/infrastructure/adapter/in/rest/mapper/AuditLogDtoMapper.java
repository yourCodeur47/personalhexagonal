package io.yorosoft.personal.infrastructure.adapter.in.rest.mapper;

import io.yorosoft.personal.domain.model.AuditLog;
import io.yorosoft.personal.infrastructure.adapter.in.rest.dto.AuditLogResponseDTO;

/**
 * Mapper entre AuditLog (domaine) et DTOs REST
 */
public class AuditLogDtoMapper {

    public static AuditLogResponseDTO toResponseDTO(AuditLog auditLog) {
        if (auditLog == null) {
            return null;
        }

        return new AuditLogResponseDTO(
                auditLog.getId(),
                auditLog.getAction(),
                auditLog.getEntityType(),
                auditLog.getEntityId(),
                auditLog.getMethodName(),
                auditLog.getParameters(),
                auditLog.getResult(),
                auditLog.getErrorMessage(),
                auditLog.getTimestamp(),
                auditLog.getExecutionTime(),
                auditLog.getSuccess(),
                auditLog.getIpAddress(),
                auditLog.getUserAgent()
        );
    }
}

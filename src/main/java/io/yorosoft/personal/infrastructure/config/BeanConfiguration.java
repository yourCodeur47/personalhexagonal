package io.yorosoft.personal.infrastructure.config;

import io.yorosoft.personal.application.service.AuditLogService;
import io.yorosoft.personal.application.service.EmployeeService;
import io.yorosoft.personal.domain.port.in.CreateAuditLogUseCase;
import io.yorosoft.personal.domain.port.in.GetAuditLogUseCase;
import io.yorosoft.personal.domain.port.out.AuditLogRepositoryPort;
import io.yorosoft.personal.domain.port.out.EmployeeRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration Spring pour l'injection de dépendances
 * Connecte les ports et adapters (cœur de l'architecture hexagonale)
 */
@Configuration
public class BeanConfiguration {

    /**
     * Bean pour le service Employee
     * Implémente tous les use cases Employee
     */
    @Bean
    public EmployeeService employeeService(EmployeeRepositoryPort employeeRepositoryPort) {
        return new EmployeeService(employeeRepositoryPort);
    }

    /**
     * Bean pour le service AuditLog
     * Implémente tous les use cases AuditLog
     */
    @Bean
    public AuditLogService auditLogService(AuditLogRepositoryPort auditLogRepositoryPort) {
        return new AuditLogService(auditLogRepositoryPort);
    }

    /**
     * Expose CreateAuditLogUseCase pour l'aspect d'audit
     */
    @Bean
    public CreateAuditLogUseCase createAuditLogUseCase(AuditLogRepositoryPort auditLogRepositoryPort) {
        return new AuditLogService(auditLogRepositoryPort);
    }

    /**
     * Expose GetAuditLogUseCase pour le contrôleur
     */
    @Bean
    public GetAuditLogUseCase getAuditLogUseCase(AuditLogRepositoryPort auditLogRepositoryPort) {
        return new AuditLogService(auditLogRepositoryPort);
    }
}

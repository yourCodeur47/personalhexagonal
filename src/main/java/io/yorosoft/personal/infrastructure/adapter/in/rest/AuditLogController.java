package io.yorosoft.personal.infrastructure.adapter.in.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.yorosoft.personal.domain.model.AuditAction;
import io.yorosoft.personal.domain.model.AuditLog;
import io.yorosoft.personal.domain.port.in.GetAuditLogUseCase;
import io.yorosoft.personal.infrastructure.adapter.in.rest.dto.AuditLogResponseDTO;
import io.yorosoft.personal.infrastructure.adapter.in.rest.mapper.AuditLogDtoMapper;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Contrôleur REST pour les opérations AuditLog
 * Adapter d'entrée REST
 */
@RestController
@RequestMapping("/api/audit-logs")
@Tag(name = "Audit Logs", description = "API de consultation des logs d'audit")
public class AuditLogController {

    private final GetAuditLogUseCase getAuditLogUseCase;

    public AuditLogController(GetAuditLogUseCase getAuditLogUseCase) {
        this.getAuditLogUseCase = getAuditLogUseCase;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un log d'audit par ID")
    public ResponseEntity<AuditLogResponseDTO> getAuditLogById(@PathVariable Long id) {
        AuditLog auditLog = getAuditLogUseCase.getAuditLogById(id);
        return ResponseEntity.ok(AuditLogDtoMapper.toResponseDTO(auditLog));
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les logs d'audit")
    public ResponseEntity<List<AuditLogResponseDTO>> getAllAuditLogs() {
        List<AuditLog> auditLogs = getAuditLogUseCase.getAllAuditLogs();
        List<AuditLogResponseDTO> response = auditLogs.stream()
                .map(AuditLogDtoMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/recent")
    @Operation(summary = "Récupérer les 100 derniers logs d'audit")
    public ResponseEntity<List<AuditLogResponseDTO>> getRecentAuditLogs() {
        List<AuditLog> auditLogs = getAuditLogUseCase.getRecentAuditLogs(100);
        List<AuditLogResponseDTO> response = auditLogs.stream()
                .map(AuditLogDtoMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/entity/{type}/{id}")
    @Operation(summary = "Récupérer les logs d'une entité spécifique")
    public ResponseEntity<List<AuditLogResponseDTO>> getAuditLogsByEntity(
            @PathVariable String type,
            @PathVariable Long id) {
        List<AuditLog> auditLogs = getAuditLogUseCase.getAuditLogsByEntity(type, id);
        List<AuditLogResponseDTO> response = auditLogs.stream()
                .map(AuditLogDtoMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/action/{action}")
    @Operation(summary = "Récupérer les logs par type d'action")
    public ResponseEntity<List<AuditLogResponseDTO>> getAuditLogsByAction(@PathVariable AuditAction action) {
        List<AuditLog> auditLogs = getAuditLogUseCase.getAuditLogsByAction(action);
        List<AuditLogResponseDTO> response = auditLogs.stream()
                .map(AuditLogDtoMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/entity-type/{type}")
    @Operation(summary = "Récupérer les logs par type d'entité")
    public ResponseEntity<List<AuditLogResponseDTO>> getAuditLogsByEntityType(@PathVariable String type) {
        List<AuditLog> auditLogs = getAuditLogUseCase.getAuditLogsByEntityType(type);
        List<AuditLogResponseDTO> response = auditLogs.stream()
                .map(AuditLogDtoMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/date-range")
    @Operation(summary = "Récupérer les logs dans une plage de dates")
    public ResponseEntity<List<AuditLogResponseDTO>> getAuditLogsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        List<AuditLog> auditLogs = getAuditLogUseCase.getAuditLogsByDateRange(start, end);
        List<AuditLogResponseDTO> response = auditLogs.stream()
                .map(AuditLogDtoMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/failed")
    @Operation(summary = "Récupérer les logs des opérations échouées")
    public ResponseEntity<List<AuditLogResponseDTO>> getFailedAuditLogs() {
        List<AuditLog> auditLogs = getAuditLogUseCase.getFailedAuditLogs();
        List<AuditLogResponseDTO> response = auditLogs.stream()
                .map(AuditLogDtoMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/count")
    @Operation(summary = "Compter le nombre total de logs")
    public ResponseEntity<Long> countAuditLogs() {
        long count = getAuditLogUseCase.countAuditLogs();
        return ResponseEntity.ok(count);
    }
}

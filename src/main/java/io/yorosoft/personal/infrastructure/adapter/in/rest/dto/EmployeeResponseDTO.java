package io.yorosoft.personal.infrastructure.adapter.in.rest.dto;

import io.yorosoft.personal.domain.model.EmployeeStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO Response pour retourner un employé
 * Utilise un Record pour la concision et l'immutabilité
 */
public record EmployeeResponseDTO(
    Long id,
    String firstName,
    String lastName,
    String email,
    String phone,
    String position,
    String department,
    Double salary,
    LocalDate hireDate,
    String address,
    EmployeeStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}

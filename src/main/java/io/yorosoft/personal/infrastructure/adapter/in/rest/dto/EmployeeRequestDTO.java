package io.yorosoft.personal.infrastructure.adapter.in.rest.dto;

import io.yorosoft.personal.domain.model.EmployeeStatus;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

/**
 * DTO Request pour créer/modifier un employé
 * Utilise un Record pour la concision et l'immutabilité
 */
public record EmployeeRequestDTO(
    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 100, message = "Le prénom ne peut pas dépasser 100 caractères")
    String firstName,

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 100, message = "Le nom ne peut pas dépasser 100 caractères")
    String lastName,

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    String email,

    @Size(max = 20, message = "Le téléphone ne peut pas dépasser 20 caractères")
    String phone,

    @NotBlank(message = "Le poste est obligatoire")
    @Size(max = 100, message = "Le poste ne peut pas dépasser 100 caractères")
    String position,

    @Size(max = 100, message = "Le département ne peut pas dépasser 100 caractères")
    String department,

    @NotNull(message = "Le salaire est obligatoire")
    @Positive(message = "Le salaire doit être positif")
    Double salary,

    @NotNull(message = "La date d'embauche est obligatoire")
    @PastOrPresent(message = "La date d'embauche ne peut pas être dans le futur")
    LocalDate hireDate,

    @Size(max = 500, message = "L'adresse ne peut pas dépasser 500 caractères")
    String address,

    EmployeeStatus status
) {
}

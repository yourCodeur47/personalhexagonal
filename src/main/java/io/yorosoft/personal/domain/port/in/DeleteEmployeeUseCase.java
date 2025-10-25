package io.yorosoft.personal.domain.port.in;

/**
 * Port d'entrée : Supprimer un employé
 * Use case de suppression
 */
public interface DeleteEmployeeUseCase {
    void deleteEmployee(Long id);
}

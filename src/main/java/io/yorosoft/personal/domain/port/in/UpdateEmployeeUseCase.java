package io.yorosoft.personal.domain.port.in;

import io.yorosoft.personal.domain.model.Employee;
import io.yorosoft.personal.domain.model.EmployeeStatus;

/**
 * Port d'entrée : Mettre à jour un employé
 * Use cases de mise à jour
 */
public interface UpdateEmployeeUseCase {
    Employee updateEmployee(Long id, Employee employee);
    Employee updateEmployeeStatus(Long id, EmployeeStatus status);
}

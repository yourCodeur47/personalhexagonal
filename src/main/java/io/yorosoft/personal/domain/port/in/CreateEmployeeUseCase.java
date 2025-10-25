package io.yorosoft.personal.domain.port.in;

import io.yorosoft.personal.domain.model.Employee;

/**
 * Port d'entrée : Créer un employé
 * Use case métier
 */
public interface CreateEmployeeUseCase {
    Employee createEmployee(Employee employee);
}

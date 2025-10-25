package io.yorosoft.personal.domain.port.in;

import io.yorosoft.personal.domain.model.Employee;
import io.yorosoft.personal.domain.model.EmployeeStatus;

import java.util.List;

/**
 * Port d'entrée : Récupérer des employés
 * Use cases de lecture
 */
public interface GetEmployeeUseCase {
    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployees();
    List<Employee> searchEmployees(String search, EmployeeStatus status, String department);
}

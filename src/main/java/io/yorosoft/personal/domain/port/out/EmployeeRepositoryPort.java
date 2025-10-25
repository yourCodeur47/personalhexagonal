package io.yorosoft.personal.domain.port.out;

import io.yorosoft.personal.domain.model.Employee;
import io.yorosoft.personal.domain.model.EmployeeStatus;

import java.util.List;
import java.util.Optional;

/**
 * Port de sortie : Accès aux données Employee
 * Interface que l'infrastructure devra implémenter
 */
public interface EmployeeRepositoryPort {
    Employee save(Employee employee);
    Optional<Employee> findById(Long id);
    List<Employee> findAll();
    List<Employee> searchEmployees(String search, EmployeeStatus status, String department);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
    void deleteById(Long id);
    long count();
}

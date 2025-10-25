package io.yorosoft.personal.application.service;

import io.yorosoft.personal.domain.exception.DuplicateResourceException;
import io.yorosoft.personal.domain.exception.ResourceNotFoundException;
import io.yorosoft.personal.domain.model.Employee;
import io.yorosoft.personal.domain.model.EmployeeStatus;
import io.yorosoft.personal.domain.port.in.CreateEmployeeUseCase;
import io.yorosoft.personal.domain.port.in.DeleteEmployeeUseCase;
import io.yorosoft.personal.domain.port.in.GetEmployeeUseCase;
import io.yorosoft.personal.domain.port.in.UpdateEmployeeUseCase;
import io.yorosoft.personal.domain.port.out.EmployeeRepositoryPort;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service applicatif : Implémentation des use cases Employee
 * Orchestre la logique métier
 */
public class EmployeeService implements CreateEmployeeUseCase, GetEmployeeUseCase,
                                         UpdateEmployeeUseCase, DeleteEmployeeUseCase {

    private final EmployeeRepositoryPort employeeRepository;

    public EmployeeService(EmployeeRepositoryPort employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        // Validation métier : vérifier que l'email n'existe pas déjà
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new DuplicateResourceException("Un employé avec l'email " + employee.getEmail() + " existe déjà");
        }

        // Initialiser les timestamps
        employee.setCreatedAt(LocalDateTime.now());
        employee.setUpdatedAt(LocalDateTime.now());

        // Définir le statut par défaut si non fourni
        if (employee.getStatus() == null) {
            employee.setStatus(EmployeeStatus.ACTIVE);
        }

        return employeeRepository.save(employee);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employé non trouvé avec l'ID : " + id));
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public List<Employee> searchEmployees(String search, EmployeeStatus status, String department) {
        return employeeRepository.searchEmployees(search, status, department);
    }

    @Override
    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        Employee existingEmployee = getEmployeeById(id);

        // Validation métier : vérifier que l'email n'est pas déjà utilisé par un autre employé
        if (!existingEmployee.getEmail().equals(updatedEmployee.getEmail()) &&
            employeeRepository.existsByEmail(updatedEmployee.getEmail())) {
            throw new DuplicateResourceException("Un employé avec l'email " + updatedEmployee.getEmail() + " existe déjà");
        }

        // Mettre à jour les champs
        existingEmployee.setFirstName(updatedEmployee.getFirstName());
        existingEmployee.setLastName(updatedEmployee.getLastName());
        existingEmployee.setEmail(updatedEmployee.getEmail());
        existingEmployee.setPhone(updatedEmployee.getPhone());
        existingEmployee.setPosition(updatedEmployee.getPosition());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        existingEmployee.setSalary(updatedEmployee.getSalary());
        existingEmployee.setHireDate(updatedEmployee.getHireDate());
        existingEmployee.setAddress(updatedEmployee.getAddress());
        existingEmployee.setStatus(updatedEmployee.getStatus());
        existingEmployee.setUpdatedAt(LocalDateTime.now());

        return employeeRepository.save(existingEmployee);
    }

    @Override
    public Employee updateEmployeeStatus(Long id, EmployeeStatus status) {
        Employee employee = getEmployeeById(id);
        employee.updateStatus(status);
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        if (!employeeRepository.findById(id).isPresent()) {
            throw new ResourceNotFoundException("Employé non trouvé avec l'ID : " + id);
        }
        employeeRepository.deleteById(id);
    }
}

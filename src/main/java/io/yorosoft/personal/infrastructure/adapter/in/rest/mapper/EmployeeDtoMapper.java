package io.yorosoft.personal.infrastructure.adapter.in.rest.mapper;

import io.yorosoft.personal.domain.model.Employee;
import io.yorosoft.personal.infrastructure.adapter.in.rest.dto.EmployeeRequestDTO;
import io.yorosoft.personal.infrastructure.adapter.in.rest.dto.EmployeeResponseDTO;

/**
 * Mapper entre Employee (domaine) et DTOs REST
 */
public class EmployeeDtoMapper {

    public static Employee toDomain(EmployeeRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        Employee employee = new Employee();
        // Avec les Records, les accesseurs sont simplement le nom du champ (pas de get)
        employee.setFirstName(dto.firstName());
        employee.setLastName(dto.lastName());
        employee.setEmail(dto.email());
        employee.setPhone(dto.phone());
        employee.setPosition(dto.position());
        employee.setDepartment(dto.department());
        employee.setSalary(dto.salary());
        employee.setHireDate(dto.hireDate());
        employee.setAddress(dto.address());
        employee.setStatus(dto.status());

        return employee;
    }

    public static EmployeeResponseDTO toResponseDTO(Employee employee) {
        if (employee == null) {
            return null;
        }

        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhone(),
                employee.getPosition(),
                employee.getDepartment(),
                employee.getSalary(),
                employee.getHireDate(),
                employee.getAddress(),
                employee.getStatus(),
                employee.getCreatedAt(),
                employee.getUpdatedAt()
        );
    }
}

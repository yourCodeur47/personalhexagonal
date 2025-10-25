package io.yorosoft.personal.infrastructure.adapter.out.persistence;

import io.yorosoft.personal.domain.model.Employee;

/**
 * Mapper entre Employee (domaine) et EmployeeJpaEntity (infrastructure)
 */
public class EmployeeMapper {

    public static Employee toDomain(EmployeeJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Employee(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getPhone(),
                entity.getPosition(),
                entity.getDepartment(),
                entity.getSalary(),
                entity.getHireDate(),
                entity.getAddress(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static EmployeeJpaEntity toEntity(Employee domain) {
        if (domain == null) {
            return null;
        }

        return new EmployeeJpaEntity(
                domain.getId(),
                domain.getFirstName(),
                domain.getLastName(),
                domain.getEmail(),
                domain.getPhone(),
                domain.getPosition(),
                domain.getDepartment(),
                domain.getSalary(),
                domain.getHireDate(),
                domain.getAddress(),
                domain.getStatus(),
                domain.getCreatedAt(),
                domain.getUpdatedAt()
        );
    }
}

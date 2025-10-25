package io.yorosoft.personal.infrastructure.adapter.out.persistence;

import io.yorosoft.personal.domain.model.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repository Spring Data JPA pour EmployeeJpaEntity
 */
public interface SpringDataEmployeeRepository extends JpaRepository<EmployeeJpaEntity, Long> {

    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);

    @Query("SELECT e FROM EmployeeJpaEntity e WHERE " +
           "(:search IS NULL OR LOWER(e.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :search, '%'))) AND " +
           "(:status IS NULL OR e.status = :status) AND " +
           "(:department IS NULL OR LOWER(e.department) = LOWER(:department))")
    List<EmployeeJpaEntity> searchEmployees(
            @Param("search") String search,
            @Param("status") EmployeeStatus status,
            @Param("department") String department
    );
}

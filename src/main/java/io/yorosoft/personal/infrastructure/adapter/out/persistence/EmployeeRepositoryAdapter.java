package io.yorosoft.personal.infrastructure.adapter.out.persistence;

import io.yorosoft.personal.domain.model.Employee;
import io.yorosoft.personal.domain.model.EmployeeStatus;
import io.yorosoft.personal.domain.port.out.EmployeeRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter de persistence : Implémentation du port EmployeeRepositoryPort
 * Fait le pont entre le domaine et Spring Data JPA
 */
@Component
public class EmployeeRepositoryAdapter implements EmployeeRepositoryPort {

    private final SpringDataEmployeeRepository repository;

    public EmployeeRepositoryAdapter(SpringDataEmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Employee save(Employee employee) {
        EmployeeJpaEntity entity = EmployeeMapper.toEntity(employee);
        EmployeeJpaEntity savedEntity = repository.save(entity);
        return EmployeeMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return repository.findById(id)
                .map(EmployeeMapper::toDomain);
    }

    @Override
    public List<Employee> findAll() {
        return repository.findAll().stream()
                .map(EmployeeMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Employee> searchEmployees(String search, EmployeeStatus status, String department) {
        return repository.searchEmployees(search, status, department).stream()
                .map(EmployeeMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public boolean existsByEmailAndIdNot(String email, Long id) {
        return repository.existsByEmailAndIdNot(email, id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public long count() {
        return repository.count();
    }
}

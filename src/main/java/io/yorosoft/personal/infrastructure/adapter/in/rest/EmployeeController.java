package io.yorosoft.personal.infrastructure.adapter.in.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.yorosoft.personal.domain.model.Employee;
import io.yorosoft.personal.domain.model.EmployeeStatus;
import io.yorosoft.personal.domain.port.in.CreateEmployeeUseCase;
import io.yorosoft.personal.domain.port.in.DeleteEmployeeUseCase;
import io.yorosoft.personal.domain.port.in.GetEmployeeUseCase;
import io.yorosoft.personal.domain.port.in.UpdateEmployeeUseCase;
import io.yorosoft.personal.infrastructure.adapter.in.rest.dto.EmployeeRequestDTO;
import io.yorosoft.personal.infrastructure.adapter.in.rest.dto.EmployeeResponseDTO;
import io.yorosoft.personal.infrastructure.adapter.in.rest.mapper.EmployeeDtoMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Contrôleur REST pour les opérations Employee
 * Adapter d'entrée REST
 */
@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employees", description = "API de gestion des employés")
public class EmployeeController {

    private final CreateEmployeeUseCase createEmployeeUseCase;
    private final GetEmployeeUseCase getEmployeeUseCase;
    private final UpdateEmployeeUseCase updateEmployeeUseCase;
    private final DeleteEmployeeUseCase deleteEmployeeUseCase;

    public EmployeeController(CreateEmployeeUseCase createEmployeeUseCase,
                              GetEmployeeUseCase getEmployeeUseCase,
                              UpdateEmployeeUseCase updateEmployeeUseCase,
                              DeleteEmployeeUseCase deleteEmployeeUseCase) {
        this.createEmployeeUseCase = createEmployeeUseCase;
        this.getEmployeeUseCase = getEmployeeUseCase;
        this.updateEmployeeUseCase = updateEmployeeUseCase;
        this.deleteEmployeeUseCase = deleteEmployeeUseCase;
    }

    @PostMapping
    @Operation(summary = "Créer un nouvel employé")
    public ResponseEntity<EmployeeResponseDTO> createEmployee(@Valid @RequestBody EmployeeRequestDTO request) {
        Employee employee = EmployeeDtoMapper.toDomain(request);
        Employee created = createEmployeeUseCase.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(EmployeeDtoMapper.toResponseDTO(created));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un employé par ID")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id) {
        Employee employee = getEmployeeUseCase.getEmployeeById(id);
        return ResponseEntity.ok(EmployeeDtoMapper.toResponseDTO(employee));
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les employés ou rechercher")
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) EmployeeStatus status,
            @RequestParam(required = false) String department) {

        List<Employee> employees;
        if (search != null || status != null || department != null) {
            employees = getEmployeeUseCase.searchEmployees(search, status, department);
        } else {
            employees = getEmployeeUseCase.getAllEmployees();
        }

        List<EmployeeResponseDTO> response = employees.stream()
                .map(EmployeeDtoMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un employé")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO request) {

        Employee employee = EmployeeDtoMapper.toDomain(request);
        Employee updated = updateEmployeeUseCase.updateEmployee(id, employee);
        return ResponseEntity.ok(EmployeeDtoMapper.toResponseDTO(updated));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Mettre à jour le statut d'un employé")
    public ResponseEntity<EmployeeResponseDTO> updateEmployeeStatus(
            @PathVariable Long id,
            @RequestParam EmployeeStatus status) {

        Employee updated = updateEmployeeUseCase.updateEmployeeStatus(id, status);
        return ResponseEntity.ok(EmployeeDtoMapper.toResponseDTO(updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un employé")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        deleteEmployeeUseCase.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}

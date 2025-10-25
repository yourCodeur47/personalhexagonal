# Diagramme de l'Architecture Hexagonale

## Vue Globale

```
┌───────────────────────────────────────────────────────────────────────────┐
│                                                                             │
│                          UTILISATEUR / CLIENT                               │
│                      (Navigateur, Postman, curl, etc.)                      │
│                                                                             │
└────────────────────────────────┬──────────────────────────────────────────┘
                                 │ HTTP Requests
                                 ↓
┌───────────────────────────────────────────────────────────────────────────┐
│                         INFRASTRUCTURE LAYER                                │
│                          (Adapters & Config)                                │
│                                                                             │
│  ┌─────────────────────────────────────────────────────────────────────┐  │
│  │                        ADAPTERS IN (REST)                            │  │
│  │                                                                      │  │
│  │  ┌───────────────────┐           ┌─────────────────────────────┐  │  │
│  │  │EmployeeController │           │ AuditLogController          │  │  │
│  │  │                   │           │                             │  │  │
│  │  │ @RestController   │           │ @RestController             │  │  │
│  │  │ /api/employees    │           │ /api/audit-logs             │  │  │
│  │  └─────────┬─────────┘           └──────────┬──────────────────┘  │  │
│  │            │                                 │                      │  │
│  │            │   ┌────────────────────────────┘                      │  │
│  │            │   │                                                    │  │
│  │            ↓   ↓                                                    │  │
│  │  ┌──────────────────────────────────────────────────────────────┐ │  │
│  │  │                    DTOs & Mappers                             │ │  │
│  │  │  • EmployeeRequestDTO / EmployeeResponseDTO                   │ │  │
│  │  │  • AuditLogResponseDTO                                        │ │  │
│  │  │  • EmployeeDtoMapper, AuditLogDtoMapper                       │ │  │
│  │  └──────────────────────────────────────────────────────────────┘ │  │
│  │                                                                      │  │
│  │  ┌──────────────────────────────────────────────────────────────┐ │  │
│  │  │              GlobalExceptionHandler                           │ │  │
│  │  │  @RestControllerAdvice                                        │ │  │
│  │  │  • handleResourceNotFoundException()                          │ │  │
│  │  │  • handleDuplicateResourceException()                         │ │  │
│  │  │  • handleValidationException()                                │ │  │
│  │  └──────────────────────────────────────────────────────────────┘ │  │
│  └──────────────────────────────────────────────────────────────────────┘  │
│                                       ↓                                     │
│  ┌─────────────────────────────────────────────────────────────────────┐  │
│  │                      CROSS-CUTTING CONCERNS (AOP)                    │  │
│  │                                                                      │  │
│  │  ┌──────────────┐  ┌──────────────────────────┐  ┌──────────────┐ │  │
│  │  │LoggingAspect │  │PerformanceMonitoringAspect│  │ AuditAspect  │ │  │
│  │  │              │  │                          │  │              │ │  │
│  │  │ @Before      │  │ @Around                  │  │ @Around      │ │  │
│  │  │ @AfterRet... │  │ Mesure temps d'exécution │  │ CREATE/      │ │  │
│  │  │ @AfterThr... │  │                          │  │ UPDATE/      │ │  │
│  │  │              │  │                          │  │ DELETE       │ │  │
│  │  └──────────────┘  └──────────────────────────┘  └──────────────┘ │  │
│  └─────────────────────────────────────────────────────────────────────┘  │
│                                       ↓                                     │
│  ┌─────────────────────────────────────────────────────────────────────┐  │
│  │                         CONFIGURATION                                │  │
│  │                                                                      │  │
│  │  ┌────────────────────┐  ┌──────────────┐  ┌──────────────────┐   │  │
│  │  │ BeanConfiguration  │  │OpenApiConfig │  │ DataInitializer  │   │  │
│  │  │ @Configuration     │  │              │  │ CommandLineRunner│   │  │
│  │  │ Wiring Ports/      │  │ Swagger      │  │ 8 employés test  │   │  │
│  │  │ Adapters           │  │              │  │                  │   │  │
│  │  └────────────────────┘  └──────────────┘  └──────────────────┘   │  │
│  └─────────────────────────────────────────────────────────────────────┘  │
└────────────────────────────────┬──────────────────────────────────────────┘
                                 │
                                 ↓
┌───────────────────────────────────────────────────────────────────────────┐
│                          APPLICATION LAYER                                  │
│                        (Use Cases Implementation)                           │
│                                                                             │
│  ┌──────────────────────────────┐       ┌────────────────────────────┐    │
│  │     EmployeeService          │       │   AuditLogService          │    │
│  │                              │       │                            │    │
│  │ implements:                  │       │ implements:                │    │
│  │ • CreateEmployeeUseCase      │       │ • CreateAuditLogUseCase    │    │
│  │ • GetEmployeeUseCase         │       │ • GetAuditLogUseCase       │    │
│  │ • UpdateEmployeeUseCase      │       │                            │    │
│  │ • DeleteEmployeeUseCase      │       │                            │    │
│  │                              │       │                            │    │
│  │ Logique métier:              │       │ Logique métier:            │    │
│  │ • Validation email unique    │       │ • Enregistrement audits    │    │
│  │ • Gestion timestamps         │       │                            │    │
│  │ • Statut par défaut          │       │                            │    │
│  └──────────────┬───────────────┘       └────────────┬───────────────┘    │
│                 │                                    │                     │
│                 │ utilise                            │ utilise             │
│                 ↓                                    ↓                     │
└───────────────────────────────────────────────────────────────────────────┘
                  │                                    │
                  │                                    │
┌─────────────────┼────────────────────────────────────┼──────────────────┐
│                 ↓             DOMAIN LAYER           ↓                    │
│                           (Cœur Métier - Pure)                            │
│                                                                           │
│  ┌──────────────────────────────────────────────────────────────────┐   │
│  │                       PORTS IN (Use Cases)                        │   │
│  │                                                                   │   │
│  │  interface CreateEmployeeUseCase {                               │   │
│  │      Employee createEmployee(Employee employee);                 │   │
│  │  }                                                                │   │
│  │                                                                   │   │
│  │  interface GetEmployeeUseCase {                                  │   │
│  │      Employee getEmployeeById(Long id);                          │   │
│  │      List<Employee> getAllEmployees();                           │   │
│  │      List<Employee> searchEmployees(...);                        │   │
│  │  }                                                                │   │
│  │                                                                   │   │
│  │  interface UpdateEmployeeUseCase { ... }                         │   │
│  │  interface DeleteEmployeeUseCase { ... }                         │   │
│  │  interface CreateAuditLogUseCase { ... }                         │   │
│  │  interface GetAuditLogUseCase { ... }                            │   │
│  └──────────────────────────────────────────────────────────────────┘   │
│                                                                           │
│  ┌──────────────────────────────────────────────────────────────────┐   │
│  │                      DOMAIN MODEL (Entities)                      │   │
│  │                                                                   │   │
│  │  class Employee {                   class AuditLog {             │   │
│  │    - id: Long                         - id: Long                 │   │
│  │    - firstName: String                - action: AuditAction      │   │
│  │    - lastName: String                 - entityType: String       │   │
│  │    - email: String                    - entityId: Long           │   │
│  │    - position: String                 - methodName: String       │   │
│  │    - department: String               - timestamp: LocalDateTime │   │
│  │    - salary: Double                   - success: Boolean         │   │
│  │    - status: EmployeeStatus           - executionTime: Long      │   │
│  │    - createdAt: LocalDateTime         - ipAddress: String        │   │
│  │    - updatedAt: LocalDateTime         - userAgent: String        │   │
│  │                                       - parameters: String       │   │
│  │    + isActive(): boolean              - result: String           │   │
│  │    + updateStatus(...)                - errorMessage: String     │   │
│  │    + promote(...)                   }                            │   │
│  │  }                                                                │   │
│  │                                                                   │   │
│  │  enum EmployeeStatus {              enum AuditAction {           │   │
│  │    ACTIVE, INACTIVE,                  CREATE, UPDATE, DELETE     │   │
│  │    ON_LEAVE, TERMINATED             }                            │   │
│  │  }                                                                │   │
│  └──────────────────────────────────────────────────────────────────┘   │
│                                                                           │
│  ┌──────────────────────────────────────────────────────────────────┐   │
│  │                    PORTS OUT (Repositories)                       │   │
│  │                                                                   │   │
│  │  interface EmployeeRepositoryPort {                              │   │
│  │      Employee save(Employee employee);                           │   │
│  │      Optional<Employee> findById(Long id);                       │   │
│  │      List<Employee> findAll();                                   │   │
│  │      List<Employee> searchEmployees(...);                        │   │
│  │      boolean existsByEmail(String email);                        │   │
│  │      void deleteById(Long id);                                   │   │
│  │      long count();                                               │   │
│  │  }                                                                │   │
│  │                                                                   │   │
│  │  interface AuditLogRepositoryPort {                              │   │
│  │      AuditLog save(AuditLog auditLog);                           │   │
│  │      List<AuditLog> findByEntityTypeAndEntityId(...);            │   │
│  │      List<AuditLog> findByAction(AuditAction action);            │   │
│  │      ...                                                          │   │
│  │  }                                                                │   │
│  └──────────────────────────────────────────────────────────────────┘   │
│                                                                           │
│  ┌──────────────────────────────────────────────────────────────────┐   │
│  │                     DOMAIN EXCEPTIONS                             │   │
│  │                                                                   │   │
│  │  • ResourceNotFoundException                                      │   │
│  │  • DuplicateResourceException                                     │   │
│  └──────────────────────────────────────────────────────────────────┘   │
└────────────────────────────────┬──────────────────────────────────────────┘
                                 │ implémenté par
                                 ↓
┌───────────────────────────────────────────────────────────────────────────┐
│                         INFRASTRUCTURE LAYER                                │
│                           (Adapters OUT)                                    │
│                                                                             │
│  ┌─────────────────────────────────────────────────────────────────────┐  │
│  │                    PERSISTENCE ADAPTERS                              │  │
│  │                                                                      │  │
│  │  ┌──────────────────────────────────────────────────────────────┐  │  │
│  │  │         EmployeeRepositoryAdapter                             │  │  │
│  │  │         implements EmployeeRepositoryPort                     │  │  │
│  │  │                                                               │  │  │
│  │  │  @Component                                                   │  │  │
│  │  │  + save(Employee) : Employee                                 │  │  │
│  │  │  + findById(Long) : Optional<Employee>                       │  │  │
│  │  │  + findAll() : List<Employee>                                │  │  │
│  │  │  ...                                                          │  │  │
│  │  │                                                               │  │  │
│  │  │  utilise → SpringDataEmployeeRepository                      │  │  │
│  │  │  utilise → EmployeeMapper                                    │  │  │
│  │  └──────────────────────────────────────────────────────────────┘  │  │
│  │                                                                      │  │
│  │  ┌──────────────────────────────────────────────────────────────┐  │  │
│  │  │         AuditLogRepositoryAdapter                             │  │  │
│  │  │         implements AuditLogRepositoryPort                     │  │  │
│  │  │                                                               │  │  │
│  │  │  @Component                                                   │  │  │
│  │  │  + save(AuditLog) : AuditLog                                 │  │  │
│  │  │  + findByEntityTypeAndEntityId(...) : List<AuditLog>         │  │  │
│  │  │  ...                                                          │  │  │
│  │  │                                                               │  │  │
│  │  │  utilise → SpringDataAuditLogRepository                      │  │  │
│  │  │  utilise → AuditLogMapper                                    │  │  │
│  │  └──────────────────────────────────────────────────────────────┘  │  │
│  └─────────────────────────────────────────────────────────────────────┘  │
│                                       ↓                                     │
│  ┌─────────────────────────────────────────────────────────────────────┐  │
│  │                  SPRING DATA JPA REPOSITORIES                        │  │
│  │                                                                      │  │
│  │  interface SpringDataEmployeeRepository                             │  │
│  │          extends JpaRepository<EmployeeJpaEntity, Long> {           │  │
│  │      boolean existsByEmail(String email);                           │  │
│  │      List<EmployeeJpaEntity> searchEmployees(...);                  │  │
│  │  }                                                                   │  │
│  │                                                                      │  │
│  │  interface SpringDataAuditLogRepository                             │  │
│  │          extends JpaRepository<AuditLogJpaEntity, Long> { ... }     │  │
│  └─────────────────────────────────────────────────────────────────────┘  │
│                                       ↓                                     │
│  ┌─────────────────────────────────────────────────────────────────────┐  │
│  │                        JPA ENTITIES                                  │  │
│  │                                                                      │  │
│  │  @Entity                            @Entity                         │  │
│  │  @Table(name = "employees")         @Table(name = "audit_logs")     │  │
│  │  class EmployeeJpaEntity {          class AuditLogJpaEntity {       │  │
│  │    @Id @GeneratedValue                @Id @GeneratedValue           │  │
│  │    private Long id;                   private Long id;              │  │
│  │    @Column(nullable = false)          @Enumerated(EnumType.STRING)  │  │
│  │    private String firstName;          private AuditAction action;   │  │
│  │    ...                                ...                           │  │
│  │  }                                  }                               │  │
│  └─────────────────────────────────────────────────────────────────────┘  │
│                                       ↓                                     │
│  ┌─────────────────────────────────────────────────────────────────────┐  │
│  │                          MAPPERS                                     │  │
│  │                                                                      │  │
│  │  EmployeeMapper:                    AuditLogMapper:                 │  │
│  │  • toDomain(EmployeeJpaEntity)      • toDomain(AuditLogJpaEntity)   │  │
│  │  • toEntity(Employee)               • toEntity(AuditLog)            │  │
│  └─────────────────────────────────────────────────────────────────────┘  │
│                                       ↓                                     │
└────────────────────────────────────────────────────────────────────────────┘
                                        ↓
                              ┌─────────────────┐
                              │  H2 Database    │
                              │  (In-Memory)    │
                              │                 │
                              │  • employees    │
                              │  • audit_logs   │
                              └─────────────────┘
```

## Flux de Données

### Exemple : Créer un Employé (POST /api/employees)

```
1. CLIENT
   POST /api/employees
   {
     "firstName": "Jean",
     "lastName": "Dupont",
     ...
   }
           ↓
2. ADAPTER IN (REST)
   EmployeeController.createEmployee()
   • Valide le DTO (Spring Validation)
   • Convertit EmployeeRequestDTO → Employee (EmployeeDtoMapper)
           ↓
3. APPLICATION LAYER
   EmployeeService.createEmployee(Employee)
   • Vérifie que l'email n'existe pas (via EmployeeRepositoryPort)
   • Initialise timestamps
   • Définit statut par défaut
           ↓
4. PORT OUT (Interface)
   EmployeeRepositoryPort.save(Employee)
           ↓
5. ADAPTER OUT (Persistence)
   EmployeeRepositoryAdapter.save(Employee)
   • Convertit Employee → EmployeeJpaEntity (EmployeeMapper)
   • Appelle SpringDataEmployeeRepository.save()
           ↓
6. SPRING DATA JPA
   Sauvegarde dans H2 Database
           ↓
7. RETOUR
   EmployeeJpaEntity → Employee → EmployeeResponseDTO → JSON
           ↓
8. CLIENT
   HTTP 201 Created
   {
     "id": 1,
     "firstName": "Jean",
     "lastName": "Dupont",
     ...
   }

EN PARALLÈLE - ASPECTS AOP INTERCEPTENT :

LoggingAspect:
  ➡️ Avant createEmployee()
  ✅ Après createEmployee()

PerformanceMonitoringAspect:
  ⏱️ Mesure temps d'exécution

AuditAspect:
  📝 Enregistre CREATE dans audit_logs
```

## Avantages Visuels

### Isolation du Domaine
```
┌──────────────────────────────────────────┐
│        INFRASTRUCTURE                    │
│  Peut changer sans impact sur le domaine │
│  (Spring → Jakarta EE, JPA → MongoDB)    │
└──────────────────────────────────────────┘
                   ↕
         Ports (Interfaces)
                   ↕
┌──────────────────────────────────────────┐
│           DOMAINE                        │
│  Stable, indépendant, testable          │
│  Pas de dépendances externes            │
└──────────────────────────────────────────┘
```

### Testabilité
```
┌────────────────────────────────────┐
│         TEST UNITAIRE              │
│                                    │
│  EmployeeRepositoryPort mockRepo   │
│    = mock(EmployeeRepositoryPort)  │
│                                    │
│  EmployeeService service           │
│    = new EmployeeService(mockRepo) │
│                                    │
│  // Test sans DB, sans Spring !   │
└────────────────────────────────────┘
```

# Démonstration - API de Gestion du Personnel (Architecture Hexagonale)

## Vue d'ensemble

Ce projet implémente une **API REST Spring Boot** pour la gestion du personnel en suivant l'**architecture hexagonale** (Ports & Adapters).

## Architecture Hexagonale Implémentée

### Couches du Projet

```
┌──────────────────────────────────────────────────────────┐
│                    INFRASTRUCTURE                         │
│  ┌────────────────────────────────────────────────────┐  │
│  │ ADAPTERS IN (REST)                                  │  │
│  │ - EmployeeController                                │  │
│  │ - AuditLogController                                │  │
│  │ - DTOs (Request/Response)                           │  │
│  │ - GlobalExceptionHandler                            │  │
│  └────────────────────────────────────────────────────┘  │
│                         ↓↑                                │
│  ┌────────────────────────────────────────────────────┐  │
│  │ APPLICATION (Use Cases)                             │  │
│  │ - EmployeeService                                   │  │
│  │ - AuditLogService                                   │  │
│  └────────────────────────────────────────────────────┘  │
│                         ↓↑                                │
│  ┌────────────────────────────────────────────────────┐  │
│  │ DOMAIN (Cœur Métier)                                │  │
│  │ • Ports IN (Interfaces Use Cases)                   │  │
│  │   - CreateEmployeeUseCase                           │  │
│  │   - GetEmployeeUseCase                              │  │
│  │   - UpdateEmployeeUseCase                           │  │
│  │   - DeleteEmployeeUseCase                           │  │
│  │   - GetAuditLogUseCase, etc.                        │  │
│  │ • Domain Model (Sans dépendances frameworks)        │  │
│  │   - Employee                                        │  │
│  │   - AuditLog                                        │  │
│  │ • Ports OUT (Interfaces Repositories)               │  │
│  │   - EmployeeRepositoryPort                          │  │
│  │   - AuditLogRepositoryPort                          │  │
│  │ • Exceptions Métier                                 │  │
│  └────────────────────────────────────────────────────┘  │
│                         ↓↑                                │
│  ┌────────────────────────────────────────────────────┐  │
│  │ ADAPTERS OUT (Persistence)                          │  │
│  │ - EmployeeRepositoryAdapter                         │  │
│  │ - AuditLogRepositoryAdapter                         │  │
│  │ - Spring Data JPA Repositories                      │  │
│  │ - JPA Entities (EmployeeJpaEntity, etc.)           │  │
│  │ - Mappers (Domain ↔ JPA)                           │  │
│  └────────────────────────────────────────────────────┘  │
│                                                           │
│  ┌────────────────────────────────────────────────────┐  │
│  │ ASPECTS (Cross-Cutting Concerns)                    │  │
│  │ - LoggingAspect                                     │  │
│  │ - PerformanceMonitoringAspect                       │  │
│  │ - AuditAspect                                       │  │
│  └────────────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────────────┘
```

## Principes Appliqués

### 1. **Indépendance du Domaine**
- Le domaine ne dépend d'aucun framework (pas d'annotations Spring, JPA, etc.)
- Les entités métier sont de simples POJOs

### 2. **Ports et Adapters**
- **Ports d'entrée** : Interfaces définissant les use cases (ex: `CreateEmployeeUseCase`)
- **Ports de sortie** : Interfaces définissant les contrats de persistence (ex: `EmployeeRepositoryPort`)
- **Adapters d'entrée** : Contrôleurs REST qui implémentent/utilisent les ports
- **Adapters de sortie** : Repositories JPA qui implémentent les ports de sortie

### 3. **Inversion de Dépendances**
- Les services applicatifs dépendent des **interfaces** (ports), pas des implémentations
- L'injection de dépendances est configurée via `BeanConfiguration`

### 4. **Séparation des Préoccupations**
- **Domaine** : Logique métier pure
- **Application** : Orchestration des use cases
- **Infrastructure** : Détails techniques (REST, JPA, AOP)

## Démarrage et Test

### 1. Lancer l'application

```bash
./mvnw spring-boot:run
```

L'application démarre sur **http://localhost:8080**

### 2. Tester les Endpoints

#### Récupérer tous les employés
```bash
curl http://localhost:8080/api/employees
```

#### Récupérer un employé par ID
```bash
curl http://localhost:8080/api/employees/1
```

#### Créer un employé
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Test",
    "lastName": "User",
    "email": "test.user@example.com",
    "phone": "+33 6 00 00 00 00",
    "position": "Testeur",
    "department": "QA",
    "salary": 40000.0,
    "hireDate": "2025-01-01",
    "address": "1 Rue Test, 75000 Paris",
    "status": "ACTIVE"
  }'
```

#### Rechercher des employés par nom
```bash
curl "http://localhost:8080/api/employees?search=Jean"
```

#### Filtrer par département
```bash
curl "http://localhost:8080/api/employees?department=IT"
```

#### Récupérer les logs d'audit
```bash
curl http://localhost:8080/api/audit-logs/recent
```

#### Récupérer les logs d'une entité spécifique
```bash
curl http://localhost:8080/api/audit-logs/entity/Employee/1
```

### 3. Accéder aux Interfaces Web

#### Swagger UI (Documentation Interactive)
**http://localhost:8080/swagger-ui.html**

#### Console H2 (Base de données)
**http://localhost:8080/h2-console**
- JDBC URL: `jdbc:h2:mem:personneldb`
- Username: `sa`
- Password: (vide)

#### Actuator (Monitoring)
**http://localhost:8080/actuator/health**
**http://localhost:8080/actuator/metrics**
**http://localhost:8080/actuator/info**

## Fonctionnalités Démontrées

### ✅ CRUD Complet
- Création, lecture, mise à jour, suppression d'employés
- Validation des données
- Gestion des erreurs avec messages en français

### ✅ Recherche et Filtrage
- Recherche par nom (firstName ou lastName)
- Filtrage par statut (ACTIVE, INACTIVE, ON_LEAVE, TERMINATED)
- Filtrage par département

### ✅ Aspects AOP

#### 1. LoggingAspect
Logs automatiques dans les logs de l'application :
```
➡️  [EmployeeController] Appel de la méthode: getAllEmployees() avec paramètres: [null, null, null]
✅ [EmployeeController] Méthode getAllEmployees() terminée avec succès. Résultat: ResponseEntity
```

#### 2. PerformanceMonitoringAspect
Mesure du temps d'exécution :
```
⏱️  [EmployeeService] Performance de getAllEmployees() - Temps d'exécution: 11 ms
⚠️  [EmployeeService] Méthode lente détectée: complexOperation() - Temps d'exécution: 1250 ms
```

#### 3. AuditAspect
Enregistrement automatique des opérations CRUD :
```
📝 Audit CREATE enregistré pour l'entité Employee ID: 1
```

Tous les audits sont consultables via l'API `/api/audit-logs`

### ✅ Architecture Hexagonale

#### Mappers
- **EmployeeMapper** : Conversion entre `Employee` (domain) et `EmployeeJpaEntity` (infrastructure)
- **EmployeeDtoMapper** : Conversion entre `Employee` (domain) et DTOs REST
- **AuditLogMapper** : Conversion entre `AuditLog` (domain) et `AuditLogJpaEntity`

#### Adapters
- **EmployeeRepositoryAdapter** : Implémente `EmployeeRepositoryPort` en utilisant Spring Data JPA
- **AuditLogRepositoryAdapter** : Implémente `AuditLogRepositoryPort`

#### Services Applicatifs
- **EmployeeService** : Implémente tous les use cases Employee
- **AuditLogService** : Implémente tous les use cases AuditLog

## Avantages de cette Architecture

### 1. Testabilité
Les use cases peuvent être testés sans dépendances externes :
```java
EmployeeRepositoryPort mockRepo = mock(EmployeeRepositoryPort.class);
EmployeeService service = new EmployeeService(mockRepo);
// Test du use case en isolation
```

### 2. Flexibilité
Facile de changer :
- La base de données (PostgreSQL, MongoDB, etc.) → Créer un nouvel adapter
- Le framework web (JAX-RS, Spring WebFlux, etc.) → Créer un nouvel adapter
- Le format de données (GraphQL, gRPC, etc.) → Créer un nouvel adapter

### 3. Maintenabilité
- Code du domaine isolé et protégé
- Responsabilités claires pour chaque couche
- Changements localisés dans une seule couche

### 4. Indépendance du Framework
- Le domaine métier ne dépend pas de Spring, JPA, ou tout autre framework
- Possibilité de migrer vers un autre framework sans toucher au domaine

## Structure des Fichiers

```
src/main/java/io/yorosoft/personal/
├── domain/                                      # 🎯 DOMAINE (Cœur Métier)
│   ├── model/
│   │   ├── Employee.java                       # Entité métier (POJO pur)
│   │   ├── AuditLog.java
│   │   ├── EmployeeStatus.java
│   │   └── AuditAction.java
│   ├── port/in/                                # Ports d'entrée (Use Cases)
│   │   ├── CreateEmployeeUseCase.java
│   │   ├── GetEmployeeUseCase.java
│   │   ├── UpdateEmployeeUseCase.java
│   │   ├── DeleteEmployeeUseCase.java
│   │   ├── CreateAuditLogUseCase.java
│   │   └── GetAuditLogUseCase.java
│   ├── port/out/                               # Ports de sortie (Repositories)
│   │   ├── EmployeeRepositoryPort.java
│   │   └── AuditLogRepositoryPort.java
│   └── exception/
│       ├── ResourceNotFoundException.java
│       └── DuplicateResourceException.java
│
├── application/                                # 🔧 APPLICATION (Services)
│   └── service/
│       ├── EmployeeService.java                # Implémente les use cases
│       └── AuditLogService.java
│
├── infrastructure/                             # 🏗️ INFRASTRUCTURE (Adapters)
│   ├── adapter/
│   │   ├── in/rest/                           # Adapters d'entrée
│   │   │   ├── EmployeeController.java
│   │   │   ├── AuditLogController.java
│   │   │   ├── dto/
│   │   │   ├── mapper/
│   │   │   └── exception/
│   │   └── out/persistence/                   # Adapters de sortie
│   │       ├── EmployeeRepositoryAdapter.java
│   │       ├── AuditLogRepositoryAdapter.java
│   │       ├── EmployeeJpaEntity.java
│   │       ├── AuditLogJpaEntity.java
│   │       ├── EmployeeMapper.java
│   │       ├── AuditLogMapper.java
│   │       ├── SpringDataEmployeeRepository.java
│   │       └── SpringDataAuditLogRepository.java
│   ├── aspect/                                # Aspects AOP
│   │   ├── LoggingAspect.java
│   │   ├── PerformanceMonitoringAspect.java
│   │   └── AuditAspect.java
│   └── config/                                # Configuration
│       ├── BeanConfiguration.java
│       ├── OpenApiConfig.java
│       └── DataInitializer.java
│
└── PersonalApplication.java                   # Classe principale
```

## Technologies Utilisées

- **Java 21**
- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **H2 Database** (en mémoire)
- **Lombok**
- **Spring Validation**
- **SpringDoc OpenAPI 3**
- **Spring Boot Actuator**
- **Spring AOP**
- **Maven**

## Conclusion

Ce projet démontre une implémentation complète et fonctionnelle de l'**architecture hexagonale** avec Spring Boot.

Tous les principes clés sont respectés :
- ✅ Indépendance du domaine
- ✅ Ports et adapters clairement définis
- ✅ Inversion de dépendances
- ✅ Séparation des préoccupations
- ✅ Testabilité maximale
- ✅ Flexibilité et maintenabilité

L'application est prête pour la production avec des fonctionnalités avancées (AOP, audit, monitoring) tout en restant fidèle aux principes de l'architecture hexagonale.

# API de Gestion du Personnel - Architecture Hexagonale

API REST Spring Boot pour la gestion du personnel d'une entreprise, implémentée selon l'architecture hexagonale (Ports & Adapters).

## Architecture Hexagonale

Ce projet suit les principes de l'architecture hexagonale (aussi appelée Ports & Adapters) :

```
┌─────────────────────────────────────────────────────────────┐
│                    INFRASTRUCTURE                            │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                   ADAPTERS IN                        │   │
│  │  • REST Controllers (EmployeeController, etc.)      │   │
│  │  • DTOs (Request/Response)                          │   │
│  │  • Exception Handlers                               │   │
│  └─────────────────────────────────────────────────────┘   │
│                           ↓                                  │
│  ┌─────────────────────────────────────────────────────┐   │
│  │              APPLICATION LAYER                       │   │
│  │  • EmployeeService (Use Cases Implementation)       │   │
│  │  • AuditLogService (Use Cases Implementation)       │   │
│  └─────────────────────────────────────────────────────┘   │
│                           ↓                                  │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                 DOMAIN LAYER                         │   │
│  │  ┌──────────────────────────────────────────────┐  │   │
│  │  │ Ports IN (Use Cases Interfaces)              │  │   │
│  │  │ • CreateEmployeeUseCase                      │  │   │
│  │  │ • GetEmployeeUseCase                         │  │   │
│  │  │ • UpdateEmployeeUseCase                      │  │   │
│  │  │ • DeleteEmployeeUseCase                      │  │   │
│  │  │ • CreateAuditLogUseCase                      │  │   │
│  │  │ • GetAuditLogUseCase                         │  │   │
│  │  └──────────────────────────────────────────────┘  │   │
│  │  ┌──────────────────────────────────────────────┐  │   │
│  │  │ Domain Model                                  │  │   │
│  │  │ • Employee (entité métier)                   │  │   │
│  │  │ • AuditLog (entité métier)                   │  │   │
│  │  │ • EmployeeStatus, AuditAction (enums)        │  │   │
│  │  └──────────────────────────────────────────────┘  │   │
│  │  ┌──────────────────────────────────────────────┐  │   │
│  │  │ Ports OUT (Repository Interfaces)            │  │   │
│  │  │ • EmployeeRepositoryPort                     │  │   │
│  │  │ • AuditLogRepositoryPort                     │  │   │
│  │  └──────────────────────────────────────────────┘  │   │
│  │  ┌──────────────────────────────────────────────┐  │   │
│  │  │ Domain Exceptions                             │  │   │
│  │  │ • ResourceNotFoundException                   │  │   │
│  │  │ • DuplicateResourceException                  │  │   │
│  │  └──────────────────────────────────────────────┘  │   │
│  └─────────────────────────────────────────────────────┘   │
│                           ↓                                  │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                   ADAPTERS OUT                       │   │
│  │  • EmployeeRepositoryAdapter (JPA)                  │   │
│  │  • AuditLogRepositoryAdapter (JPA)                  │   │
│  │  • Spring Data Repositories                         │   │
│  │  • JPA Entities (EmployeeJpaEntity, etc.)          │   │
│  │  • Mappers (Domain ↔ JPA)                          │   │
│  └─────────────────────────────────────────────────────┘   │
│                                                              │
│  ┌─────────────────────────────────────────────────────┐   │
│  │              CROSS-CUTTING CONCERNS                  │   │
│  │  • LoggingAspect (AOP)                              │   │
│  │  • PerformanceMonitoringAspect (AOP)                │   │
│  │  • AuditAspect (AOP)                                │   │
│  └─────────────────────────────────────────────────────┘   │
│                                                              │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                  CONFIGURATION                       │   │
│  │  • BeanConfiguration (Dependency Injection)         │   │
│  │  • OpenApiConfig (Swagger)                          │   │
│  │  • DataInitializer (Données de test)                │   │
│  └─────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────┘
```

## Avantages de l'Architecture Hexagonale

1. **Indépendance du domaine** : Le cœur métier ne dépend d'aucun framework
2. **Testabilité** : Les use cases peuvent être testés sans dépendances externes
3. **Flexibilité** : Facile de changer la base de données, le framework web, etc.
4. **Séparation des préoccupations** : Chaque couche a sa responsabilité
5. **Maintenabilité** : Code plus clair et mieux organisé

## Technologies

- **Java 21**
- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **H2 Database** (en mémoire pour développement)
- **Lombok**
- **Spring Validation**
- **SpringDoc OpenAPI 3** (Swagger UI)
- **Spring Boot Actuator** (Monitoring & Métriques)
- **Spring AOP** (Programmation Orientée Aspect)
- **Maven**

## Structure du Projet

```
src/main/java/io/yorosoft/personal/
├── domain/                                  # DOMAINE (cœur métier)
│   ├── model/
│   │   ├── Employee.java                   # Entité métier Employee
│   │   ├── EmployeeStatus.java             # Enum des statuts
│   │   ├── AuditLog.java                   # Entité métier AuditLog
│   │   └── AuditAction.java                # Enum des actions d'audit
│   ├── port/
│   │   ├── in/                             # PORTS D'ENTRÉE (use cases)
│   │   │   ├── CreateEmployeeUseCase.java
│   │   │   ├── GetEmployeeUseCase.java
│   │   │   ├── UpdateEmployeeUseCase.java
│   │   │   ├── DeleteEmployeeUseCase.java
│   │   │   ├── CreateAuditLogUseCase.java
│   │   │   └── GetAuditLogUseCase.java
│   │   └── out/                            # PORTS DE SORTIE (repositories)
│   │       ├── EmployeeRepositoryPort.java
│   │       └── AuditLogRepositoryPort.java
│   └── exception/                          # Exceptions métier
│       ├── ResourceNotFoundException.java
│       └── DuplicateResourceException.java
│
├── application/                            # COUCHE APPLICATION
│   └── service/
│       ├── EmployeeService.java            # Implémentation des use cases Employee
│       └── AuditLogService.java            # Implémentation des use cases AuditLog
│
├── infrastructure/                         # INFRASTRUCTURE (adapters)
│   ├── adapter/
│   │   ├── in/                             # ADAPTERS D'ENTRÉE
│   │   │   └── rest/
│   │   │       ├── EmployeeController.java
│   │   │       ├── AuditLogController.java
│   │   │       ├── dto/                    # DTOs REST
│   │   │       │   ├── EmployeeRequestDTO.java
│   │   │       │   ├── EmployeeResponseDTO.java
│   │   │       │   └── AuditLogResponseDTO.java
│   │   │       ├── mapper/                 # Mappers Domain ↔ DTO
│   │   │       │   ├── EmployeeDtoMapper.java
│   │   │       │   └── AuditLogDtoMapper.java
│   │   │       └── exception/
│   │   │           ├── ErrorResponse.java
│   │   │           └── GlobalExceptionHandler.java
│   │   └── out/                            # ADAPTERS DE SORTIE
│   │       └── persistence/
│   │           ├── EmployeeJpaEntity.java  # Entité JPA
│   │           ├── AuditLogJpaEntity.java  # Entité JPA
│   │           ├── EmployeeMapper.java     # Mapper Domain ↔ JPA
│   │           ├── AuditLogMapper.java     # Mapper Domain ↔ JPA
│   │           ├── SpringDataEmployeeRepository.java   # Spring Data JPA
│   │           ├── SpringDataAuditLogRepository.java   # Spring Data JPA
│   │           ├── EmployeeRepositoryAdapter.java      # Implémentation du port
│   │           └── AuditLogRepositoryAdapter.java      # Implémentation du port
│   ├── aspect/                             # ASPECTS AOP
│   │   ├── LoggingAspect.java
│   │   ├── PerformanceMonitoringAspect.java
│   │   └── AuditAspect.java
│   └── config/                             # CONFIGURATION
│       ├── BeanConfiguration.java          # Injection de dépendances
│       ├── OpenApiConfig.java              # Configuration Swagger
│       └── DataInitializer.java            # Données de test
│
└── PersonalApplication.java                # Classe principale
```

## Fonctionnalités

- CRUD complet pour les employés
- Recherche par nom
- Filtrage par statut et département
- Validation des données
- Gestion centralisée des erreurs
- Documentation interactive avec Swagger UI
- Monitoring et métriques avec Actuator
- **Logging automatique** avec Spring AOP
- **Monitoring des performances** avec mesure du temps d'exécution
- **Audit trail** complet de toutes les opérations CRUD
- Base de données H2 avec console web
- Données de test préchargées

## Démarrage rapide

### Prérequis
- Java 21 ou supérieur
- Maven 3.9+

### Lancement de l'application

```bash
./mvnw spring-boot:run
```

L'application démarre sur **http://localhost:8080**

### Documentation API Interactive (Swagger UI)

Accédez à la documentation interactive Swagger UI : **http://localhost:8080/swagger-ui.html**

### Console H2

Accédez à la console H2 : **http://localhost:8080/h2-console**

- **JDBC URL**: `jdbc:h2:mem:personneldb`
- **Username**: `sa`
- **Password**: (laisser vide)

### Monitoring et Métriques (Actuator)

**URL de base** : **http://localhost:8080/actuator**

Endpoints disponibles :
- **/health** - État de santé
- **/info** - Informations sur l'application
- **/metrics** - Métriques de l'application
- **/env** - Variables d'environnement
- **/beans** - Liste des beans Spring
- **/mappings** - Mappings des endpoints

## Endpoints API

### Base URL
```
http://localhost:8080/api/employees
```

### Employees
- `POST /api/employees` - Créer un employé
- `GET /api/employees` - Récupérer tous les employés
- `GET /api/employees/{id}` - Récupérer un employé par ID
- `GET /api/employees?search=Jean` - Rechercher par nom
- `GET /api/employees?status=ACTIVE` - Filtrer par statut
- `GET /api/employees?department=IT` - Filtrer par département
- `PUT /api/employees/{id}` - Mettre à jour un employé
- `PATCH /api/employees/{id}/status?status=ON_LEAVE` - Mettre à jour le statut
- `DELETE /api/employees/{id}` - Supprimer un employé

### Audit Logs
- `GET /api/audit-logs` - Récupérer tous les logs
- `GET /api/audit-logs/recent` - Récupérer les 100 derniers logs
- `GET /api/audit-logs/{id}` - Récupérer un log par ID
- `GET /api/audit-logs/entity/{type}/{id}` - Logs pour une entité spécifique
- `GET /api/audit-logs/action/{action}` - Logs par type d'action
- `GET /api/audit-logs/failed` - Logs des opérations échouées
- `GET /api/audit-logs/count` - Nombre total de logs

## Tests

Exécuter les tests :
```bash
./mvnw test
```

## Build

Créer le JAR exécutable :
```bash
./mvnw clean package
```

Le JAR sera généré dans `target/personal-0.0.1-SNAPSHOT.jar`

## Principes de l'Architecture Hexagonale Appliqués

### 1. Dépendances vers l'intérieur
- Le domaine ne dépend de rien
- L'application dépend du domaine
- L'infrastructure dépend du domaine et de l'application

### 2. Ports et Adapters
- **Ports d'entrée (in)** : Interfaces des use cases (ex: CreateEmployeeUseCase)
- **Ports de sortie (out)** : Interfaces des repositories (ex: EmployeeRepositoryPort)
- **Adapters d'entrée** : Contrôleurs REST
- **Adapters de sortie** : Repositories JPA

### 3. Inversion de dépendances
- Les services applicatifs dépendent des interfaces (ports)
- Les adapters implémentent ces interfaces
- Configuration Spring pour l'injection de dépendances

### 4. Isolation du domaine
- Entités du domaine sans annotations JPA
- Mappers pour convertir entre domaine et infrastructure
- Exceptions métier dans le domaine

## Auteur

YoroSoft - API de gestion du personnel

## License

Ce projet est open source.

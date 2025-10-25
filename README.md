# API de Gestion du Personnel

API REST Spring Boot pour la gestion du personnel d'une entreprise.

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

Vous pouvez :
- Visualiser tous les endpoints disponibles
- Tester l'API directement depuis le navigateur
- Voir les schémas de données
- Consulter les codes de réponse possibles

Documentation OpenAPI JSON : **http://localhost:8080/api-docs**

### Console H2

Accédez à la console H2 : **http://localhost:8080/h2-console**

- **JDBC URL**: `jdbc:h2:mem:personneldb`
- **Username**: `sa`
- **Password**: (laisser vide)

### Monitoring et Métriques (Actuator)

Spring Boot Actuator fournit des endpoints pour surveiller et gérer l'application.

**URL de base** : **http://localhost:8080/actuator**

#### Endpoints disponibles :

| Endpoint | Description | URL |
|----------|-------------|-----|
| **/health** | État de santé de l'application | http://localhost:8080/actuator/health |
| **/info** | Informations sur l'application | http://localhost:8080/actuator/info |
| **/metrics** | Métriques de l'application | http://localhost:8080/actuator/metrics |
| **/env** | Variables d'environnement | http://localhost:8080/actuator/env |
| **/beans** | Liste des beans Spring | http://localhost:8080/actuator/beans |
| **/mappings** | Mappings des endpoints | http://localhost:8080/actuator/mappings |
| **/loggers** | Configuration des logs | http://localhost:8080/actuator/loggers |
| **/threaddump** | Dump des threads | http://localhost:8080/actuator/threaddump |
| **/heapdump** | Dump de la mémoire heap | http://localhost:8080/actuator/heapdump |

#### Exemples d'utilisation :

**Vérifier la santé de l'API** :
```bash
curl http://localhost:8080/actuator/health
```

**Voir une métrique spécifique** :
```bash
curl http://localhost:8080/actuator/metrics/jvm.memory.used
```

**Lister toutes les métriques disponibles** :
```bash
curl http://localhost:8080/actuator/metrics
```

#### Health Check personnalisé :

L'application inclut un health indicator personnalisé qui vérifie :
- La connexion à la base de données
- Le nombre d'employés dans la base
- L'état général du service

## Spring AOP - Programmation Orientée Aspect

L'application utilise Spring AOP pour implémenter des préoccupations transversales (cross-cutting concerns) de manière déclarative.

### Aspects implémentés

#### 1. LoggingAspect
Enregistre automatiquement l'entrée et la sortie de toutes les méthodes des services et contrôleurs.

**Fonctionnalités** :
- Log avant l'exécution (avec paramètres)
- Log après exécution réussie (avec résultat)
- Log en cas d'exception

**Exemple de logs** :
```
➡️  [EmployeeController] Appel de la méthode: getAllEmployees() avec paramètres: [null, null, null]
✅ [EmployeeController] Méthode getAllEmployees() terminée avec succès. Résultat: ResponseEntity
❌ [EmployeeService] Erreur dans la méthode createEmployee(): DuplicateResourceException - Email déjà utilisé
```

#### 2. PerformanceMonitoringAspect
Mesure automatiquement le temps d'exécution de toutes les méthodes des services et contrôleurs.

**Fonctionnalités** :
- Mesure du temps d'exécution en millisecondes
- Détection des méthodes lentes (> 1000ms)
- Log des performances

**Exemple de logs** :
```
⏱️  [EmployeeService] Performance de getAllEmployees() - Temps d'exécution: 11 ms
⚠️  [EmployeeService] Méthode lente détectée: complexOperation() - Temps d'exécution: 1250 ms
```

#### 3. AuditAspect
Enregistre automatiquement toutes les opérations CRUD dans la base de données pour un audit complet.

**Fonctionnalités** :
- Capture automatique de CREATE, UPDATE, DELETE
- Enregistrement des paramètres et résultats
- Capture de l'adresse IP et User-Agent
- Mesure du temps d'exécution
- Enregistrement des succès et erreurs

**Informations capturées** :
- Action (CREATE, UPDATE, DELETE)
- Type d'entité (Employee)
- ID de l'entité
- Nom de la méthode
- Paramètres passés
- Résultat retourné
- Message d'erreur (si échec)
- Timestamp
- Temps d'exécution
- Succès/Échec
- Adresse IP du client
- User-Agent du client

### API Audit Logs

Les logs d'audit peuvent être consultés via l'API REST.

**Base URL** : `http://localhost:8080/api/audit-logs`

#### Endpoints disponibles :

| Endpoint | Méthode | Description |
|----------|---------|-------------|
| `/api/audit-logs` | GET | Récupérer tous les logs d'audit |
| `/api/audit-logs/recent` | GET | Récupérer les 100 derniers logs |
| `/api/audit-logs/{id}` | GET | Récupérer un log spécifique |
| `/api/audit-logs/entity/{type}/{id}` | GET | Logs pour une entité spécifique |
| `/api/audit-logs/action/{action}` | GET | Logs par type d'action |
| `/api/audit-logs/entity-type/{type}` | GET | Logs par type d'entité |
| `/api/audit-logs/date-range` | GET | Logs dans une plage de dates |
| `/api/audit-logs/failed` | GET | Logs des opérations échouées |
| `/api/audit-logs/count` | GET | Nombre total de logs |

#### Exemples d'utilisation :

**Récupérer les logs récents** :
```bash
curl http://localhost:8080/api/audit-logs/recent
```

**Récupérer l'historique d'un employé** :
```bash
curl http://localhost:8080/api/audit-logs/entity/Employee/1
```

**Récupérer tous les CREATE** :
```bash
curl http://localhost:8080/api/audit-logs/action/CREATE
```

**Récupérer les opérations échouées** :
```bash
curl http://localhost:8080/api/audit-logs/failed
```

**Exemple de réponse** :
```json
{
  "id": 1,
  "action": "CREATE",
  "entityType": "Employee",
  "entityId": 9,
  "methodName": "createEmployee",
  "parameters": "[EmployeeRequestDTO(...)]",
  "result": "EmployeeResponseDTO",
  "errorMessage": null,
  "timestamp": "2025-10-23T21:41:41.752212",
  "executionTime": 9,
  "success": true,
  "ipAddress": "0:0:0:0:0:0:0:1",
  "userAgent": "curl/8.7.1"
}
```

## Endpoints API

### Base URL
```
http://localhost:8080/api/employees
```

### 1. Créer un employé
```http
POST /api/employees
Content-Type: application/json

{
  "firstName": "Jean",
  "lastName": "Dupont",
  "email": "jean.dupont@example.com",
  "phone": "+33 6 12 34 56 78",
  "position": "Développeur",
  "department": "IT",
  "salary": 45000.0,
  "hireDate": "2024-01-15",
  "address": "123 Rue de Paris, 75001 Paris",
  "status": "ACTIVE"
}
```

### 2. Récupérer tous les employés
```http
GET /api/employees
```

### 3. Récupérer un employé par ID
```http
GET /api/employees/{id}
```

### 4. Rechercher par nom
```http
GET /api/employees?search=Jean
```

### 5. Filtrer par statut
```http
GET /api/employees?status=ACTIVE
```

Statuts disponibles: `ACTIVE`, `INACTIVE`, `ON_LEAVE`, `TERMINATED`

### 6. Filtrer par département
```http
GET /api/employees?department=IT
```

### 7. Mettre à jour un employé
```http
PUT /api/employees/{id}
Content-Type: application/json

{
  "firstName": "Jean",
  "lastName": "Dupont",
  "email": "jean.dupont@example.com",
  "phone": "+33 6 12 34 56 78",
  "position": "Développeur Senior",
  "department": "IT",
  "salary": 55000.0,
  "hireDate": "2024-01-15",
  "address": "123 Rue de Paris, 75001 Paris",
  "status": "ACTIVE"
}
```

### 8. Mettre à jour le statut d'un employé
```http
PATCH /api/employees/{id}/status?status=ON_LEAVE
```

### 9. Supprimer un employé
```http
DELETE /api/employees/{id}
```

## Structure du projet

```
src/
├── main/
│   ├── java/io/yorosoft/personal/
│   │   ├── PersonalApplication.java          # Classe principale
│   │   ├── aspect/
│   │   │   ├── LoggingAspect.java            # Aspect de logging
│   │   │   ├── PerformanceMonitoringAspect.java # Aspect de performance
│   │   │   └── AuditAspect.java              # Aspect d'audit
│   │   ├── config/
│   │   │   ├── DataInitializer.java          # Initialisation des données
│   │   │   └── OpenApiConfig.java            # Configuration Swagger
│   │   ├── controller/
│   │   │   ├── EmployeeController.java       # Contrôleur REST employés
│   │   │   └── AuditLogController.java       # Contrôleur REST audit
│   │   ├── dto/
│   │   │   ├── EmployeeRequestDTO.java       # DTO requête
│   │   │   └── EmployeeResponseDTO.java      # DTO réponse
│   │   ├── entity/
│   │   │   ├── Employee.java                 # Entité JPA employé
│   │   │   └── AuditLog.java                 # Entité JPA audit
│   │   ├── exception/
│   │   │   ├── DuplicateResourceException.java
│   │   │   ├── ErrorResponse.java
│   │   │   ├── GlobalExceptionHandler.java   # Gestion globale des erreurs
│   │   │   └── ResourceNotFoundException.java
│   │   ├── repository/
│   │   │   ├── EmployeeRepository.java       # Repository JPA employé
│   │   │   └── AuditLogRepository.java       # Repository JPA audit
│   │   └── service/
│   │       ├── EmployeeService.java          # Logique métier employé
│   │       └── AuditLogService.java          # Logique métier audit
│   └── resources/
│       └── application.properties            # Configuration
└── test/
    └── java/io/yorosoft/personal/
        └── PersonalApplicationTests.java
```

## Modèle de données - Employee

| Champ | Type | Description | Contraintes |
|-------|------|-------------|-------------|
| id | Long | Identifiant unique | Auto-généré |
| firstName | String | Prénom | Obligatoire, max 100 car. |
| lastName | String | Nom | Obligatoire, max 100 car. |
| email | String | Email | Obligatoire, unique, valide |
| phone | String | Téléphone | Max 20 car. |
| position | String | Poste | Obligatoire, max 100 car. |
| department | String | Département | Max 100 car. |
| salary | Double | Salaire | Obligatoire, positif |
| hireDate | LocalDate | Date d'embauche | Obligatoire, passé ou présent |
| address | String | Adresse | Max 500 car. |
| status | Enum | Statut | ACTIVE, INACTIVE, ON_LEAVE, TERMINATED |
| createdAt | LocalDateTime | Date de création | Auto-généré |
| updatedAt | LocalDateTime | Date de modification | Auto-mis à jour |

## Modèle de données - AuditLog

| Champ | Type | Description | Contraintes |
|-------|------|-------------|-------------|
| id | Long | Identifiant unique | Auto-généré |
| action | String | Type d'action | CREATE, UPDATE, DELETE |
| entityType | String | Type d'entité auditée | Ex: Employee |
| entityId | Long | ID de l'entité auditée | |
| methodName | String | Nom de la méthode appelée | Obligatoire |
| parameters | String | Paramètres de la méthode | Max 2000 car. |
| result | String | Résultat retourné | Max 5000 car. |
| errorMessage | String | Message d'erreur | Si échec |
| timestamp | LocalDateTime | Date et heure de l'action | Obligatoire |
| executionTime | Long | Temps d'exécution (ms) | |
| success | Boolean | Succès de l'opération | Obligatoire |
| ipAddress | String | Adresse IP du client | |
| userAgent | String | User-Agent du client | |

## Validation des données

L'API valide automatiquement toutes les entrées :

- Email au format valide
- Salaire positif
- Date d'embauche non future
- Champs obligatoires présents
- Longueurs maximales respectées

Exemple de réponse d'erreur de validation :
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Validation Error",
  "message": "Les données fournies ne sont pas valides",
  "path": "/api/employees",
  "validationErrors": {
    "email": "L'email doit être valide",
    "salary": "Le salaire doit être positif"
  }
}
```

## Gestion des erreurs

L'API retourne des messages d'erreur clairs en français :

- **404 Not Found** : Ressource non trouvée
- **409 Conflict** : Email déjà utilisé
- **400 Bad Request** : Validation échouée
- **500 Internal Server Error** : Erreur serveur

## Données de test

Au démarrage, 8 employés sont créés automatiquement :

1. Jean Dupont - Développeur Senior (IT)
2. Marie Martin - Chef de Projet (Management)
3. Pierre Bernard - Designer UX/UI (Design)
4. Sophie Dubois - Responsable RH (Ressources Humaines)
5. Luc Moreau - Développeur Junior (IT)
6. Claire Petit - Analyste Financier (Finance) - EN CONGÉ
7. Thomas Rousseau - Développeur Full Stack (IT)
8. Emma Laurent - Responsable Marketing (Marketing)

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

## Exécution du JAR

```bash
java -jar target/personal-0.0.1-SNAPSHOT.jar
```

## Développement futur

Améliorations possibles :
- Authentification JWT avec Spring Security
- Pagination des résultats
- Export des données (CSV, Excel)
- Upload de photos d'employés
- Gestion des congés et absences
- Tableaux de bord et statistiques
- Notifications par email
- Base de données PostgreSQL/MySQL pour production
- Tests unitaires et d'intégration complets
- Docker containerization
- CI/CD avec GitHub Actions
- Rétention et archivage automatique des logs d'audit

## Auteur

YoroSoft - API de gestion du personnel

## License

Ce projet est open source.
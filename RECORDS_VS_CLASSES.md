# Records vs Classes pour les DTOs

## 📌 Recommandation

**Utilisez des Records pour vos DTOs** (Java 14+) !

## 🆚 Comparaison Directe

### ✅ Record (Moderne - Recommandé)

```java
public record EmployeeResponseDTO(
    Long id,
    String firstName,
    String lastName,
    String email,
    EmployeeStatus status
) {
}
```

**Lignes de code : 7**

### ❌ Classe avec Lombok (Ancien style)

```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private EmployeeStatus status;
}
```

**Lignes de code : 10** (+ dépendance Lombok)

### ❌ Classe Pure Java (Sans Lombok)

```java
public class EmployeeResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private EmployeeStatus status;

    public EmployeeResponseDTO() {}

    public EmployeeResponseDTO(Long id, String firstName, String lastName,
                                String email, EmployeeStatus status) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public EmployeeStatus getStatus() { return status; }
    public void setStatus(EmployeeStatus status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeResponseDTO that = (EmployeeResponseDTO) o;
        return Objects.equals(id, that.id) &&
               Objects.equals(firstName, that.firstName) &&
               Objects.equals(lastName, that.lastName) &&
               Objects.equals(email, that.email) &&
               Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, email, status);
    }

    @Override
    public String toString() {
        return "EmployeeResponseDTO{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", status=" + status +
                '}';
    }
}
```

**Lignes de code : 60+**

---

## ✅ Avantages des Records

### 1. Concision
- **7 lignes** au lieu de 60+
- Moins de boilerplate
- Code plus lisible

### 2. Immutabilité par Défaut
```java
public record EmployeeDTO(String name, String email) {}

// Impossible de modifier après création
EmployeeDTO dto = new EmployeeDTO("John", "john@example.com");
// dto.setName("Jane");  ❌ Erreur de compilation
```

**Avantages** :
- ✅ Thread-safe
- ✅ Pas d'effets de bord
- ✅ Plus sûr dans les collections

### 3. Génération Automatique
Le compilateur génère automatiquement :
- ✅ Constructeur avec tous les champs
- ✅ Accesseurs : `firstName()`, `lastName()`, etc. (pas `getFirstName()`)
- ✅ `equals()` et `hashCode()`
- ✅ `toString()`

### 4. Compatibilité avec Bean Validation
```java
public record EmployeeRequestDTO(
    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 100)
    String firstName,

    @Email(message = "Email invalide")
    String email,

    @Positive
    Double salary
) {
}
```

✅ Les validations fonctionnent parfaitement !

### 5. Constructeurs Personnalisés
```java
public record EmployeeDTO(String firstName, String lastName, String email) {

    // Constructeur compact pour validation
    public EmployeeDTO {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }
        // Normalisation
        firstName = firstName.trim();
        lastName = lastName.trim();
    }

    // Constructeur secondaire
    public EmployeeDTO(String fullName, String email) {
        this(
            fullName.split(" ")[0],
            fullName.split(" ")[1],
            email
        );
    }
}
```

### 6. Méthodes Personnalisées
```java
public record EmployeeDTO(String firstName, String lastName, String email) {

    // Méthode personnalisée
    public String fullName() {
        return firstName + " " + lastName;
    }

    // Méthode statique factory
    public static EmployeeDTO from(Employee employee) {
        return new EmployeeDTO(
            employee.getFirstName(),
            employee.getLastName(),
            employee.getEmail()
        );
    }
}

// Utilisation
EmployeeDTO dto = new EmployeeDTO("John", "Doe", "john@example.com");
String full = dto.fullName();  // "John Doe"
```

---

## ⚠️ Différences Importantes : Accesseurs

### 🔴 ATTENTION - Records vs Classes

#### Classe (avec getters)
```java
public class EmployeeDTO {
    private String firstName;

    public String getFirstName() {  // ← Préfixe "get"
        return firstName;
    }
}

// Utilisation
dto.getFirstName();  // ← avec "get"
```

#### Record (sans get)
```java
public record EmployeeDTO(String firstName) {}

// Utilisation
dto.firstName();  // ← PAS de "get", juste le nom du champ
```

### Impact sur les Mappers

```java
// ❌ ANCIEN (avec classe)
employee.setFirstName(dto.getFirstName());
employee.setLastName(dto.getLastName());

// ✅ NOUVEAU (avec record)
employee.setFirstName(dto.firstName());
employee.setLastName(dto.lastName());
```

### Compatibilité Jackson (JSON)

Jackson (utilisé par Spring) fonctionne **parfaitement** avec les Records :

```java
public record EmployeeDTO(String firstName, String email) {}

// Sérialisation JSON
{
  "firstName": "John",
  "email": "john@example.com"
}
```

✅ Pas de configuration nécessaire !

---

## 📊 Cas d'Usage

### ✅ Utilisez Records Pour

#### 1. DTOs Request
```java
public record CreateEmployeeRequest(
    @NotBlank String firstName,
    @NotBlank String lastName,
    @Email String email,
    @Positive Double salary
) {
}
```

#### 2. DTOs Response
```java
public record EmployeeResponse(
    Long id,
    String firstName,
    String lastName,
    String email,
    EmployeeStatus status,
    LocalDateTime createdAt
) {
}
```

#### 3. DTOs de Recherche
```java
public record SearchCriteria(
    String search,
    EmployeeStatus status,
    String department,
    Integer page,
    Integer size
) {
    // Valeurs par défaut via constructeur secondaire
    public SearchCriteria(String search) {
        this(search, null, null, 0, 20);
    }
}
```

#### 4. DTOs d'Erreur
```java
public record ErrorResponse(
    LocalDateTime timestamp,
    int status,
    String error,
    String message,
    String path,
    Map<String, String> validationErrors
) {
    // Constructeur sans validationErrors
    public ErrorResponse(LocalDateTime timestamp, int status,
                         String error, String message, String path) {
        this(timestamp, status, error, message, path, null);
    }
}
```

#### 5. DTOs de Pagination
```java
public record PageResponse<T>(
    List<T> content,
    int page,
    int size,
    long totalElements,
    int totalPages,
    boolean hasNext
) {
}
```

### ⚠️ Utilisez Classes Pour

#### 1. DTOs avec Héritage
```java
// Impossible avec Records (pas d'héritage)
public abstract class PersonDTO {
    private String firstName;
    private String lastName;
}

public class EmployeeDTO extends PersonDTO {
    private String position;
}
```

#### 2. DTOs avec Mutabilité Obligatoire
```java
// Si vraiment nécessaire (rare pour DTOs)
public class MutableDTO {
    private String value;

    public void setValue(String value) {
        this.value = value;
    }
}
```

#### 3. DTOs avec Logique Complexe
```java
// Si le DTO contient beaucoup de logique métier (anti-pattern)
public class ComplexDTO {
    private String field1;
    private String field2;

    public void validate() {
        // Logique complexe
    }

    public void transform() {
        // Transformation complexe
    }
}
```

---

## 🎯 Migration de Classes vers Records

### Étape 1 : Identifier les DTOs

Cherchez les classes avec :
- `@Data` de Lombok
- Seulement des champs (pas de logique métier)
- Pas d'héritage

### Étape 2 : Convertir

**Avant** :
```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    private Long id;
    private String name;
}
```

**Après** :
```java
public record EmployeeDTO(
    Long id,
    String name
) {
}
```

### Étape 3 : Mettre à jour les Accesseurs

**Avant** :
```java
dto.getName()
```

**Après** :
```java
dto.name()
```

### Étape 4 : Vérifier les Mappers

Assurez-vous que tous les mappers utilisent les nouveaux accesseurs.

---

## 📈 Performance

### Records
- ✅ **Plus rapides** : Pas de boxing/unboxing inutile
- ✅ **Moins de mémoire** : Optimisations du compilateur
- ✅ **Meilleur JIT** : Optimisations spécifiques

### Classes
- ⚠️ Légèrement plus lent
- ⚠️ Plus de mémoire (surtout sans Lombok)

**Différence** : Négligeable pour la plupart des applications, mais les Records sont légèrement plus performants.

---

## 🎓 Bonnes Pratiques

### ✅ DO

1. **Utilisez Records pour tous les nouveaux DTOs**
```java
public record UserDTO(Long id, String username, String email) {}
```

2. **Ajoutez de la documentation**
```java
/**
 * DTO représentant un employé pour les réponses API
 */
public record EmployeeResponse(
    Long id,
    String firstName,
    String lastName
) {
}
```

3. **Utilisez la validation Bean Validation**
```java
public record CreateUserRequest(
    @NotBlank @Size(min = 3, max = 50) String username,
    @Email String email
) {
}
```

4. **Créez des constructeurs secondaires si nécessaire**
```java
public record Point(int x, int y) {
    public Point(int value) {
        this(value, value);  // Point carré
    }
}
```

### ❌ DON'T

1. **Ne pas essayer de rendre mutable**
```java
// ❌ Impossible et mauvaise idée
public record BadDTO(String name) {
    public void setName(String name) {  // ❌ Erreur
        this.name = name;
    }
}
```

2. **Ne pas utiliser pour des entités JPA**
```java
// ❌ NE PAS FAIRE
@Entity
public record Employee(...) {}  // Records sont immutables, JPA a besoin de mutabilité
```

3. **Ne pas surcharger de logique métier**
```java
// ❌ Logique métier dans le domaine, pas dans les DTOs
public record EmployeeDTO(...) {
    public void calculateBonus() {  // ❌ Mauvaise pratique
        // Logique métier...
    }
}
```

---

## 🏆 Conclusion

### Pour les DTOs : **Records = Choix par Défaut**

**Avantages** :
- ✅ Code concis (90% moins de code)
- ✅ Immutabilité (sécurité)
- ✅ Thread-safe
- ✅ Compatible Jackson/Spring
- ✅ Validation Bean Validation
- ✅ Performance légèrement meilleure

**Seul inconvénient** :
- ❌ Pas d'héritage (rarement nécessaire pour les DTOs)

**Verdict** : Utilisez Records pour 95% de vos DTOs !

package io.yorosoft.personal.infrastructure.config;

import io.yorosoft.personal.domain.model.Employee;
import io.yorosoft.personal.domain.model.EmployeeStatus;
import io.yorosoft.personal.domain.port.in.CreateEmployeeUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Initialisation des données de test
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    private final CreateEmployeeUseCase createEmployeeUseCase;

    public DataInitializer(CreateEmployeeUseCase createEmployeeUseCase) {
        this.createEmployeeUseCase = createEmployeeUseCase;
    }

    @Override
    public void run(String... args) {
        logger.info("🔧 Initialisation des données de test...");

        createEmployee("Jean", "Dupont", "jean.dupont@example.com", "+33 6 12 34 56 78",
                "Développeur Senior", "IT", 55000.0, LocalDate.of(2020, 1, 15),
                "123 Rue de Paris, 75001 Paris", EmployeeStatus.ACTIVE);

        createEmployee("Marie", "Martin", "marie.martin@example.com", "+33 6 23 45 67 89",
                "Chef de Projet", "Management", 65000.0, LocalDate.of(2019, 3, 20),
                "456 Avenue des Champs, 75008 Paris", EmployeeStatus.ACTIVE);

        createEmployee("Pierre", "Bernard", "pierre.bernard@example.com", "+33 6 34 56 78 90",
                "Designer UX/UI", "Design", 48000.0, LocalDate.of(2021, 6, 10),
                "789 Boulevard Saint-Germain, 75006 Paris", EmployeeStatus.ACTIVE);

        createEmployee("Sophie", "Dubois", "sophie.dubois@example.com", "+33 6 45 67 89 01",
                "Responsable RH", "Ressources Humaines", 58000.0, LocalDate.of(2018, 9, 5),
                "321 Rue de Rivoli, 75004 Paris", EmployeeStatus.ACTIVE);

        createEmployee("Luc", "Moreau", "luc.moreau@example.com", "+33 6 56 78 90 12",
                "Développeur Junior", "IT", 38000.0, LocalDate.of(2023, 2, 1),
                "654 Rue du Faubourg, 75010 Paris", EmployeeStatus.ACTIVE);

        createEmployee("Claire", "Petit", "claire.petit@example.com", "+33 6 67 89 01 23",
                "Analyste Financier", "Finance", 52000.0, LocalDate.of(2020, 11, 15),
                "987 Avenue Montaigne, 75016 Paris", EmployeeStatus.ON_LEAVE);

        createEmployee("Thomas", "Rousseau", "thomas.rousseau@example.com", "+33 6 78 90 12 34",
                "Développeur Full Stack", "IT", 50000.0, LocalDate.of(2021, 4, 20),
                "147 Rue La Fayette, 75009 Paris", EmployeeStatus.ACTIVE);

        createEmployee("Emma", "Laurent", "emma.laurent@example.com", "+33 6 89 01 23 45",
                "Responsable Marketing", "Marketing", 60000.0, LocalDate.of(2019, 7, 10),
                "258 Boulevard Haussmann, 75008 Paris", EmployeeStatus.ACTIVE);

        logger.info("✅ 8 employés créés avec succès!");
    }

    private void createEmployee(String firstName, String lastName, String email, String phone,
                                 String position, String department, Double salary, LocalDate hireDate,
                                 String address, EmployeeStatus status) {
        Employee employee = new Employee();
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setEmail(email);
        employee.setPhone(phone);
        employee.setPosition(position);
        employee.setDepartment(department);
        employee.setSalary(salary);
        employee.setHireDate(hireDate);
        employee.setAddress(address);
        employee.setStatus(status);

        createEmployeeUseCase.createEmployee(employee);
    }
}

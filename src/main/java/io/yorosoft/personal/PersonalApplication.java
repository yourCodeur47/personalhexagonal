package io.yorosoft.personal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application
 * API de Gestion du Personnel - Architecture Hexagonale
 *
 * Architecture :
 * - domain/ : Cœur métier (entités, ports, exceptions)
 * - application/ : Services applicatifs (implémentation des use cases)
 * - infrastructure/ : Adapters (REST, persistence, AOP, config)
 */
@SpringBootApplication
public class PersonalApplication {

    public static void main(String[] args) {
        SpringApplication.run(PersonalApplication.class, args);
    }
}

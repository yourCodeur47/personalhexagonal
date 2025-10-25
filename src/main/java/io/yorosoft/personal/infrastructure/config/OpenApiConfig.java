package io.yorosoft.personal.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration OpenAPI/Swagger
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestion du Personnel")
                        .version("1.0")
                        .description("API REST Spring Boot pour la gestion du personnel - Architecture Hexagonale")
                        .contact(new Contact()
                                .name("YoroSoft")
                                .email("contact@yorosoft.io")));
    }
}

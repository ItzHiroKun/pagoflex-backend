package com.pagoflex.pagoflex_backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/** Documentación OpenAPI/Swagger del microservicio PagoFlex. */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI pagoFlexOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("PagoFlex - Microservicio de Compromisos")
                        .description("API REST consumida por la app móvil AppPagoFlex (Grupo 36).")
                        .version("1.0.0")
                        .contact(new Contact().name("Grupo 36")))
                .servers(List.of(new Server().url("http://localhost:8080").description("Local")));
    }
}

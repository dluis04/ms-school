package com.schoolapp.infrastructure.web.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI configuration for Swagger documentation.
 */
@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("School App API - Academic Report MVP")
                .version("1.0.0")
                .description("This API provides endpoints for parents to view their child's current academic report, past academic history, and messages from the school.")
                .contact(new Contact()
                    .name("School App Team")
                    .email("support@schoolapp.edu"))
            )
            .servers(List.of(
                new Server()
                    .url("http://localhost:8080/api/v1")
                    .description("Local Development API"),
                new Server()
                    .url("https://api.schoolapp.edu/v1")
                    .description("Production API")
            ))
            .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
            .components(new Components()
                .addSecuritySchemes("bearerAuth", new SecurityScheme()
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .bearerFormat("JWT")
                    .description("Use JWT Bearer authentication. Provide the token in the `Authorization` header using the format: `Bearer <your_token_here>`")
                )
            );
    }
} 
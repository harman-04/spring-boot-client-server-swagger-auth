// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.example.spring_swagger_config".
package com.example.spring_swagger_config;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;   // Enum for different security scheme types (HTTP, API Key, OAuth2).
import io.swagger.v3.oas.annotations.security.SecurityScheme;    // Annotation to define a security scheme (e.g., JWT bearer).
import io.swagger.v3.oas.models.Components;                      // Represents reusable components in OpenAPI (schemas, security, etc.).
import io.swagger.v3.oas.models.OpenAPI;                         // Main OpenAPI object → holds API metadata and configuration.
import io.swagger.v3.oas.models.info.Info;                       // Provides API information (title, description, version).
import org.springframework.context.annotation.Bean;              // Marks a method as a Spring bean provider.
import org.springframework.context.annotation.Configuration;     // Marks this class as a Spring configuration class.

// @Configuration → Marks this class as a Spring configuration bean.
// Spring Boot will automatically load it at startup.
@Configuration

// @SecurityScheme → Defines a security scheme for Swagger/OpenAPI documentation.
// Here we configure JWT Bearer Authentication:
// - name = "bearerAuth" → The name used in Swagger UI to reference this scheme.
// - type = SecuritySchemeType.HTTP → Defines HTTP authentication.
// - bearerFormat = "JWT" → Specifies that the token format is JWT (JSON Web Token).
// - scheme = "bearer" → Indicates Bearer Token authentication (Authorization: Bearer <token>).
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer"
)
public class SwaggerConfig {

    // @Bean → Marks this method as a Spring bean.
    // It provides a custom OpenAPI configuration object.
    @Bean
    public OpenAPI customOpenApi() {
        return new OpenAPI()
                // Components → Placeholder for reusable objects (schemas, security, etc.).
                .components(new Components())

                // Info → Provides metadata about the API.
                // Title: "Sample Swagger API Documentation"
                // Description: Explains what the API does.
                .info(new Info()
                        .title("Sample Swagger API Documentation")
                        .description("This document provides API details for a sample Spring Boot Project")
                );
    }
}
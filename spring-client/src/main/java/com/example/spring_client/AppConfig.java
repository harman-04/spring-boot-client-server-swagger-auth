// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.example.spring_client".
package com.example.spring_client;

import org.springframework.context.annotation.Bean;          // @Bean → Marks a method as a Spring bean provider.
import org.springframework.context.annotation.Configuration; // @Configuration → Marks this class as a Spring configuration class.
import org.springframework.web.client.RestTemplate;        // RestTemplate → Used to make HTTP requests to other services.

// @Configuration → Marks this class as a Spring configuration class.
// Spring Boot will automatically load it at startup.
// Classes annotated with @Configuration are used to define beans (objects managed by Spring).
@Configuration
public class AppConfig {

    // @Bean → Marks this method as a Spring bean.
    // This tells Spring Boot: "Create and manage a RestTemplate object in the application context."
    //
    // RestTemplate → A Spring utility class for making REST API calls.
    // It can send GET, POST, PUT, DELETE requests to external services.
    //
    // Once registered as a bean, RestTemplate can be injected into other classes
    // (like HelloWorldClient) using constructor injection.
    @Bean
    public RestTemplate restTemplate() {
        // Creates a new RestTemplate instance.
        return new RestTemplate();
    }
}
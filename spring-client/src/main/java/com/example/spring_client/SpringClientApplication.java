// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.example.spring_client".
package com.example.spring_client;

import org.springframework.boot.CommandLineRunner;             // CommandLineRunner → Allows running code after the app starts.
import org.springframework.boot.SpringApplication;           // Provides a way to launch the Spring Boot application.
import org.springframework.boot.autoconfigure.SpringBootApplication; // Marks this class as the main Spring Boot app.
import org.springframework.context.annotation.Bean;          // @Bean → Registers a method as a Spring bean.

// @SpringBootApplication → This is a special annotation that combines three important features:
// 1. @Configuration → Allows defining beans and configuration inside this class.
// 2. @EnableAutoConfiguration → Automatically configures Spring Boot based on dependencies (e.g., Web, RestTemplate).
// 3. @ComponentScan → Automatically scans the package and sub-packages for Spring components (@Service, @Controller, etc.).
//
// In short: It tells Spring Boot "This is the main application class, start everything from here."
@SpringBootApplication
public class SpringClientApplication {

    // main() method → Entry point of the Spring Boot application.
    // When you run this method, Spring Boot starts:
    // - Creates an application context (Spring container).
    // - Configures beans (like RestTemplate from AppConfig).
    // - Starts the application lifecycle.
    public static void main(String[] args) {
        SpringApplication.run(SpringClientApplication.class, args);
    }

    // ================================
    // CommandLineRunner Bean
    // ================================
    // @Bean → Registers this method as a Spring bean.
    // CommandLineRunner → Runs code immediately after the application starts.
    //
    // Here, we inject HelloWorldClient (which uses RestTemplate to call another service).
    // When the app starts, this runner will:
    // 1. Call helloWorldClient.getHelloWorld()
    // 2. Print the response from the external API to the console.
    @Bean
    CommandLineRunner run(HelloWorldClient helloWorldClient) {
        return args -> {
            // Call the external API via HelloWorldClient
            String response = helloWorldClient.getHelloWorld();

            // Print the response to the console
            System.out.println("Response from API: " + response);
        };
    }
}
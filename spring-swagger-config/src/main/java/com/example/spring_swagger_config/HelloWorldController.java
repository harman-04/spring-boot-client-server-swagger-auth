// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.example.spring_swagger_config".
package com.example.spring_swagger_config;

import org.springframework.web.bind.annotation.GetMapping;     // Annotation for mapping HTTP GET requests.
import org.springframework.web.bind.annotation.RequestMapping; // Annotation for base URL mapping.
import org.springframework.web.bind.annotation.RestController; // Marks this class as a REST controller.

// @RestController → Marks this class as a REST controller.
// It tells Spring Boot: "This class will handle HTTP requests and return JSON/text responses."
@RestController

// @RequestMapping("/api") → Base URL for all endpoints in this controller.
// Example: http://localhost:8080/api
@RequestMapping("/api")
public class HelloWorldController {

    // ================================
    // Endpoint: GET /api/hello
    // ================================
    // @GetMapping("/hello") → Maps HTTP GET requests to this method.
    // Example: GET http://localhost:8080/api/hello
    //
    // Return type: String → The response will be plain text ("Hello World").
    // In Swagger UI, this endpoint will appear under the "/api" group.
    @GetMapping("/hello")
    public String helloWorld() {
        // Returns a simple "Hello World" message.
        // This is often used as a test endpoint to confirm the app is running.
        return "Hello World!";
    }
}
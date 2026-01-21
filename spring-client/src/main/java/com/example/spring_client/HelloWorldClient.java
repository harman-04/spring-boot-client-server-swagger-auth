// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.example.spring_client".
package com.example.spring_client;

import org.springframework.stereotype.Service;       // @Service → Marks this class as a Spring service bean.
import org.springframework.web.client.RestTemplate; // RestTemplate → Used to make HTTP requests to other services.

// @Service → Marks this class as a Spring-managed service bean.
// It can be injected into controllers or other services.
@Service
public class HelloWorldClient {

    // ================================
    // Dependency: RestTemplate
    // ================================
    // RestTemplate → A Spring utility class for making REST API calls.
    // It can send GET, POST, PUT, DELETE requests to external services.
    private final RestTemplate restTemplate;

    // Constructor injection → Spring automatically provides a RestTemplate bean here.
    // This ensures HelloWorldClient can use RestTemplate to make HTTP calls.
    public HelloWorldClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // ================================
    // Method: getHelloWorld()
    // ================================
    // Purpose: Calls another service's endpoint (`http://localhost:8080/api/hello`)
    // and retrieves its response.
    //
    // Steps:
    // 1. Define the URL of the target service.
    // 2. Use restTemplate.getForObject() to send a GET request.
    // 3. Map the response body to a String (since the endpoint returns plain text).
    //
    // Example:
    // If the target service returns "Hello World!",
    // this method will return that string to the caller.
    public String getHelloWorld() {
        String url = "http://localhost:8080/api/hello"; // Target endpoint
        return restTemplate.getForObject(url, String.class); // Perform GET request and return response
    }
}
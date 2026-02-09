package com.example.health;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
/**
 * Entry point for the Health Service Spring Boot application.
 */
public class HealthApplication {
    /**
     * Start the Spring Boot application.
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(HealthApplication.class, args);
    }
}

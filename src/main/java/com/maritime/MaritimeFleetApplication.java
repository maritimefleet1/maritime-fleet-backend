package com.maritime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The entry point of the Spring Boot application.
 * @SpringBootApplication enables Auto-Configuration, Component Scanning, 
 * and identifies this class as a Configuration class.
 */
@SpringBootApplication
public class MaritimeFleetApplication {

    public static void main(String[] args) {
        // This line launches the Spring application context
        SpringApplication.run(MaritimeFleetApplication.class, args);
        
        System.out.println("-------------------------------------------");
        System.out.println("  Vessel Management System is running!     ");
        System.out.println("-------------------------------------------");
    }

}
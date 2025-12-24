package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The heart of the Engineering Tracker system.
 * This class triggers the Spring Context and initializes all components.
 */
@SpringBootApplication
public class EngineeringTrackerApplication {

    public static void main(String[] args) {
        // This starts the entire engine
        SpringApplication.run(EngineeringTrackerApplication.class, args);
        System.out.println("🚀 [System] Engineering Tracker is online and ready!");
    }
}
package org.example.config;

import org.example.repository.PlanRepository;
import org.example.service.MigrationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    private final PlanRepository planRepository;
    private final MigrationService migrationService;

    public DatabaseInitializer(PlanRepository planRepository, MigrationService migrationService) {
        this.planRepository = planRepository;
        this.migrationService = migrationService;
    }

    @Override
    public void run(String... args) {
        if (planRepository.count() == 0) {
            migrationService.executeMigration();
        } else {
            System.out.println("✅ [System] Database is up to date.");
        }
    }
}
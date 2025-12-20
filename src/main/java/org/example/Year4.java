package org.example;

import java.util.HashMap;
import java.util.Map;

public class Year4 implements CareerYear {
    private final Map<String, String> schedule = new HashMap<>();
    private Specialty specialty;

    public Year4() { loadSchedule(); }

    public void setSpecialty(Specialty s) { this.specialty = s; }

    private void loadSchedule() {
        // Months 1-6: Microservices & Docker
        for (int m = 1; m <= 6; m++) {
            schedule.put(m + "-1", "Microservices Architecture Patterns.");
            schedule.put(m + "-3", "Dockerization & Kubernetes Orchestration.");
        }
        // Months 7-12: Cloud & Final Portfolio
        for (int m = 7; m <= 12; m++) {
            schedule.put(m + "-1", "Cloud Providers (AWS/Azure) & CI/CD.");
            schedule.put(m + "-4", "GRADUATION: Senior Portfolio Delivery.");
        }
    }

    @Override
    public String getWeeklyActivity(int m, int w, int d) {
        String base = "YEAR 4 [" + getPhaseName(m) + "]: " + schedule.getOrDefault(m + "-" + w, "System Architecture.");
        return (specialty != null) ? base + "\n" + specialty.getSpecialTopic() : base;
    }

    @Override
    public String getPhaseName(int m) {
        if (m <= 6) return "MICROSERVICES";
        return "CLOUD & DEVOPS";
    }
}
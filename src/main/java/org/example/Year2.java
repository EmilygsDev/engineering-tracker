package org.example;

import java.util.HashMap;
import java.util.Map;

public class Year2 implements CareerYear {
    private final Map<String, String> schedule = new HashMap<>();
    private Specialty specialty;

    public Year2() { loadSchedule(); }

    public void setSpecialty(Specialty s) { this.specialty = s; }

    private void loadSchedule() {
        // Months 1-4: Spring Framework Core
        for (int m = 1; m <= 4; m++) {
            schedule.put(m + "-1", "Dependency Injection & IoC Containers.");
            schedule.put(m + "-2", "Spring Bean Lifecycle & Configuration.");
            schedule.put(m + "-3", "Aspect-Oriented Programming (AOP) basics.");
            schedule.put(m + "-4", "MILESTONE: Core Java-Spring integration.");
        }
        // Months 5-12: Spring Boot & APIs (Simplified for brevity)
        for (int m = 5; m <= 12; m++) {
            schedule.put(m + "-1", "RESTful Controllers & Request Mapping.");
            schedule.put(m + "-2", "Data Persistence with Hibernate/JPA.");
            schedule.put(m + "-4", "MILESTONE: Production-ready API.");
        }
    }

    @Override
    public String getWeeklyActivity(int m, int w, int d) {
        String base = "YEAR 2 [" + getPhaseName(m) + "]: " + schedule.getOrDefault(m + "-" + w, "Standard Spring Training.");
        return (specialty != null) ? base + "\n" + specialty.getSpecialTopic() : base;
    }

    @Override
    public String getPhaseName(int m) {
        if (m <= 4) return "SPRING CORE";
        if (m <= 8) return "WEB & DATA";
        return "TESTING & QUALITY";
    }
}

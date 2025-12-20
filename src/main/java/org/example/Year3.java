package org.example;

import java.util.HashMap;
import java.util.Map;

public class Year3 implements CareerYear {
    private final Map<String, String> schedule = new HashMap<>();
    private Specialty specialty;

    public Year3() { loadSchedule(); }

    public void setSpecialty(Specialty s) { this.specialty = s; }

    private void loadSchedule() {
        // Months 1-4: Frontend (React)
        for (int m = 1; m <= 4; m++) {
            schedule.put(m + "-1", "React.js + TypeScript setup.");
            schedule.put(m + "-3", "State Management (Redux/Context).");
            schedule.put(m + "-4", "MILESTONE: Full Frontend Dashboard.");
        }
        // Months 5-12: SQL & Security
        for (int m = 5; m <= 12; m++) {
            schedule.put(m + "-1", "Advanced SQL & Database Normalization.");
            schedule.put(m + "-3", "Spring Security, JWT & OAuth2.");
            schedule.put(m + "-4", "MILESTONE: Secure Fullstack Application.");
        }
    }

    @Override
    public String getWeeklyActivity(int m, int w, int d) {
        String base = "YEAR 3 [" + getPhaseName(m) + "]: " + schedule.getOrDefault(m + "-" + w, "Fullstack Integration.");
        return (specialty != null) ? base + "\n" + specialty.getSpecialTopic() : base;
    }

    @Override
    public String getPhaseName(int m) {
        if (m <= 4) return "FRONTEND DEVELOPMENT";
        if (m <= 8) return "DATABASE OPTIMIZATION";
        return "CYBERSECURITY";
    }
}
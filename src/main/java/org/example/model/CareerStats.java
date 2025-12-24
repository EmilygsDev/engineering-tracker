package org.example.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "career_stats")
public class CareerStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String skillName;
    private int masteryLevel;
    private boolean isCompleted;
    private LocalDateTime lastReviewDate;

    // Constructor vacío para JPA
    public CareerStats() {}

    // Constructor para inicializar progreso
    public CareerStats(String skillName, int masteryLevel) {
        this.skillName = skillName;
        this.masteryLevel = masteryLevel;
        this.isCompleted = false;
        this.lastReviewDate = LocalDateTime.now();
    }

    // Getters y Setters...
}
package org.example;

// Esto es ABSTRACCIÓN: Definimos el "qué", no el "cómo".
public interface CareerYear {
    String getWeeklyActivity(int month, int week, int day);
    String getPhaseName(int month);
}

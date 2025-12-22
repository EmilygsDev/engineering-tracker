package org.example;

import java.util.List;

/**
 * Modelo para rastrear el progreso real del estudiante.
 */

public record CareerData(
        String studentName,
        String specialty,
        int currentYear,
        int currentMonth,
        int currentDay,
        List<Integer> completedTasks,
        int progresoPorcentaje,      // Integrado de tu referencia
        String deudaTecnicaDetectada // Integrado de tu referencia
) {}
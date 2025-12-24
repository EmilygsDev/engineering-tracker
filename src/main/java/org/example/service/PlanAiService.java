package org.example.service;

import org.example.repository.PlanRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.function.Function;
import java.util.stream.Collectors;

@Configuration
public class PlanAiService {

    private final PlanRepository planRepository;

    // Inyectamos el repositorio para que la IA consulte datos reales
    public PlanAiService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    @Bean
    @Description("Detailed query of the engineering roadmap to provide context on study topics per year and month.")
    public Function<AiRequest, String> getRoadmapContext() {
        return request -> {
            // Transformamos los datos de la DB en un formato que la IA entienda perfectamente
            return planRepository.findAll().stream()
                    .map(p -> String.format("Year: %d | Month: %d | Topic: %s",
                            p.getYear(), p.getMonthNumber(), p.getTopic()))
                    .collect(Collectors.joining("\n"));
        };
    }

    public record AiRequest(String prompt) {}
}
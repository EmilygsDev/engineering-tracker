package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Value;

import java.util.function.Function;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Configuration
public class PlanFunctions {

    @Value("classpath:plan_maestro.json")
    private Resource planMaestro;

    @Bean
    @Description("Consulta el roadmap completo de 4 años para saber qué temas corresponden a cada nivel")
    public Function<MockRequest, String> consultarPlan() {
        return request -> {
            try {
                // Leemos el JSON completo y se lo entregamos a la IA como contexto
                return new String(planMaestro.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                return "Error al leer el archivo del plan maestro.";
            }
        };
    }

    public record MockRequest(String consulta) {}
}

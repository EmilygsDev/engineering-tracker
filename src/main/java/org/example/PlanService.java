package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

@Service
public class PlanService {

    private final ObjectMapper mapper;
    private final String PATH_PROGRESO = "src/main/resources/progreso.json";
    private final String PATH_PLAN = "src/main/resources/plan_maestro.json";

    public PlanService() {
        this.mapper = new ObjectMapper();
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public String obtenerPlanMaestro() {
        try {
            return new String(Files.readAllBytes(Paths.get(PATH_PLAN)));
        } catch (IOException e) {
            return "Error: No se encontró el archivo plan_maestro.json";
        }
    }

    public CareerData leerProgreso() {
        try {
            File file = new File(PATH_PROGRESO);
            if (!file.exists()) {
                return new CareerData("Sony", "Software Engineer", 1, 1, 1, List.of(), 0, "N/A");
            }
            return mapper.readValue(file, CareerData.class);
        } catch (IOException e) {
            return new CareerData("Error", "N/A", 0, 0, 0, List.of(), 0, "Error de lectura");
        }
    }
}
package org.example.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.PlanContent;
import org.example.repository.PlanRepository;
import org.springframework.stereotype.Service;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class MigrationService {

    private final PlanRepository planRepository;

    public MigrationService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public void executeMigration() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(new File("src/main/resources/plan_maestro.json"));
            JsonNode schedule = root.get("cronograma");
            List<PlanContent> listToSave = new ArrayList<>();

            schedule.fields().forEachRemaining(yearEntry -> {
                int year = Integer.parseInt(yearEntry.getKey());

                yearEntry.getValue().fields().forEachRemaining(monthEntry -> {
                    // Extracting "1" from "mes_1_..."
                    int monthNum = Integer.parseInt(monthEntry.getKey().split("_")[1]);
                    String monthTheme = monthEntry.getKey();

                    monthEntry.getValue().fields().forEachRemaining(weekEntry -> {
                        String weekName = weekEntry.getKey();

                        weekEntry.getValue().fields().forEachRemaining(dayEntry -> {
                            PlanContent content = new PlanContent(
                                    year,
                                    monthNum,
                                    monthTheme,
                                    weekName,
                                    dayEntry.getKey(),
                                    dayEntry.getValue().asText()
                            );
                            listToSave.add(content);
                        });
                    });
                });
            });

            planRepository.saveAll(listToSave);
            System.out.println("🚀 [Migration] Success! Records imported: " + listToSave.size());
        } catch (Exception e) {
            System.err.println("❌ [Migration] Error: " + e.getMessage());
        }
    }
}
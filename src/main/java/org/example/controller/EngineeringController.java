package org.example.controller;

import org.example.service.PlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/engineering")
public class EngineeringController {

    private final PlanService planService;

    public EngineeringController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping("/topic")
    public ResponseEntity<String> getDailyTopic(
            @RequestParam int year,
            @RequestParam int month,
            @RequestParam String week,
            @RequestParam String day) {
        return ResponseEntity.ok(planService.getTopicByDate(year, month, week, day));
    }
}
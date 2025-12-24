package org.example.service;

import org.example.model.PlanContent;
import org.example.repository.PlanRepository;
import org.springframework.stereotype.Service;

@Service
public class PlanService {

    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public String getTopicByDate(int year, int month, String week, String day) {
        return planRepository.findByYearAndMonthNumberAndWeekAndDay(year, month, week, day)
                .map(PlanContent::getTopic)
                .orElse("Topic not found for the selected date.");
    }
}



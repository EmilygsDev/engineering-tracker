package org.example.repository;

import org.example.model.PlanContent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PlanRepository extends JpaRepository<PlanContent, Long> {
    Optional<PlanContent> findByYearAndMonthNumberAndWeekAndDay(int year, int monthNumber, String week, String day);
}

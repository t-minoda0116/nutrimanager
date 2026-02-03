package com.example.nutrimanager.repository;

import com.example.nutrimanager.model.Food;
import com.example.nutrimanager.model.MealRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MealRecordRepository extends JpaRepository<MealRecord, Long> {
    List<MealRecord> findByUserIdAndMealDate(Long userId, LocalDate mealDate);
}

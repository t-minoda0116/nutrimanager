package com.example.nutrimanager.repository;

import com.example.nutrimanager.model.MealItem;
import com.example.nutrimanager.model.MealRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MealItemRepository extends JpaRepository<MealItem, Long> {}

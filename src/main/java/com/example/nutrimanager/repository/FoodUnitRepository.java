package com.example.nutrimanager.repository;

import com.example.nutrimanager.model.Food;
import com.example.nutrimanager.model.FoodUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodUnitRepository extends JpaRepository<FoodUnit, Long> {}

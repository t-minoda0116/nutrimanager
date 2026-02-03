package com.example.nutrimanager.repository;

import com.example.nutrimanager.model.Food;
import com.example.nutrimanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodRepository extends JpaRepository<Food, Long> {}

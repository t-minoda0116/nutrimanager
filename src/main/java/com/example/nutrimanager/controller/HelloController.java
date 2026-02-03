package com.example.nutrimanager.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class HelloController{
    @GetMapping("/{userId}")
    public List<Map<String, Object>> getMealsByUser(@PathVariable Long userId) {

        // 仮データを作成
        Map<String, Object> meal1 = new HashMap<>();
        meal1.put("id", 1);
        meal1.put("mealType", "BREAKFAST");
        meal1.put("totalCalories", 520);
        meal1.put("createdAt", "2025-10-18T08:00:00");

        Map<String, Object> meal2 = new HashMap<>();
        meal2.put("id", 2);
        meal2.put("mealType", "LUNCH");
        meal2.put("totalCalories", 750);
        meal2.put("createdAt", "2025-10-18T12:30:00");

        // リストにまとめて返す
        return Arrays.asList(meal1, meal2);
    }
}

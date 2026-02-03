package com.example.nutrimanager.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@Entity
@Table(name = "t_meal_record")
public class MealRecord {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long mealRecordId;
    private long userId;
    private int mealTypeId;
    private LocalDate mealDate;

    @OneToMany(mappedBy = "mealRecord")
    private List<MealItem> mealItems = new ArrayList<>();
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}


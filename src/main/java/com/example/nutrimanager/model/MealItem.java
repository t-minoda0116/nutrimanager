package com.example.nutrimanager.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@Entity
@Table(name = "t_meal_item")
public class MealItem {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long mealItemId;

    @ManyToOne
    @JoinColumn(name = "meal_record_id")
    private MealRecord mealRecord;

    @ManyToOne
    @JoinColumn(name = "food_id")
    private Food food;

    private BigDecimal quantity;
    private long unit;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}


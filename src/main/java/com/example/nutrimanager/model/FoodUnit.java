package com.example.nutrimanager.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "m_food_unit")
public class FoodUnit {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long unitId;
    private String unitName;
    private long displayOrder;

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}


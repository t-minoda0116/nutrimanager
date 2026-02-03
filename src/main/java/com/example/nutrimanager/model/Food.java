package com.example.nutrimanager.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "m_food")
public class Food {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long foodId;

    private String foodName;
    private long defaultUnitId1;
    private BigDecimal defaultQuantity1;
    private BigDecimal caloriesPerUnit1;
    private BigDecimal proteinPerUnit1;
    private BigDecimal fatPerUnit1;
    private BigDecimal carbPerUnit1;
    private BigDecimal defaultQuantity2;
    private BigDecimal caloriesPerUnit2;
    private BigDecimal proteinPerUnit2;
    private BigDecimal fatPerUnit2;
    private BigDecimal carbPerUnit2;
    private BigDecimal defaultQuantity3;
    private BigDecimal caloriesPerUnit3;
    private BigDecimal proteinPerUnit3;
    private BigDecimal fatPerUnit3;
    private BigDecimal carbPerUnit3;

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}


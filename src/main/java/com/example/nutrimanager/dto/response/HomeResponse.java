package com.example.nutrimanager.dto.response;

import com.example.nutrimanager.model.Food;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class HomeResponse {
    private long userId;
    private LocalDate mealDate;
    private List<MealRecordResponse> mealRecords;

    public HomeResponse(long userId, LocalDate mealDate, List<MealRecordResponse> mealRecords){
        this.userId = userId;
        this.mealDate = mealDate;
        this.mealRecords = mealRecords;
    }

    @Data
    public static class MealRecordResponse {
        private int mealTypeId;
        private List<MealItemResponse> mealItems;

        public MealRecordResponse(int mealType, List<MealItemResponse> mealItems){
            this.mealTypeId = mealType;
            this.mealItems = mealItems;
        }

        @Data
        public static class MealItemResponse {
            private long mealItemId;
            private String food;


            public MealItemResponse(long mealItemId, String food){
                this.mealItemId = mealItemId;
                this.food = food;
            }
        }
    }

}

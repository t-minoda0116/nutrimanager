package com.example.nutrimanager.service;

import com.example.nutrimanager.dto.request.HomeRequest;
import com.example.nutrimanager.dto.response.HomeResponse;
import com.example.nutrimanager.model.MealItem;
import com.example.nutrimanager.model.MealRecord;
import com.example.nutrimanager.repository.MealRecordRepository;
import com.example.nutrimanager.repository.UserRepository;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class HomeService {
    private final MealRecordRepository mealRecordRepository;

    public HomeService(MealRecordRepository mealRecordRepository) {
        this.mealRecordRepository = mealRecordRepository;
    }


    public HomeResponse getHomeData(long userId, LocalDate date) {
        List<MealRecord> mealRecords = mealRecordRepository.findByUserIdAndMealDate(userId, date);

        List<HomeResponse.MealRecordResponse> recordResponses = new ArrayList<>();

        for(MealRecord record : mealRecords) {
            List<HomeResponse.MealRecordResponse.MealItemResponse> items = new ArrayList<>();
            for(MealItem item : record.getMealItems()) {
                items.add(new HomeResponse.MealRecordResponse.MealItemResponse(
                        item.getMealItemId(),
                        item.getFood().getFoodName()
                ));
            }
            HomeResponse.MealRecordResponse recordResponse = new HomeResponse.MealRecordResponse(
                    record.getMealTypeId(),
                    items
            );
            recordResponses.add(recordResponse);
        }
        HomeResponse response = new HomeResponse(userId, date, recordResponses);
        return response;
    }
}

package com.example.nutrimanager.controller;

import com.example.nutrimanager.dto.request.HomeRequest;
import com.example.nutrimanager.dto.response.HomeResponse;
import com.example.nutrimanager.model.MealRecord;
import com.example.nutrimanager.service.HomeService;
import org.springframework.cglib.core.Local;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/home")
public class HomeController {
    private final HomeService homeService;

    public HomeController(HomeService homeService) {
        this.homeService = homeService;
    }

    @GetMapping
    public HomeResponse getHomeData(@RequestParam Long userId,
                                        @RequestParam(name = "date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
//        return homeService.getHomeData(userId, date);
//        HomeResponse response = new HomeResponse();
        HomeResponse response = homeService.getHomeData(userId, date);
        System.out.println(date);
        System.out.println(date.getClass());

//        return response;
        return response;
    }

//    @PostMapping
//    public HomeResponse createHomeData(@RequestBody HomeRequest request){
//        return homeService.getHomeData(userId, date);
//        HomeResponse response = new HomeResponse();
//
//        long requestUserId = request.getUserId();
//
//        response.setUserId(requestUserId);
//
//        return response;
//    }
}

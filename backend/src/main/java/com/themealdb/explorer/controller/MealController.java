package com.themealdb.explorer.controller;

import com.themealdb.explorer.service.MealService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/meals")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MealController {

    private final MealService mealService;

    @GetMapping("/search/{name}")
    public String searchMeal(@PathVariable String name) {
        return mealService.searchMeal(name);
    }

    @GetMapping("/categories")
    public String getCategories() {
        return mealService.getCategories();
    }

    @GetMapping("/random")
    public String getRandomMeal() {
        return mealService.getRandomMeal();
    }
}
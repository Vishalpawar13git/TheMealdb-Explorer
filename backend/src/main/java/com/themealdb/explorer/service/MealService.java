package com.themealdb.explorer.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MealService {

    private static final String BASE_URL =
            "https://www.themealdb.com/api/json/v1/1";

    private final RestTemplate restTemplate = new RestTemplate();

    @Cacheable("search")
    public String searchMeal(String name) {
        return restTemplate.getForObject(
                BASE_URL + "/search.php?s=" + name,
                String.class
        );
    }

    @Cacheable("categories")
    public String getCategories() {
        return restTemplate.getForObject(
                BASE_URL + "/categories.php",
                String.class
        );
    }

    @Cacheable("random")
    public String getRandomMeal() {
        return restTemplate.getForObject(
                BASE_URL + "/random.php",
                String.class
        );
    }
}
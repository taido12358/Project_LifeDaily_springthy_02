package com.taido.lifedaily.DTO.User.Calorie;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MealCateDTO {
    private Integer id;
    private String name;
    private List<FoodDTO> foods;

    public Integer getTotalCalories() {
        Integer totalCalories = 0;
        for (FoodDTO food : foods) {
            totalCalories += food.getCalorie();
        }
        return totalCalories;
    }
}

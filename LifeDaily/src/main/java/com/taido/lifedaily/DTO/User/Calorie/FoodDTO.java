package com.taido.lifedaily.DTO.User.Calorie;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FoodDTO {
    private Integer id;
    private String name;
    private Integer calorie;
    private Integer grams;
}

package com.taido.lifedaily.DTO.User.Calorie;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class TotalCaloTodayDTO {
    private List<MealCateDTO> MealCateDTOList;
}

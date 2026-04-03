package com.taido.lifedaily.DTO.User.Calorie;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class WorkoutDailyDTO {
    private Integer id;
    private Long IntakeCalorie;
    private Long ExpendCalorie;
    private LocalDate date;

    public String getCalorieDifference() {
        if(IntakeCalorie > ExpendCalorie) {
            return "+" + (IntakeCalorie - ExpendCalorie);
        }else{
            return "-" + (ExpendCalorie - IntakeCalorie);
        }
    }

    public Boolean getIsIntake() {
        if(IntakeCalorie > ExpendCalorie) {
            return true;
        }else{
            return false;
        }
    }

    public Long getCalorieDifferenceInt() {
        if(IntakeCalorie > ExpendCalorie) {
            return  IntakeCalorie - ExpendCalorie;
        }else{
            return  ExpendCalorie - IntakeCalorie;
        }
    }
}

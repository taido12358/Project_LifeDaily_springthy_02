package com.taido.lifedaily.Service.Admin;

import com.taido.lifedaily.Model.Food;
import com.taido.lifedaily.Repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {
    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    // Food
    public List<Food> getAllFood(){
        return foodRepository.findAll();
    }

    public int countFood(){
        return getAllFood().size();
    }

    public List<Food> getFoodTop10ByCaloriesPer100gDesc(){
        return foodRepository.findFoodTop10ByOrderByCaloriesPer100gDesc();
    }

    public List<Food> filterByNameAndCalories(String name, Integer min, Integer max){
        if(name.isEmpty()) name = null;
        if(min == null) min = 0;
        if(max == null) max = 1000000;

        if(min > max) {
            Integer temp = min;
            min = max;
            max = temp;
        }
        return foodRepository.findFoodByNameContainingAndCaloriesPer100gBetween(name, min, max);
    }

    public Food getFoodById(Integer id){
        return foodRepository.findById(id).orElse(null);
    }

    public void save(Food food){
        foodRepository.save(food);
    }

    public void delete(Food food){
        foodRepository.delete(food);
    }
}

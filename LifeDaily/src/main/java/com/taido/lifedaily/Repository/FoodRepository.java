package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Integer> {


    @Query("SELECT f FROM Food f ORDER BY f.caloriesPer100g DESC LIMIT 10")
    List<Food> findFoodTop10ByOrderByCaloriesPer100gDesc();

    @Query("SELECT f FROM Food f WHERE (:name IS NULL OR f.name LIKE %?1%)" +
    " AND (:caloriesPer100gAfter IS NULL OR f.caloriesPer100g >= ?2)" +
    " AND (:caloriesPer100gBefore IS NULL OR f.caloriesPer100g <= ?3)" +
    " ORDER BY f.name")
    List<Food> findFoodByNameContainingAndCaloriesPer100gBetween(String name, Integer caloriesPer100gAfter, Integer caloriesPer100gBefore);
}

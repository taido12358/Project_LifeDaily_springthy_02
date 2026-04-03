package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.MealCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MealCategoryRepository extends JpaRepository<MealCategory, Integer> {
    @Query("SELECT m FROM MealCategory m WHERE (:name IS NULL OR m.name LIKE %?1%)")
    List<MealCategory> findMealCategoryByNameContaining(String name);
}

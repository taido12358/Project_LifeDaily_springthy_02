package com.taido.lifedaily.Service.Admin;

import com.taido.lifedaily.Model.MealCategory;
import com.taido.lifedaily.Repository.MealCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MealCategoryService {
    private final MealCategoryRepository mealCategoryRepository;

    public MealCategoryService(MealCategoryRepository mealCategoryRepository) {
        this.mealCategoryRepository = mealCategoryRepository;
    }

    public List<MealCategory> getAllMealCategory(){
        return mealCategoryRepository.findAll();
    }

    public List<MealCategory> filterByName(String name){
        if(name.isEmpty()) name = null;
        return mealCategoryRepository.findMealCategoryByNameContaining(name);
    }

    public MealCategory getMealCategoryById(Integer id){
        return mealCategoryRepository.findById(id).orElse(null);
    }

    public void save(MealCategory mealCategory){
        mealCategoryRepository.save(mealCategory);
    }

    public void delete(MealCategory mealCategory){
        mealCategoryRepository.delete(mealCategory);
    }
}

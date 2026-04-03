package com.taido.lifedaily.Controller.Admin;

import com.taido.lifedaily.Model.MealCategory;
import com.taido.lifedaily.Service.Admin.MealCategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/meal-categories")
public class ManagerMealCategory {
    private final MealCategoryService mealCategoryService;

    public ManagerMealCategory(MealCategoryService mealCategoryService) {
        this.mealCategoryService = mealCategoryService;
    }

    @GetMapping("")
    public String redirectMealCategories(Model model){
        model.addAttribute("mealCategories", mealCategoryService.getAllMealCategory());

        return "admin/meal-category/manager-meal-category";
    }

    @GetMapping("/filter")
    public String redirectFilter(Model model,
                                 @RequestParam("FindByName") String name){
        model.addAttribute("mealCategories", mealCategoryService.filterByName(name));
        model.addAttribute("FindByName", name);

        return "admin/meal-category/manager-meal-category";
    }

    @GetMapping("/addMealCategory")
    public String redirectAddMealCategory(Model model){
        model.addAttribute("mealCategory", new com.taido.lifedaily.Model.MealCategory());
        return "admin/meal-category/form-meal-category";
    }

    @PostMapping("/addMealCategory")
    public String addMealCategory(@ModelAttribute("mealCategory")MealCategory mealCategory){
        if(mealCategory.getId() != null){
            MealCategory existingMealCategory = mealCategoryService.getMealCategoryById(mealCategory.getId());
            existingMealCategory.setName(mealCategory.getName());
            mealCategoryService.save(existingMealCategory);
        }else {
            mealCategoryService.save(mealCategory);
        }

        return "redirect:/admin/meal-categories";
    }

    @GetMapping("/edit/{id}")
    public String redirectEditMealCategory(@PathVariable("id") Integer id, Model model){
        model.addAttribute("mealCategory", mealCategoryService.getMealCategoryById(id));
        return "admin/meal-category/form-meal-category";
    }

    @GetMapping("/delete/{id}")
    public String deleteMealCategory(@PathVariable("id") Integer id) {
        mealCategoryService.delete(mealCategoryService.getMealCategoryById(id));
        return "redirect:/admin/meal-categories";
    }
}

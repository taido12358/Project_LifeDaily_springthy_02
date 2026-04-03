package com.taido.lifedaily.Controller.Admin;

import com.taido.lifedaily.Model.Food;
import com.taido.lifedaily.Service.Admin.FoodService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/foods")
public class ManagerFood {
    private final FoodService foodService;

    public ManagerFood(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping("")
    public String redirectFoods(Model model){
        model.addAttribute("foods", foodService.getAllFood());
        return "admin/food/manager-food";
    }

    @GetMapping("/filter")
    public String redirectFilter(Model model,
                                 @RequestParam("FindByName") String name,
                                 @RequestParam(required = false) Integer caloriesMin,
                                 @RequestParam(required = false) Integer caloriesMax){
        model.addAttribute("FindByName", name);
        model.addAttribute("caloriesMin", caloriesMin);
        model.addAttribute("caloriesMax", caloriesMax);

        model.addAttribute("foods", foodService.filterByNameAndCalories(name, caloriesMin, caloriesMax));

        return "admin/food/manager-food";

    }

    @GetMapping("/addFood")
    public String redirectAddFood(Model model){
        model.addAttribute("food", new Food());
        return "admin/food/form-food";
    }

    @PostMapping("/addFood")
    public String addFood(@ModelAttribute("food") Food food){

        if(food.getId() != null){
            // Update
            Food existingFood = foodService.getFoodById(food.getId());

            existingFood.setName(food.getName());
            existingFood.setCaloriesPer100g(food.getCaloriesPer100g());

            foodService.save(existingFood);
        }else {
            // Create
            foodService.save(food);
        }

        return "redirect:/admin/foods";
    }

    @GetMapping("/edit/{id}")
    public String redirectEditFood(@PathVariable("id") Integer id, Model model){
        model.addAttribute("food", foodService.getFoodById(id));
        return "admin/food/form-food";
    }

    @GetMapping("/delete/{id}")
    public String deleteFood(@PathVariable("id") Integer id) {
        foodService.delete(foodService.getFoodById(id));
        return "redirect:/admin/foods";
    }
}

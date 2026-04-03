package com.taido.lifedaily.Controller.Admin;

import com.taido.lifedaily.Model.Food;
import com.taido.lifedaily.Model.Workout;
import com.taido.lifedaily.Service.Admin.FoodService;
import com.taido.lifedaily.Service.Admin.UserService;
import com.taido.lifedaily.Service.Admin.WorkoutService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping({"/admin", "/admin/home"})
public class AdminController {
    private final UserService userService;
    private final FoodService foodService;
    private final WorkoutService workoutService;

    public AdminController(UserService userService, FoodService foodService, WorkoutService workoutService) {
        this.userService = userService;
        this.foodService = foodService;
        this.workoutService = workoutService;
    }

    @GetMapping("")
    public String redirectHome(Model model) {
        model.addAttribute("countUser", userService.coutUserByRole(1));
        model.addAttribute("countManager", userService.coutUserByRole(2));
        model.addAttribute("countAdmin", userService.coutUserByRole(3));
        model.addAttribute("countFood", foodService.countFood());
        model.addAttribute("countWorkout", workoutService.countWorkout());

        List<Food> foods = foodService.getFoodTop10ByCaloriesPer100gDesc();
        model.addAttribute("Top10foods", foods);

        List<Workout> workouts = workoutService.getWorkoutTop10ByCaloriesBurnPerMinDesc();
        model.addAttribute("Top10workouts", workouts);

        return "admin/home";
    }
}
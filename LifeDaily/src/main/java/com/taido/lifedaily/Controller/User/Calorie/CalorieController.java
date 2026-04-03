package com.taido.lifedaily.Controller.User.Calorie;

import com.taido.lifedaily.Model.UserMeal;
import com.taido.lifedaily.Model.UserWorkout;
import com.taido.lifedaily.Service.User.calorie.UserMealService;
import com.taido.lifedaily.Service.User.calorie.UserWorkoutService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping({"/user/calorie", "/user/calorie/home"})
public class CalorieController {
    private final UserMealService userMealService;
    private final UserWorkoutService userWorkoutService;

    public CalorieController(UserMealService userMealService, UserWorkoutService userWorkoutService) {
        this.userMealService = userMealService;
        this.userWorkoutService = userWorkoutService;
    }

    @GetMapping("")
    public String redirectHome(Model model){
        // --- Get user info
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();


        // --- Total view
        // @long totalCalories - total calories
        model.addAttribute("totalCalories", userMealService.getTotalCaloriesByUsername(authentication.getName()));

        // @long totalCaloriesBurned - total calories burned
        model.addAttribute("totalCaloriesBurned", userWorkoutService.getTotalCaloriesByUsername(authentication.getName()));

        // @LocalDate today - today
        model.addAttribute("today", LocalDate.now());

        // --- left
        // @var mealCategorys - list of meal categories - select options
        model.addAttribute("mealCategorys", userMealService.getAllMealCategory());

        // @var foods - list of foods - select options
        model.addAttribute("foods", userMealService.getAllFood());

        // @object userMealAdd - object for add new meal
        model.addAttribute("userMealAdd", new UserMeal());

        // @var userMealOfTheDay - list meals of the day
        model.addAttribute("userMealOfTheDay", userMealService.getMealOfTheDayDTOByUsername(authentication.getName()));

        // @var userWorkOutOfTheWeek - list workout of the day
        model.addAttribute("userWorkOutOfTheWeek", userWorkoutService.getUserWorkoutByUsernameOfTheDay(authentication.getName()));


        // --- right
        // @var workouts - list of workouts - select options
        model.addAttribute("workouts", userWorkoutService.getAllWorkout());

        // @object userWorkoutAdd - object for add new workout
        model.addAttribute("userWorkoutAdd", new UserWorkout());

        // @var userWorkoutOfTheDay - list workouts of the day
        model.addAttribute("userWorkoutOfTheDay", userWorkoutService.getUserWorkoutByUsernameOfTheDay(authentication.getName()));

        // @var /DTO WorkoutDailyOfWeek - view list different calo daily this week
        model.addAttribute("workoutDailyOfWeek", userWorkoutService.getWorkoutDailyDTOByUsername(authentication.getName()));

        return "user/calories/calories";
    }

    @PostMapping("/user-meal/add")
    public String addUserMeal(@ModelAttribute("userMealAdd") UserMeal userMealAdd){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        userMealAdd.setUser(userMealService.getUserByUserName(authentication.getName()));
        userMealAdd.setMealCategory(userMealService.getMealCategoryById(userMealAdd.getMealCategory().getId()));
        userMealAdd.setFood(userMealService.getFoodById(userMealAdd.getFood().getId()));
        userMealAdd.setDate(LocalDate.now());

        userMealService.save(userMealAdd);
        return "redirect:/user/calorie";
    }

    @PostMapping("/user-workout/add")
    public String addUserWorkout(@ModelAttribute("userWorkoutAdd") UserWorkout userWorkoutAdd){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userWorkoutAdd.setUser(userWorkoutService.getUserByUserName(authentication.getName()));
        userWorkoutAdd.setWorkout(userWorkoutService.getWorkoutById(userWorkoutAdd.getWorkout().getId()));
        userWorkoutAdd.setDate(LocalDate.now());

        userWorkoutService.save(userWorkoutAdd);
        return "redirect:/user/calorie";
    }
}

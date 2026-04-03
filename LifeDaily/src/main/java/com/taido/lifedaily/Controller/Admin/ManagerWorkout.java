package com.taido.lifedaily.Controller.Admin;

import com.taido.lifedaily.Model.Workout;
import com.taido.lifedaily.Service.Admin.WorkoutService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/workouts")
public class ManagerWorkout {
    private final WorkoutService workoutService;

    public ManagerWorkout(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    @GetMapping("")
    public String redirectWorkouts(Model model){
        model.addAttribute("workouts", workoutService.getAllWorkout());
        return "admin/workout/manager-workout";
    }

    @GetMapping("/filter")
    public String redirectFilter(Model model,
                                 @RequestParam("FindByName") String name,
                                 @RequestParam(required = false) Integer caloriesMin,
                                 @RequestParam(required = false) Integer caloriesMax){
        model.addAttribute("FindByName", name);
        model.addAttribute("caloriesMin", caloriesMin);
        model.addAttribute("caloriesMax", caloriesMax);

        model.addAttribute("workouts", workoutService.filterByNameAndCategory(name, caloriesMin, caloriesMax));

        return "admin/workout/manager-workout";
    }

    @GetMapping("/addWorkout")
    public String redirectAddWorkout(Model model){
        model.addAttribute("workout", new Workout());
        return "admin/workout/form-workout";
    }

    @PostMapping("/addWorkout")
    public String addWorkout(@ModelAttribute("workout") Workout workout){
        if(workout.getId() != null){
            // Update
            Workout existingWorkout = workoutService.getWorkoutById(workout.getId());
            existingWorkout.setName(workout.getName());
            existingWorkout.setCaloriesBurnPerMin(workout.getCaloriesBurnPerMin());
            workoutService.save(existingWorkout);
        }else {
            // Create
            workoutService.save(workout);
        }

        return "redirect:/admin/workouts";
    }

    @GetMapping("/edit/{id}")
    public String redirectEditWorkout(@PathVariable("id") Integer id, Model model){
        model.addAttribute("workout", workoutService.getWorkoutById(id));
        return "admin/workout/form-workout";
    }

    @GetMapping("/delete/{id}")
    public String deleteWorkout(@PathVariable("id") Integer id) {
        workoutService.delete(workoutService.getWorkoutById(id));
        return "redirect:/admin/workouts";
    }
}

package com.taido.lifedaily.Service.Admin;

import com.taido.lifedaily.Model.Workout;
import com.taido.lifedaily.Repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutService {
    private final WorkoutRepository workoutRepository;

    public WorkoutService(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }

    public List<Workout> getAllWorkout(){
        return workoutRepository.findAll();
    }

    public int countWorkout(){
        return getAllWorkout().size();
    }

    public Workout getWorkoutById(Integer id){
        return workoutRepository.findById(id).orElse(null);
    }

    public void save(Workout workout){
        workoutRepository.save(workout);
    }

    public void delete(Workout workout){
        workoutRepository.delete(workout);
    }

    public List<Workout> filterByNameAndCategory(String name, Integer min, Integer max){
        if(name.isEmpty()) name = null;
        if(min == null) min = 0;
        if(max == null) max = 1000000;

        if(min > max) {
            Integer temp = min;
            min = max;
            max = temp;
        }

        return workoutRepository.findWorkoutByNameContainingAndCaloriesPer100gBetween(name, min, max);
    }

    public List<Workout> getWorkoutTop10ByCaloriesBurnPerMinDesc(){
        return workoutRepository.findTop10WorkoutByCaloriesPer100gBetween();
    }
}

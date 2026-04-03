package com.taido.lifedaily.Service.User.calorie;

import com.taido.lifedaily.DTO.User.Calorie.DayOfWeekDTO;
import com.taido.lifedaily.DTO.User.Calorie.WorkoutDailyDTO;
import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Model.UserWorkout;
import com.taido.lifedaily.Model.Workout;
import com.taido.lifedaily.Repository.UserRepository;
import com.taido.lifedaily.Repository.UserWorkoutRepository;
import com.taido.lifedaily.Repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserWorkoutService {
    private final UserWorkoutRepository userWorkoutRepository;
    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;
    private final UserMealService userMealService;

    public UserWorkoutService(UserWorkoutRepository userWorkoutRepository, WorkoutRepository workoutRepository, UserRepository userRepository, UserMealService userMealService) {
        this.userWorkoutRepository = userWorkoutRepository;
        this.workoutRepository = workoutRepository;
        this.userRepository = userRepository;
        this.userMealService = userMealService;
    }

    public List<UserWorkout> getUserWorkoutByUsername(String username){
        return userWorkoutRepository.findUserWorkoutByUser((userRepository.findUserByUsername(username)));
    }

    public List<UserWorkout> getUserWorkoutByUsernameOfTheDay(String username){
        return userWorkoutRepository.findUserWorkoutByUserAndDate(userRepository.findUserByUsername(username), java.time.LocalDate.now());
    }

    public List<UserWorkout> getUserWorkoutByUsernameThisWeek(String username){
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfThisWeek = today.minusDays(today.getDayOfWeek().getValue() - 1);
        LocalDate lastDayOfThisWeek = today.plusDays(7 - today.getDayOfWeek().getValue());
        return userWorkoutRepository.findUserWorkoutByUsernameAndDateThisWeek(username, firstDayOfThisWeek, lastDayOfThisWeek );
    }



    public void save(UserWorkout userWorkout){
        userWorkoutRepository.save(userWorkout);
    }

    // View workout
    public DayOfWeekDTO getWorkoutDailyDTOByUsername(String username){
        DayOfWeekDTO dayOfWeekDTO = new DayOfWeekDTO();

        List<UserWorkout> userWorkoutThisWeek = getUserWorkoutByUsernameThisWeek(username);
        if(userWorkoutThisWeek.isEmpty()) return dayOfWeekDTO;

        Map<LocalDate, WorkoutDailyDTO> dailyMap = new HashMap<>();

        for(UserWorkout userWorkout : userWorkoutThisWeek){
            LocalDate date = userWorkout.getDate();
            WorkoutDailyDTO dto = dailyMap.getOrDefault(date, new WorkoutDailyDTO());

            dto.setDate(date);
            dto.setId(userWorkout.getId());

            long expend = userWorkout.getDurationMinutes() * userWorkout.getWorkout().getCaloriesBurnPerMin();
            dto.setExpendCalorie(dto.getExpendCalorie() == null ? expend : dto.getExpendCalorie() + expend);

            dto.setIntakeCalorie((long) userMealService.getTotalCaloriesByUsername(username, date));

            dailyMap.put(date, dto);
        }

        dayOfWeekDTO.setDaily(new ArrayList<>(dailyMap.values()));
        return dayOfWeekDTO;
    }


    // Workout
    public List<Workout> getAllWorkout(){
        return workoutRepository.findAll();
    }
    public Workout getWorkoutById(Integer id){
        return workoutRepository.findById(id).orElse(null);
    }

    // total calories
    public double getTotalCaloriesByUsername(String username){
        List<UserWorkout> userWorkouts = getUserWorkoutByUsernameOfTheDay(username);
        double totalCalories = 0;
        for(UserWorkout userWorkout : userWorkouts){
            totalCalories += (double) userWorkout.getWorkout().getCaloriesBurnPerMin() * (double) userWorkout.getDurationMinutes();
        }
        return totalCalories;
    }


    // user
    public User getUserByUserName(String username){
        return userRepository.findUserByUsername(username);
    }
}

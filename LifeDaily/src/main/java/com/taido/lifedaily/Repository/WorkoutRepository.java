package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WorkoutRepository extends JpaRepository<Workout, Integer> {
    @Query("SELECT w FROM Workout w ORDER BY w.caloriesBurnPerMin DESC LIMIT 10")
    List<Workout> findTop10WorkoutByCaloriesPer100gBetween();

    @Query("SELECT w FROM Workout w WHERE (:name IS NULL OR w.name LIKE %?1%)" +
    " AND (:min IS NULL OR w.caloriesBurnPerMin >= ?2)" +
    " AND (:max IS NULL OR w.caloriesBurnPerMin <= ?3)" +
    " ORDER BY w.name")
    List<Workout> findWorkoutByNameContainingAndCaloriesPer100gBetween(String name, Integer min, Integer max);
}

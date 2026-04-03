package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Model.UserWorkout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface UserWorkoutRepository extends JpaRepository<UserWorkout, Integer> {
    List<UserWorkout> findUserWorkoutByUser(User user);

    List<UserWorkout> findUserWorkoutByUserAndDate(User user, LocalDate date);

    @Query("SELECT u FROM UserWorkout u WHERE u.user.username = ?1 AND u.date BETWEEN ?2 AND ?3")
    List<UserWorkout> findUserWorkoutByUsernameAndDateThisWeek(String username,
                                                           LocalDate firstDayOfThisWeek,
                                                           LocalDate lastDayOfThisWeek);
}

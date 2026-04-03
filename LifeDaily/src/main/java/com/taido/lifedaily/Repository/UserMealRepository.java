package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Model.UserMeal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface UserMealRepository extends JpaRepository<UserMeal, Integer>{
    List<UserMeal> findUserMealByUser(User user);

    List<UserMeal> findUserMealByUserAndDate(User user, LocalDate date);
}

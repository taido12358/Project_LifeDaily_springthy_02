package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Model.WaterIntake;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface WaterIntakeRepository extends JpaRepository<WaterIntake, Integer> {
    @Query("SELECT w FROM WaterIntake w WHERE w.user.id = ?1")
    List<WaterIntake> findWaterIntakeByUser(User user);

    @Query("SELECT w FROM WaterIntake w WHERE w.date = :date AND w.user.username = :username")
    WaterIntake findWaterIntakesByDateAndUsername(@Param("date") LocalDate date,
                                                  @Param("username") String username);
}

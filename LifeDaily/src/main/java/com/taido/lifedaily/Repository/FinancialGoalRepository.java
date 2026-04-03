package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.FinancialGoal;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FinancialGoalRepository extends JpaRepository<FinancialGoal, Integer> {
    @Query("SELECT f FROM FinancialGoal f WHERE f.user.id = ?1")
    List<FinancialGoal> findFinancialGoalByUserId(Integer userId);

    @Query("SELECT f FROM FinancialGoal f WHERE f.user.username = ?1 ORDER BY f.targetDate DESC")
    List<FinancialGoal> findTop5FinancialGoalByUsernameOrderByGoalDateDesc(String username, Pageable pageable);

}

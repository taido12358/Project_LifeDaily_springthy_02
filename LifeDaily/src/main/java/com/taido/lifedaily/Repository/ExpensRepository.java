package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.Expens;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ExpensRepository extends JpaRepository<Expens, Integer> {
    @Query("SELECT e FROM Expens e " +
            "WHERE e.category.user.username = ?1 or e.wallet.user.username = ?1")
    List<Expens> findExpensByUserId(String username);

    @Query("SELECT e FROM Expens e " +
            "WHERE (e.category.user.username = ?1 or e.wallet.user.username = ?1)" +
            "AND (:startDate IS NULL OR :endDate IS NULL OR e.expenseDate BETWEEN :startDate AND :endDate)")
    List<Expens> getAllExpensByUsernameAndMonth(String username, java.time.LocalDate startDate , java.time.LocalDate endDate );

    @Query("SELECT e FROM Expens e " +
            "WHERE e.category.user.username = ?1 " +
            "ORDER BY e.expenseDate DESC")
    List<Expens> findTop5ExpensByUserIdOrderByExpenseDateDesc(String username, Pageable pageable);
}

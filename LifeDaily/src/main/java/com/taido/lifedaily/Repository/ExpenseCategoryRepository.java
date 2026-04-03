package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.ExpenseCategory;
import com.taido.lifedaily.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseCategoryRepository extends JpaRepository<ExpenseCategory, Integer> {
    List<ExpenseCategory> findExpenseCategoryByUser(User user);
}

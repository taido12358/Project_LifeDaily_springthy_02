package com.taido.lifedaily.Service.User.finance;

import com.taido.lifedaily.Model.ExpenseCategory;
import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Repository.ExpenseCategoryRepository;
import com.taido.lifedaily.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseCategoryService {
    private final ExpenseCategoryRepository expenseCategoryRepository;
    private final UserRepository userRepository;

    public ExpenseCategoryService(ExpenseCategoryRepository expenseCategoryRepository, UserRepository userRepository) {
        this.expenseCategoryRepository = expenseCategoryRepository;
        this.userRepository = userRepository;
    }

    public List<ExpenseCategory> getAllExpenseCategory(){
        return expenseCategoryRepository.findAll();
    }

    public List<ExpenseCategory> getAllByUser(String username){
        return expenseCategoryRepository.findExpenseCategoryByUser(userRepository.findUserByUsername(username));
    }

    public User getUserByUserName(String username){
        return userRepository.findUserByUsername(username);
    }

    public void save(ExpenseCategory expenseCategory){
        expenseCategoryRepository.save(expenseCategory);
    }

    public void delete(ExpenseCategory expenseCategory){
        expenseCategoryRepository.delete(expenseCategory);
    }

    public ExpenseCategory getExpenseCategoryById(Integer id){
        return expenseCategoryRepository.findById(id).orElse(null);
    }
}

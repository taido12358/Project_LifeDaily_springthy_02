package com.taido.lifedaily.Service.User.finance;

import com.taido.lifedaily.Model.FinancialGoal;
import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Repository.FinancialGoalRepository;
import com.taido.lifedaily.Repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinancialGoalService {
    private final FinancialGoalRepository financialGoalRepository;
    private final UserRepository userRepository;

    public FinancialGoalService(FinancialGoalRepository financialGoalRepository, UserRepository userRepository) {
        this.financialGoalRepository = financialGoalRepository;
        this.userRepository = userRepository;
    }

    public List<FinancialGoal> getAllFinancialGoal(){
        return financialGoalRepository.findAll();
    }

    public List<FinancialGoal> getFinancialGoalByUsername(String username){
        return financialGoalRepository.findFinancialGoalByUserId(userRepository.findUserByUsername(username).getId());
    }

    public void save(FinancialGoal financialGoal){
        financialGoalRepository.save(financialGoal);
    }

    public void delete(FinancialGoal financialGoal){
        financialGoalRepository.delete(financialGoal);
    }

    public User getUserByUserName(String username){
        return userRepository.findUserByUsername(username);
    }

    public FinancialGoal getFinancialGoalById(Integer id){
        return financialGoalRepository.findById(id).orElse(null);
    }

    public List<FinancialGoal> getTop5GoalsByUsername(String username){
        Pageable topFive = PageRequest.of(0, 5);
        return financialGoalRepository.findTop5FinancialGoalByUsernameOrderByGoalDateDesc(username, topFive);
    }
}

package com.taido.lifedaily.Service.User.finance;

import com.taido.lifedaily.Model.Expens;
import com.taido.lifedaily.Repository.ExpensRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ExpensService {
    private final ExpensRepository expensRepository;

    public ExpensService(ExpensRepository expensRepository) {
        this.expensRepository = expensRepository;
    }

    public List<Expens> getAllExpens(){
        return expensRepository.findAll();
    }

    public List<Expens> getAllExpensByUsername(String username){
        return expensRepository.findExpensByUserId(username);
    }

    public List<Expens> getAllExpensByUsernameAndMonth(String username, LocalDate month){
        LocalDate startDate = month.withDayOfMonth(1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        return expensRepository.getAllExpensByUsernameAndMonth(username, startDate, endDate);
    }

    public void save(Expens expens){
        expensRepository.save(expens);
    }

    public void delete(Expens expens){
        expensRepository.delete(expens);
    }

    public Expens getExpensById(Integer id){
        return expensRepository.findById(id).orElse(null);
    }

    public BigDecimal getBalanceByUsernameThisMonth(String username){
        BigDecimal balance = BigDecimal.ZERO;
        for(Expens expens : getAllExpensByUsernameAndMonth(username, LocalDate.now().withDayOfMonth(1))){
            balance = balance.add(expens.getAmount());
        }
        return balance;
    }

    public List<Expens> getTop5ExpensByUsername(String username){
        Pageable topFive = PageRequest.of(0, 5);
        return expensRepository.findTop5ExpensByUserIdOrderByExpenseDateDesc(username, topFive);
    }
}

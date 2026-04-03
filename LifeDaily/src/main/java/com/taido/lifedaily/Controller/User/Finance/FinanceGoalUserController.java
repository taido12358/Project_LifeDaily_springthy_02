package com.taido.lifedaily.Controller.User.Finance;

import com.taido.lifedaily.Model.FinancialGoal;
import com.taido.lifedaily.Service.User.finance.FinancialGoalService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/user/finance/goal")
public class FinanceGoalUserController {
    private final FinancialGoalService financialGoalService;

    public FinanceGoalUserController(FinancialGoalService financialGoalService) {
        this.financialGoalService = financialGoalService;
    }

    @GetMapping("")
    public String redirectGoal(Model model){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        model.addAttribute("newGoal", new FinancialGoal());
        model.addAttribute("Goals", financialGoalService.getFinancialGoalByUsername(authentication.getName()));

        return "user/finance/financial-goal";
    }

    @PostMapping("/add")
    public String addGoal(@ModelAttribute("newGoal") FinancialGoal newGoal){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        newGoal.setUser(financialGoalService.getUserByUserName(authentication.getName()));
        financialGoalService.save(newGoal);
        return "redirect:/user/finance/goal";
    }

    @PostMapping("/delete")
    public String deleteGoal(@RequestParam("goalId") Integer goalId){
        financialGoalService.delete(financialGoalService.getFinancialGoalById(goalId));
        return "redirect:/user/finance/goal";
    }

    @PostMapping("/edit")
    public String editGoal(@RequestParam("goalId") Integer goalId,
                           @RequestParam("name") String name){
        FinancialGoal goal = financialGoalService.getFinancialGoalById(goalId);
        goal.setName(name);
        financialGoalService.save(goal);
        return "redirect:/user/finance/goal";
    }

    @PostMapping("/plus/amount")
    public String plusAmount(@RequestParam("goalId") Integer goalId,
                             @RequestParam("amount") BigDecimal amount){
        FinancialGoal goal = financialGoalService.getFinancialGoalById(goalId);
        goal.setCurrentAmount(goal.getCurrentAmount().add(amount));
        financialGoalService.save(goal);
        return "redirect:/user/finance/goal";
    }
}

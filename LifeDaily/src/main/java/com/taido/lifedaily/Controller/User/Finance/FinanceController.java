package com.taido.lifedaily.Controller.User.Finance;

import com.taido.lifedaily.Service.User.finance.ExpensService;
import com.taido.lifedaily.Service.User.finance.FinancialGoalService;
import com.taido.lifedaily.Service.User.finance.WalletService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping({"/user/finance", "/user/finance/home"})
public class FinanceController {
    private final WalletService walletService;
    private final ExpensService expensService;
    private final FinancialGoalService financialGoalService;

    public FinanceController(WalletService walletService, ExpensService expensService, FinancialGoalService financialGoalService) {
        this.walletService = walletService;
        this.expensService = expensService;
        this.financialGoalService = financialGoalService;
    }

    @GetMapping("")
    public String redirectHome(Model model){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("Balance", walletService.getBalanceByUsername(authentication.getName()));
        model.addAttribute("totalSpending", expensService.getBalanceByUsernameThisMonth(authentication.getName()));
        model.addAttribute("NumOfGoals", financialGoalService.getFinancialGoalByUsername(authentication.getName()).size());
        model.addAttribute("NumOfWallets", walletService.getWalletByUserName(authentication.getName()).size());

        model.addAttribute("GoalTop5", financialGoalService.getTop5GoalsByUsername(authentication.getName()));
        model.addAttribute("ExpensTop5", expensService.getTop5ExpensByUsername(authentication.getName()));
        return "user/finance/finance";
    }
}

package com.taido.lifedaily.Controller.User.Finance;

import com.taido.lifedaily.Model.Expens;
import com.taido.lifedaily.Model.Wallet;
import com.taido.lifedaily.Service.User.finance.ExpensService;
import com.taido.lifedaily.Service.User.finance.ExpenseCategoryService;
import com.taido.lifedaily.Service.User.finance.WalletService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;

@Controller
@RequestMapping("/user/finance/expens")
public class ExpensUserController {
    private final ExpenseCategoryService expenseCategoryService;
    private final WalletService walletService;
    private final ExpensService expensService;

    public ExpensUserController(ExpenseCategoryService expenseCategoryService, WalletService walletService, ExpensService expensService) {
        this.expenseCategoryService = expenseCategoryService;
        this.walletService = walletService;
        this.expensService = expensService;
    }

    @GetMapping("")
    public String redirectExpens(Model model,
                                 @RequestParam(required = false) String error,
                                 @RequestParam(required = false) String expenseFilter){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        model.addAttribute("expensCategories", expenseCategoryService.getAllByUser(authentication.getName()));
        model.addAttribute("wallets", walletService.getWalletByUserName(authentication.getName()));

        model.addAttribute("newExpense", new Expens());

        if(expenseFilter != null){
            YearMonth ym = YearMonth.parse(expenseFilter);
            LocalDate firstDay = ym.atDay(1);
            model.addAttribute("expenses", expensService.getAllExpensByUsernameAndMonth(authentication.getName(), firstDay));
        }else{
            model.addAttribute("expenses", expensService.getAllExpensByUsername(authentication.getName()));
        }


        if(error != null){
                model.addAttribute("error", error);
        }
        return "user/finance/expenses";
    }

    @PostMapping("/add")
    public String addExpens(@ModelAttribute("newExpense") Expens newExpense){
        Wallet wallet = walletService.getWalletById(newExpense.getWallet().getId());

        // Check if wallet has enough balance
        if(wallet.getBalance().compareTo(newExpense.getAmount()) < 0){
            return "redirect:/user/finance/expens?error=notEnoughBalance";
        }else{
            // Update wallet balance
            wallet.setBalance(wallet.getBalance().subtract(newExpense.getAmount()));
            walletService.save(wallet);
        }

        newExpense.setCategory(expenseCategoryService.getExpenseCategoryById(newExpense.getCategory().getId()));
        newExpense.setWallet(wallet);

        expensService.save(newExpense);
        return "redirect:/user/finance/expens";
    }

    @PostMapping("/delete")
    public String deleteExpens(@RequestParam("expenseId") Integer expenseId){
        expensService.delete(expensService.getExpensById(expenseId));
        return "redirect:/user/finance/expens";
    }
}

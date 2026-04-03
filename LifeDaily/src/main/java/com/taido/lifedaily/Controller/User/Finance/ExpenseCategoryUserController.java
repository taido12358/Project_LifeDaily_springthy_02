package com.taido.lifedaily.Controller.User.Finance;

import com.taido.lifedaily.Model.ExpenseCategory;
import com.taido.lifedaily.Service.User.finance.ExpenseCategoryService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user/finance/expense-category")
public class ExpenseCategoryUserController {
    private final ExpenseCategoryService expenseCategoryService;

    public ExpenseCategoryUserController(ExpenseCategoryService expenseCategoryService) {
        this.expenseCategoryService = expenseCategoryService;
    }

    @GetMapping("")
    public String redirectExpenseCategory(Model model){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("expenseCategories", expenseCategoryService.getAllByUser(authentication.getName()));

        model.addAttribute("newExpenseCategory", new ExpenseCategory());
        return "user/finance/expense-category";
    }

    @PostMapping("/add")
    public String addExpenseCategory(@ModelAttribute("newExpenseCategory") ExpenseCategory expenseCategory){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        expenseCategory.setUser(expenseCategoryService.getUserByUserName(authentication.getName()));
        expenseCategoryService.save(expenseCategory);
        return "redirect:/user/finance/expense-category";
    }

    @PostMapping("/delete")
    public String deleteExpenseCategory(@RequestParam("expenseCategoryId") Integer expenseCategoryId){
        expenseCategoryService.delete(expenseCategoryService.getExpenseCategoryById(expenseCategoryId));
        return "redirect:/user/finance/expense-category";
    }

    @PostMapping("/edit")
    public String editExpenseCategory(@RequestParam("expenseCategoryId") Integer expenseCategoryId,
                                     @RequestParam("name") String name){
        ExpenseCategory expenseCategory = expenseCategoryService.getExpenseCategoryById(expenseCategoryId);
        expenseCategory.setName(name);
        expenseCategoryService.save(expenseCategory);
        return "redirect:/user/finance/expense-category";
    }
}

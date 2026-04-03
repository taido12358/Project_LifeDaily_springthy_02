package com.taido.lifedaily.Controller.User.Finance;

import com.taido.lifedaily.Model.Wallet;
import com.taido.lifedaily.Service.User.finance.WalletService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/user/finance/wallet")
public class WalletUserController {
    private final WalletService walletService;

    public WalletUserController(WalletService walletService) {
        this.walletService = walletService;
    }

    //wallet
    @GetMapping("")
    public String redirectWallet(Model model, @RequestParam(required = false) String error){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        model.addAttribute("walletNew", new Wallet());
        model.addAttribute("wallets", walletService.getWalletByUserName(authentication.getName()));

        if(error != null){
            if(error.equals("walletExistError")){
                model.addAttribute("error", "Wallet name already exist!");
            }
        }
        return "user/finance/wallet";
    }

    @PostMapping("/add")
    public String addWallet(@ModelAttribute("walletNew") Wallet wallet){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        List<Wallet> wallets = walletService.getWalletByUserName(authentication.getName());
        if(wallets != null){
            for(Wallet w : wallets){
                if(w.getName().equals(wallet.getName())){
                    return "redirect:/user/finance/wallet?error=walletExistError";
                }
            }
        }

        wallet.setUser(walletService.getUserByUserName(authentication.getName()));
        walletService.save(wallet);
        return "redirect:/user/finance/wallet";
    }

    @PostMapping("/delete")
    public String deleteWallet(@RequestParam("walletId") Integer walletId){
        walletService.delete(walletService.getWalletById(walletId));
        return "redirect:/user/finance/wallet";
    }

    @PostMapping("/deposit")
    public String depositWallet(@RequestParam("walletId") Integer walletId,
                                @RequestParam("amount") BigDecimal amount){
        Wallet wallet = walletService.getWalletById(walletId);
        wallet.setBalance(wallet.getBalance().add(amount));
        walletService.save(wallet);
        return "redirect:/user/finance/wallet";
    }

    @PostMapping("/edit")
    public String editWallet(@RequestParam("walletId") Integer walletId,
                             @RequestParam("name") String name){
        Wallet wallet = walletService.getWalletById(walletId);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        List<Wallet> wallets = walletService.getWalletByUserName(authentication.getName());
        if(wallets != null){
            for(Wallet w : wallets){
                if(w.getName().equals(name)){
                    return "redirect:/user/finance/wallet?error=walletExistError";
                }
            }
        }

        wallet.setName(name);
        walletService.save(wallet);
        return "redirect:/user/finance/wallet";
    }
}

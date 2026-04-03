package com.taido.lifedaily.Service.User.finance;

import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Model.Wallet;
import com.taido.lifedaily.Repository.UserRepository;
import com.taido.lifedaily.Repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class WalletService {
    private final WalletRepository walletRepository;
    private final UserRepository userRepository;

    public WalletService(WalletRepository walletRepository, UserRepository userRepository) {
        this.walletRepository = walletRepository;
        this.userRepository = userRepository;
    }

    public List<Wallet> getAllWallet(){
        return walletRepository.findAll();
    }

    public void save(Wallet wallet){
        walletRepository.save(wallet);
    }

    public void delete(Wallet wallet){
        walletRepository.delete(wallet);
    }

    public List<Wallet> getWalletByUserName(String username){
        return walletRepository.findWalletByUserId(userRepository.findUserByUsername(username).getId());
    }

    public User getUserByUserName(String username){
        return userRepository.findUserByUsername(username);
    }

    public Wallet getWalletById(Integer id){
        return walletRepository.findById(id).orElse(null);
    }

    public BigDecimal getBalanceByUsername(String username){
        BigDecimal balance = BigDecimal.ZERO;
        for(Wallet wallet : getWalletByUserName(username)){
            balance = balance.add(wallet.getBalance());
        }
        return balance;
    }
}

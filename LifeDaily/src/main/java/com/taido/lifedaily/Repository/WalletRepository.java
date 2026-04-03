package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WalletRepository extends JpaRepository<Wallet, Integer> {
    @Query("SELECT w FROM Wallet w WHERE w.user.id = ?1")
    List<Wallet> findWalletByUserId(Integer userId);
}

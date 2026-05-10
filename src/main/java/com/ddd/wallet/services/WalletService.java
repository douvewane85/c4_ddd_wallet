package com.ddd.wallet.services;
import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ddd.wallet.model.Wallet;
import com.ddd.wallet.repository.WalletRepository;

import jakarta.transaction.Transactional;

@Service
public class WalletService {
    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional
    public void transfer(UUID fromId, UUID toId, BigDecimal amount) {
        Wallet sender = walletRepository.findById(fromId).orElseThrow();
        Wallet receiver = walletRepository.findById(toId).orElseThrow();

        // LOGIQUE MÉTIER "DÉVERSÉE" DANS LE SERVICE
        BigDecimal fees = amount.multiply(new BigDecimal("0.01"));
        BigDecimal totalToDebit = amount.add(fees);

        // Vérification du solde
        if (sender.getBalance().compareTo(totalToDebit) < 0) {
            throw new RuntimeException("Solde insuffisant");
        }

        // Vérification du plafond journalier (500 000 XOF)
        if (sender.getDailyTotalSpent().add(amount).compareTo(new BigDecimal("500000")) > 0) {
            throw new RuntimeException("Plafond dépassé");
        }

        // Mise à jour manuelle des états
        sender.setBalance(sender.getBalance().subtract(totalToDebit));
        sender.setDailyTotalSpent(sender.getDailyTotalSpent().add(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        walletRepository.save(sender);
        walletRepository.save(receiver);
        
        System.out.println("Notification : Transfert de " + amount + " réussi");
    }

    public java.util.Optional<Wallet> findById(java.util.UUID id) {
        return walletRepository.findById(id);
    }
}
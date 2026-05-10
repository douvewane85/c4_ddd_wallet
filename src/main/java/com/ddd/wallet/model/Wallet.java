package com.ddd.wallet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import java.util.UUID;
// Modèle Anémique : La classe Wallet ne contient que des données et des getters/setters, sans logique métier.
@Entity
public class Wallet {
    @Id
    private UUID id;
    private String phoneNumber;
    private BigDecimal balance;
    private BigDecimal dailyTotalSpent;

    // Getters et Setters classiques (Modèle Anémique)
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public BigDecimal getDailyTotalSpent() { return dailyTotalSpent; }
    public void setDailyTotalSpent(BigDecimal dailyTotalSpent) { this.dailyTotalSpent = dailyTotalSpent; }
}

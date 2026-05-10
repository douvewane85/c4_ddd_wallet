package com.ddd.wallet.infra.persitance.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "wallets")
public class WalletEntity {
    @Id
    private UUID id;
    private String phoneNumber;
    private BigDecimal balance;
    private BigDecimal dailyTotalSpent;

    public WalletEntity() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public BigDecimal getDailyTotalSpent() { return dailyTotalSpent; }
    public void setDailyTotalSpent(BigDecimal dailyTotalSpent) { this.dailyTotalSpent = dailyTotalSpent; }
}
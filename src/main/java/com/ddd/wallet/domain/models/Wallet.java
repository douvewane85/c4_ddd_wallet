package com.ddd.wallet.domain.models;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import com.ddd.wallet.domain.exception.DailyLimitExceededException;
import com.ddd.wallet.domain.exception.InsufficientBalanceException;

/**
 * Aggregate Root : Wallet
 */
public class Wallet {
    private final UUID id;
    private final PhoneNumber phone;
    private Money balance;
    private Money dailySpent;
    private List<Object> domainEvents = new ArrayList<>();

     public UUID getId() { return id; }
    public Money getBalance() { return balance; }
    public PhoneNumber getPhone() { return phone; }

      private static final Money DAILY_LIMIT = Money.xof(500000);
      public Wallet(UUID id, PhoneNumber phone, Money initialBalance) {
        this.id = id;
        this.phone = phone;
        this.balance = initialBalance;
        this.dailySpent = Money.xof(0);
    }

    public void credit(Money amount) {
        this.balance = this.balance.add(amount);
    }

     public void debit(Money amount) {
        if (amount.isGreaterThan(this.balance)) {
            throw new InsufficientBalanceException("Fonds insuffisants");
        }
        if (this.dailySpent.add(amount).isGreaterThan(DAILY_LIMIT)) {
            throw new DailyLimitExceededException("Limite de dépenses quotidiennes dépassée");
        }
        this.balance = this.balance.subtract(amount);
        this.dailySpent = this.dailySpent.add(amount);
     }

        public void resetDailySpent() {
            this.dailySpent = Money.xof(0); 
        }
       public List<Object> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
       }

}
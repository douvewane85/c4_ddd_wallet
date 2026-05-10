package com.ddd.wallet.domain.models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Value Object représentant l'argent.
 * Assure l'immuabilité et la cohérence des calculs financiers.
 */
public record Money(BigDecimal amount, String currency) {
    
    public Money {
        Objects.requireNonNull(amount, "Le montant ne peut pas être nul");
        Objects.requireNonNull(currency, "La devise ne peut pas être nulle");
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le montant ne peut pas être négatif");
        }
    }

    public static Money of(BigDecimal amount, String currency) {
        return new Money(amount, currency);
    }

    public static Money xof(double amount) {
        return new Money(BigDecimal.valueOf(amount), "XOF");
    }

    public Money add(Money other) {
        checkCurrency(other);
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public Money subtract(Money other) {
        checkCurrency(other);
        return new Money(this.amount.subtract(other.amount), this.currency);
    }

    public Money calculateFee(double percentage) {
        BigDecimal feeAmount = this.amount.multiply(BigDecimal.valueOf(percentage / 100.0))
                .setScale(0, RoundingMode.HALF_UP); // Arrondi pour le XOF
        return new Money(feeAmount, this.currency);
    }

    public boolean isGreaterThan(Money other) {
        checkCurrency(other);
        return this.amount.compareTo(other.amount) > 0;
    }

    private void checkCurrency(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Opération impossible sur des devises différentes");
        }
    }
}
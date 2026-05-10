package com.ddd.wallet.domain.models;

import java.util.Objects;

/**
 * Value Object représentant un numéro de téléphone sénégalais.
 */
public record PhoneNumber(String value) {
    
    public PhoneNumber {
        Objects.requireNonNull(value, "Le numéro est obligatoire");
        // Validation simple : +221 suivi de 9 chiffres
        if (!value.matches("^\\+221[0-9]{9}$")) {
            throw new IllegalArgumentException("Format de numéro invalide (ex: +221770000000)");
        }
    }
}

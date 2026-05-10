package com.ddd.wallet.infra.web.dto;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * DTO de réponse pour exposer les données d'un Wallet via l'API.
 */
public record WalletResponse(
    UUID id,
    String phoneNumber,
    BigDecimal balance,
    String currency
) {}

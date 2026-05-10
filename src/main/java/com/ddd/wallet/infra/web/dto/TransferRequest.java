package com.ddd.wallet.infra.web.dto;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Objet reçu par l'API pour une demande de transfert.
 */
public record TransferRequest(
    UUID senderId,
    UUID receiverId,
    BigDecimal amount,
    String currency
) {}

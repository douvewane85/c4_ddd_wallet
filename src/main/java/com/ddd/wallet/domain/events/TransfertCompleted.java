package com.ddd.wallet.domain.events;

import java.util.UUID;

import com.ddd.wallet.domain.models.Money;

public class TransfertCompleted {
    public record TransferCompleted(UUID senderId, UUID receiverId, Money amount) {}
}

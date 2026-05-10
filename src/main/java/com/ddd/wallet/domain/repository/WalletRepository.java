package com.ddd.wallet.domain.repository;

import java.util.Optional;
import java.util.UUID;

import com.ddd.wallet.domain.models.Wallet;

public interface WalletRepository {
    Optional<Wallet> findById(UUID id);
    void save(Wallet wallet);
}
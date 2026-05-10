package com.ddd.wallet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ddd.wallet.model.Wallet;

import java.util.UUID;

public interface WalletRepository extends JpaRepository<Wallet, UUID> {
}

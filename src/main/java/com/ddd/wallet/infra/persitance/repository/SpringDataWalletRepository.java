package com.ddd.wallet.infra.persitance.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ddd.wallet.infra.persitance.entity.WalletEntity;

@Repository
public interface SpringDataWalletRepository  extends JpaRepository<WalletEntity,UUID> {
   
    
}

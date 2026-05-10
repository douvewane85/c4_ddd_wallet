package com.ddd.wallet.application;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ddd.wallet.domain.models.Wallet;
import com.ddd.wallet.domain.repository.WalletRepository;


@Service
public class ConsulterSoldeUseCase {
      private final WalletRepository walletRepository;

      public ConsulterSoldeUseCase(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
      }

       @Transactional(readOnly = true)
        public Optional<Wallet> execute(UUID id) {
                return walletRepository.findById(id);
        }
}

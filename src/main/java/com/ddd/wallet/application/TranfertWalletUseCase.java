package com.ddd.wallet.application;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ddd.wallet.domain.models.Money;
import com.ddd.wallet.domain.models.Wallet;
import com.ddd.wallet.domain.repository.WalletRepository;

@Service
public class TranfertWalletUseCase {
     private final WalletRepository walletRepository;

      public TranfertWalletUseCase(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
      }

 @Transactional
    public void execute(UUID senderId, UUID receiverId, Money amount) {
        Wallet sender = walletRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Expéditeur introuvable"));
        
        Wallet receiver = walletRepository.findById(receiverId)
                .orElseThrow(() -> new RuntimeException("Destinataire introuvable"));

        sender.debit(amount);
        receiver.credit(amount);

        walletRepository.save(sender);
        walletRepository.save(receiver);
        
    }

}

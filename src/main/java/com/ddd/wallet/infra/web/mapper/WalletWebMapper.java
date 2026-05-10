package com.ddd.wallet.infra.web.mapper;

import org.springframework.stereotype.Component;

import com.ddd.wallet.domain.models.Wallet;
import com.ddd.wallet.infra.web.dto.WalletResponse;

/**
 * Mapper responsable de la conversion entre le Domaine et les DTOs de l'API.
 */
@Component
public class WalletWebMapper {

    public WalletResponse toResponse(Wallet wallet) {
        if (wallet == null) return null;

        return new WalletResponse(
            wallet.getId(),
            wallet.getPhone().value(),
            wallet.getBalance().amount(),
            wallet.getBalance().currency()
        );
    }
}
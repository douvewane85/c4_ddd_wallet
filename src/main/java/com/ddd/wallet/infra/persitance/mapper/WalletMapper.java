package com.ddd.wallet.infra.persitance.mapper;

import org.springframework.stereotype.Component;

import com.ddd.wallet.domain.models.Money;
import com.ddd.wallet.domain.models.PhoneNumber;
import com.ddd.wallet.domain.models.Wallet;
import com.ddd.wallet.infra.persitance.entity.WalletEntity;

/**
 * Mapper responsable de la conversion entre le monde Domaine et le monde Persistence.
 */
@Component
public class WalletMapper {

    public Wallet toDomain(WalletEntity entity) {
        if (entity == null) return null;
        
        return new Wallet(
            entity.getId(),
            new PhoneNumber(entity.getPhoneNumber()),
            Money.xof(entity.getBalance().doubleValue())
        );
    }

    public WalletEntity toEntity(Wallet domain) {
        if (domain == null) return null;

        WalletEntity entity = new WalletEntity();
        entity.setId(domain.getId());
        entity.setPhoneNumber(domain.getPhone().value());
        entity.setBalance(domain.getBalance().amount());
        entity.setDailyTotalSpent(java.math.BigDecimal.ZERO); // À mapper si l'état est géré
        
        return entity;
    }
}

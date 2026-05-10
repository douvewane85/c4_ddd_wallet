package com.ddd.wallet.infra.persitance.adapteur;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.ddd.wallet.domain.models.Wallet;
import com.ddd.wallet.domain.repository.WalletRepository;
import com.ddd.wallet.infra.persitance.mapper.WalletMapper;
import com.ddd.wallet.infra.persitance.repository.SpringDataWalletRepository;

@Component
public class WalletRepositoryAdapteur implements WalletRepository {

    private final SpringDataWalletRepository repository;
    private final WalletMapper mapper;

    public WalletRepositoryAdapteur(SpringDataWalletRepository repository, WalletMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Wallet> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public void save(Wallet wallet) {
        repository.save(mapper.toEntity(wallet));
    }
    
}

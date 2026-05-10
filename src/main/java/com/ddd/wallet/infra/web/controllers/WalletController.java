package com.ddd.wallet.infra.web.controllers;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddd.wallet.application.ConsulterSoldeUseCase;
import com.ddd.wallet.application.TranfertWalletUseCase;
import com.ddd.wallet.domain.models.Money;
import com.ddd.wallet.infra.web.dto.RestResponse;
import com.ddd.wallet.infra.web.dto.TransferRequest;
import com.ddd.wallet.infra.web.dto.WalletResponse;
import com.ddd.wallet.infra.web.mapper.WalletWebMapper;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {
    private final ConsulterSoldeUseCase consulterSoldeUseCase;
    private final TranfertWalletUseCase tranfertWalletUseCase;
    private final WalletWebMapper walletMapper;
    public WalletController(ConsulterSoldeUseCase consulterSoldeUseCase, TranfertWalletUseCase tranfertWalletUseCase,
            WalletWebMapper walletMapper) {
        this.consulterSoldeUseCase = consulterSoldeUseCase;
        this.tranfertWalletUseCase = tranfertWalletUseCase;
        this.walletMapper = walletMapper;
    }

     @PostMapping("/transfer")
    public ResponseEntity<RestResponse<Void>> transfer(@RequestBody TransferRequest request) {
        Money amount = Money.of(request.amount(), request.currency());
        tranfertWalletUseCase.execute(request.senderId(), request.receiverId(), amount);
        return ResponseEntity.ok(RestResponse.success("Transfert effectué avec succès"));
    }

     @GetMapping("/{id}")
    public ResponseEntity<RestResponse<WalletResponse>> getWallet(@PathVariable UUID id) {
       return consulterSoldeUseCase.execute(id)
                .map(wallet -> ResponseEntity.ok(RestResponse.success("Portefeuille trouvé", walletMapper.toResponse(wallet))))
                .orElse(ResponseEntity.status(404).body(RestResponse.error("Portefeuille introuvable")));
    }

    
}

package com.proxidev.coin_transfer_app_api.adapter.in.rest.account;

import com.proxidev.coin_transfer_app_api.adapter.in.rest.account.dto.CreateAccountRequest;
import com.proxidev.coin_transfer_app_api.application.port.in.account.*;
import com.proxidev.coin_transfer_app_api.domain.account.Account;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
    private final CreateAccountUseCase createAccountUseCase;
    private final FindAccountUseCase findAccountUseCase;

    public AccountController(
            CreateAccountUseCase createAccountUseCase,
            FindAccountUseCase findAccountUseCase
          ) {
        this.createAccountUseCase = createAccountUseCase;
        this.findAccountUseCase = findAccountUseCase;
    }

    @PostMapping
    public ResponseEntity<Account> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        // Créer un objet Account à partir du DTO
        Account account = new Account();
        account.setUserId(request.getUserId());
        account.setAccountType(request.getAccountType());
        account.setBalance(request.getBalance());
        account.setActive(request.isActive());
        account.setLocked(request.isLocked());
        
        Account createdAccount = createAccountUseCase.createAccount(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAccount);
    }




    @GetMapping("/search")
    public ResponseEntity<Account> findAccount(@RequestParam String query) {
        Optional<Account> account = findAccountUseCase.findByUserIdOrNumber(query);
        return account.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

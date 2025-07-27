package com.proxidev.coin_transfer_app_api.adapter.in.rest.account;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.proxidev.coin_transfer_app_api.application.port.in.account.UpdateAccountUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proxidev.coin_transfer_app_api.adapter.in.rest.account.dto.CreateAccountRequest;
import com.proxidev.coin_transfer_app_api.adapter.in.rest.account.mapper.AccountMapper;
import com.proxidev.coin_transfer_app_api.application.port.in.account.CreateAccountUseCase;
import com.proxidev.coin_transfer_app_api.application.port.in.account.FindAccountUseCase;
import com.proxidev.coin_transfer_app_api.domain.account.Account;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
    private final CreateAccountUseCase createAccountUseCase;
    private final FindAccountUseCase findAccountUseCase;
    private final UpdateAccountUseCase updateAccountUseCase;

    public AccountController(
		    CreateAccountUseCase createAccountUseCase,
		    FindAccountUseCase findAccountUseCase, UpdateAccountUseCase updateAccountUseCase
    ) {
        this.createAccountUseCase = createAccountUseCase;
        this.findAccountUseCase = findAccountUseCase;
	    this.updateAccountUseCase = updateAccountUseCase;
    }

    @PostMapping
    public ResponseEntity<Account> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        // Créer un objet Account à partir du DTO
        var account = AccountMapper.fromRequest(request);
        Account createdAccount = createAccountUseCase.createAccount(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAccount);
    }


    @GetMapping("/search")
    public ResponseEntity<Account> findAccount(@RequestParam String query) {
        Optional<Account> account = findAccountUseCase.findByUserIdOrNumber(query);
        return account.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Account>> findAllAccounts(
            @RequestParam(name = "page", defaultValue = "0", required = false ) int page,
            @RequestParam(name = "size", defaultValue = "50", required = false) int size) {
        var accounts = findAccountUseCase.findAllAccounts(page, size);
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/id")
    public ResponseEntity<Account> findAccountById(@RequestParam("id") String id) {
        try {
            var accountId = UUID.fromString(id);
            Optional<Account> account = findAccountUseCase.findAccountById(accountId);
            return account.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(@PathVariable UUID id, @Valid @RequestBody CreateAccountRequest request) {
        var account = AccountMapper.fromRequest(request);
        account.setId(id);
        Account updatedAccount = updateAccountUseCase.updateAccount(account);
        return ResponseEntity.ok(updatedAccount);
    }

    @PutMapping("/{id}/lock")
    public ResponseEntity<Boolean> toggleLockAccount(@PathVariable UUID id, @RequestParam boolean lock) {
        Boolean isLocked = updateAccountUseCase.toggleLockAccount(id, lock);
        return ResponseEntity.ok(isLocked);
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<Boolean> toggleActivateAccount(@PathVariable UUID id, @RequestParam boolean activate) {
        Boolean isActive = updateAccountUseCase.toggleActiveAccount(id, activate);
        return ResponseEntity.ok(isActive);
    }
}

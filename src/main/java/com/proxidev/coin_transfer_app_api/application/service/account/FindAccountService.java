package com.proxidev.coin_transfer_app_api.application.service.account;

import com.proxidev.coin_transfer_app_api.application.port.in.account.FindAccountUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.account.AccountRepository;
import com.proxidev.coin_transfer_app_api.domain.account.Account;

import java.util.Objects;
import java.util.Optional;

public class FindAccountService implements FindAccountUseCase {
    private final AccountRepository accountRepository;

    public FindAccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Optional<Account> findByUserIdOrNumber(String query) {
        Objects.requireNonNull(query, "Query must not be null");
        if (query.length() < 6) {
            throw new IllegalArgumentException("Query must be at least 6 characters long");
        }
        return accountRepository.findByUserIdOrNumber(query.trim());
    }
}

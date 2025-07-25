package com.proxidev.coin_transfer_app_api.application.ports.ports.use_cases;

import com.proxidev.coin_transfer_app_api.domain.account.Account;
import com.proxidev.coin_transfer_app_api.application.ports.ports.in.AccountService;

import java.util.Optional;

public class AccountServiceImpl implements AccountService {
    @Override
    public Account createAccount(Account account) {
        return null;
    }

    @Override
    public Account updateAccount(Account account) {
        return null;
    }

    @Override
    public Optional<Account> getAccount(String accountNumber) {
        return Optional.empty();
    }
}

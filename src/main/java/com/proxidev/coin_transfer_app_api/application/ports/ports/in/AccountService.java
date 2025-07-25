package com.proxidev.coin_transfer_app_api.application.ports.ports.in;

import com.proxidev.coin_transfer_app_api.domain.account.Account;

import java.util.Optional;

public interface AccountService {
    Account createAccount(Account account);
    Account updateAccount(Account account);
    Optional<Account> getAccount(String accountNumber);

}

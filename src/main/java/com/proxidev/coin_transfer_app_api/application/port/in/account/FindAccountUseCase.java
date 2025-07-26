package com.proxidev.coin_transfer_app_api.application.port.in.account;

import com.proxidev.coin_transfer_app_api.domain.account.Account;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FindAccountUseCase {
    Optional<Account> findByUserIdOrNumber(String query);

    Optional<Account> findAccountById(UUID id);

    Optional<Account> findAccountByAccountNumber(String accountNumber);

    List<Account> findAllAccounts(int page, int size);

    Account updateAccount(Account account);

    Boolean toggleActiveAccount(UUID id, Boolean active);

    Boolean toggleLockAccount(UUID id, Boolean lock);

}

package com.proxidev.coin_transfer_app_api.application.port.out.account;

import java.util.Optional;
import java.util.UUID;

import com.proxidev.coin_transfer_app_api.domain.account.Account;

public interface AccountRepository {
    Account save(Account account);
    Optional<Account> findById(UUID id);
    Optional<Account> findByUserIdOrNumber(String query);
    Account update(Account account, UUID id);
}

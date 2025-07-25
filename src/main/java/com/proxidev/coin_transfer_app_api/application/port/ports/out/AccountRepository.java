package com.proxidev.coin_transfer_app_api.application.port.ports.out;

import com.proxidev.coin_transfer_app_api.domain.account.Account;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {
    Account save(Account account);
    Optional<Account> findById(UUID id);
    Optional<Account> findByAccountNumber(String accountNumber);
    
}

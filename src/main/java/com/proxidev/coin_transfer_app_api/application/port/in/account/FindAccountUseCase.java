package com.proxidev.coin_transfer_app_api.application.port.in.account;

import com.proxidev.coin_transfer_app_api.domain.account.Account;

import java.util.Optional;

public interface FindAccountUseCase {
    Optional<Account> findByUserIdOrNumber(String query);
}

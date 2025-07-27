package com.proxidev.coin_transfer_app_api.application.port.in.account;

import com.proxidev.coin_transfer_app_api.domain.account.Account;

import java.util.UUID;

public interface UpdateAccountUseCase {
	Account updateAccount(Account account);

	Boolean toggleActiveAccount(UUID id, Boolean active);

	Boolean toggleLockAccount(UUID id, Boolean lock);
}

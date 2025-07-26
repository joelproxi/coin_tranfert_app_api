package com.proxidev.coin_transfer_app_api.application.service.account;

import com.proxidev.coin_transfer_app_api.application.port.in.account.UpdateAccountUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.account.AccountRepository;
import com.proxidev.coin_transfer_app_api.domain.account.Account;

import java.util.Objects;
import java.util.UUID;

public class UpdateAccountService implements UpdateAccountUseCase {
	private final AccountRepository accountRepository;

	public UpdateAccountService(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}

	@Override
	public Account updateAccount(Account account) {
		Objects.requireNonNull(account.getUserId(), "User Id must not be null");
		Objects.requireNonNull(account.getId(), "Id must not be null");
		var existingAccount = accountRepository.findById(account.getId())
				.orElseThrow(() -> new IllegalArgumentException("Account not found"));
		account.setId(existingAccount.getId());
		return accountRepository.save(account);
	}

	@Override
	public Boolean toggleActiveAccount(UUID id, Boolean active) {
		Objects.requireNonNull(id, "Id must not be null");
		Objects.requireNonNull(active, "Active must not be null");
		Account account = accountRepository.findById(id).orElseThrow(
				() -> new IllegalArgumentException("Account not found")
		);
		account.setActive(active);
		accountRepository.save(account);
		return true;
	}

	@Override
	public Boolean toggleLockAccount(UUID id, Boolean lock) {
		Objects.requireNonNull(id, "Id must not be null");
		Objects.requireNonNull(lock, "Lock must not be null");
		Account account = accountRepository.findById(id).orElseThrow(
				() -> new IllegalArgumentException("Account not found")
		);
		account.setLocked(lock);
		accountRepository.save(account);
		return true;
	}

}

package com.proxidev.coin_transfer_app_api.application.service.account;

import com.proxidev.coin_transfer_app_api.application.port.in.account.CreateAccountUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.account.AccountRepository;
import com.proxidev.coin_transfer_app_api.domain.account.Account;
import com.proxidev.coin_transfer_app_api.domain.money.Money;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class CreateAccountService implements CreateAccountUseCase {
	private final AccountRepository accountRepository;

	public CreateAccountService(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}

	@Override
	public Account createAccount(Account account) {
		Objects.requireNonNull(account.getUserId(), "User ID must not be null");
		Objects.requireNonNull(account.getAccountType(), "Account type must not be null");
		Objects.requireNonNull(account.getBalance(), "Account balance must not be null");

		Account newAccount = new Account(
				UUID.randomUUID(),
				account.getBalance(),
				account.getUserId(),
				this.generateAccountNumber(account.getBalance()),
				true,
				false,
				account.getAccountType(),
				LocalDateTime.now(),
				LocalDateTime.now()
		);

		return accountRepository.save(newAccount);
	}

	private String generateAccountNumber(Money money) {
		return "CM-" + money.currency() + "-" + ThreadLocalRandom.current().nextInt(10, 99);
	}
}

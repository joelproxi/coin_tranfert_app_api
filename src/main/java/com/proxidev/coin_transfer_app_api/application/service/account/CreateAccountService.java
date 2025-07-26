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

		// Créer un nouvel objet Account sans ID (laissé à JPA)
		Account newAccount = new Account(
				null, // ID sera généré par JPA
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
		int part1 = ThreadLocalRandom.current().nextInt(10, 99);
		int part2 = ThreadLocalRandom.current().nextInt(10, 99);
		return String.format("CM-%s-%s-%s",
				money.currency().toString().replace(".", ""),
				part1,
				part2
		);


	}
}

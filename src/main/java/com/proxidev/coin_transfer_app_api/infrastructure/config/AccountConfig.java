package com.proxidev.coin_transfer_app_api.infrastructure.config;

import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.repository.AccountJpaRepository;
import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.repository.AccountRepositoryImpl;
import com.proxidev.coin_transfer_app_api.application.port.in.account.CreateAccountUseCase;
import com.proxidev.coin_transfer_app_api.application.port.in.account.FindAccountUseCase;
import com.proxidev.coin_transfer_app_api.application.port.in.account.UpdateAccountUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.account.AccountRepository;
import com.proxidev.coin_transfer_app_api.application.service.account.CreateAccountService;
import com.proxidev.coin_transfer_app_api.application.service.account.FindAccountService;
import com.proxidev.coin_transfer_app_api.application.service.account.UpdateAccountService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AccountConfig {

	@Bean
	public AccountRepository accountRepository(AccountJpaRepository accountJpaRepository) {
		return new AccountRepositoryImpl(accountJpaRepository);
	}

	@Bean
	public CreateAccountUseCase createAccountUseCase(AccountRepository accountRepository) {
		return new CreateAccountService(accountRepository);
	}

	@Bean
	public FindAccountUseCase findAccountUseCase(AccountRepository accountRepository) {
		return new FindAccountService(accountRepository);
	}

	@Bean
	public UpdateAccountUseCase updateAccountUseCase(AccountRepository accountRepository) {
		return new UpdateAccountService(accountRepository);
	}
}

package com.proxidev.coin_transfer_app_api.infrastructure.config;

import com.proxidev.coin_transfer_app_api.application.port.in.account.CreateAccountUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.account.AccountRepository;
import com.proxidev.coin_transfer_app_api.application.service.account.CreateAccountService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AccountConfig {

	@Bean
	public AccountRepository accountRepository() {}

	@Bean
	public CreateAccountUseCase createAccountUseCase(AccountRepository accountRepository) {
		return new CreateAccountService(accountRepository);
	}
}

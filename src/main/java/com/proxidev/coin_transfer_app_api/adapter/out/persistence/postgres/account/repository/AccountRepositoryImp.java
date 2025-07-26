package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.repository;

import java.util.Optional;
import java.util.UUID;

import com.proxidev.coin_transfer_app_api.application.port.out.account.AccountRepository;
import com.proxidev.coin_transfer_app_api.domain.account.Account;

public class AccountRepositoryImp implements AccountRepository {
	@Override
	public Account save(Account account) {
		return null;
	}

	@Override
	public Optional<Account> findById(UUID id) {
		return Optional.empty();
	}

	@Override
	public Optional<Account> findByUserIdOrNumber(String query) {
		return Optional.empty();
	}

	@Override
	public Account update(Account account, UUID id) {
		return null;
	}
}

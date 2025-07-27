package com.proxidev.coin_transfer_app_api.adapter.in.rest.account.mapper;

import com.proxidev.coin_transfer_app_api.adapter.in.rest.account.dto.CreateAccountRequest;
import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.entity.AccountEntity;
import com.proxidev.coin_transfer_app_api.domain.account.Account;

public class AccountMapper {

	public static Account toDomain(AccountEntity entity) {
		if (entity == null) {
			return null;
		}

		return new Account(
				entity.getId(),
				entity.getBalance(),
				entity.getUserId(),
				entity.getAccountNumber(),
				entity.isActive(),
				entity.isLocked(),
				entity.getAccountType(),
				entity.getCreatedAt(),
				entity.getUpdatedAt()
		);
	}

	public static AccountEntity toEntity(Account domain) {
		if (domain == null) {
			return null;
		}

		AccountEntity entity = new AccountEntity();
		// Ne pas définir l'ID pour les nouvelles entités (laissé à JPA)
		if (domain.getId() != null) {
			entity.setId(domain.getId());
		}
		entity.setBalance(domain.getBalance());
		entity.setUserId(domain.getUserId());
		entity.setAccountNumber(domain.getAccountNumber());
		entity.setActive(domain.isActive());
		entity.setLocked(domain.isLocked());
		entity.setAccountType(domain.getAccountType());
		entity.setCreatedAt(domain.getCreatedAt());
		entity.setUpdatedAt(domain.getUpdatedAt());
		
		// Initialiser la version pour les nouvelles entités
		if (domain.getId() == null) {
			entity.setVersion(0L);
		}

		return entity;
	}

	public static Account fromRequest(CreateAccountRequest request) {
		if (request == null) {
			return null;
		}
		Account account = new Account();
		account.setUserId(request.getUserId());
		account.setAccountType(request.getAccountType());
		account.setBalance(request.getBalance());
		account.setActive(request.isActive());
		account.setLocked(request.isLocked());
		return account;
	}
}

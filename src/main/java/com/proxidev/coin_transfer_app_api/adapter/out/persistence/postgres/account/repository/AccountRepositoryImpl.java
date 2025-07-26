package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.repository;

import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.entity.AccountEntity;
import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.mapper.AccountMapper;
import com.proxidev.coin_transfer_app_api.application.port.out.account.AccountRepository;
import com.proxidev.coin_transfer_app_api.domain.account.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class AccountRepositoryImpl implements AccountRepository {
	private final AccountJpaRepository accountJpaRepository;

	public AccountRepositoryImpl(AccountJpaRepository accountJpaRepository) {
		this.accountJpaRepository = accountJpaRepository;
	}

	@Override
	public Account save(Account account) {
		var entity = AccountMapper.toEntity(account);
		var savedEntity = accountJpaRepository.save(entity);
		return AccountMapper.toDomain(savedEntity);
	}

	@Override
	public Optional<Account> findById(UUID id) {
		return accountJpaRepository.findById(id).map(AccountMapper::toDomain);
	}

	@Override
	public Optional<Account> findByUserIdOrNumber(String query) {
		try {
			UUID userId = UUID.fromString(query);
			return accountJpaRepository.findByUserIdOrNumber(userId, query)
					.map(AccountMapper::toDomain);
		}catch (IllegalArgumentException e) {
			return accountJpaRepository.findByUserIdOrAccountNumberContaining(null, query)
					.map(AccountMapper::toDomain);
		}
	}

	@Override
	public Account update(Account account, UUID id) {
		var existingAccount = accountJpaRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Account not found"));

		var updatedEntity = AccountMapper.toEntity(account);
		updatedEntity.setId(existingAccount.getId());
		var savedEntity = accountJpaRepository.save(updatedEntity);
		return AccountMapper.toDomain(savedEntity);
	}

	@Override
	public Boolean toggleLockAccount(UUID id, boolean lock) {
		Objects.requireNonNull(id, " id cannot be null");
		var existingAccount = accountJpaRepository.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
		existingAccount.setLocked(lock);
		var savedAccount =  accountJpaRepository.save(existingAccount);
		return savedAccount.isLocked();
	}

	@Override
	public Boolean toggleActivateAccount(UUID id, boolean activate) {
		Objects.requireNonNull(id, " id cannot be null");
		var existingAccount = accountJpaRepository.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
		existingAccount.setActive(activate);
		var savedAccount =  accountJpaRepository.save(existingAccount);
		return savedAccount.isActive();
	}

	@Override
	public List<Account> findAll(int page, int size) {
		Sort sort = Sort.by(Sort.Direction.ASC, "id");
		Pageable pageable = PageRequest.of(page, size, sort);
		Page<AccountEntity> accountEntitiesPage = accountJpaRepository.findAll(pageable);
		return accountEntitiesPage.getContent().stream().map(AccountMapper::toDomain).toList();
	}
}

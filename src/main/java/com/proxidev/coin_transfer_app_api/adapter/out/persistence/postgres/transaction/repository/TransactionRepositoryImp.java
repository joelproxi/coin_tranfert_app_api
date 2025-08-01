package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.transaction.repository;

import com.proxidev.coin_transfer_app_api.application.port.out.transaction.TransactionRepository;
import com.proxidev.coin_transfer_app_api.domain.transaction.Transaction;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class TransactionRepositoryImp implements TransactionRepository {
	private final TransactionJpaRepository transactionJpaRepository;

	public TransactionRepositoryImp(TransactionJpaRepository transactionJpaRepository) {
		this.transactionJpaRepository = transactionJpaRepository;
	}

	@Override
	public Transaction save(Transaction transaction) {
		Objects.requireNonNull(transaction, "Transaction must not be null");
		return null;
	}

	@Override
	public Transaction findById(UUID id) {
		return null;
	}

	@Override
	public void deleteById(UUID id) {

	}

	@Override
	public Transaction update(Transaction transaction) {
		return null;
	}

	@Override
	public boolean existsById(UUID id) {
		return false;
	}

	@Override
	public List<Transaction> findBySender(UUID senderId) {
		return List.of();
	}

	@Override
	public List<Transaction> findByReceiver(UUID senderId, UUID receiverId) {
		return List.of();
	}

	@Override
	public List<Transaction> findAllByUser(int page, int size, UUID userId) {
		return List.of();
	}

	@Override
	public List<Transaction> findAllByCountry(int page, int size, String countryCode) {
		return List.of();
	}

	@Override
	public List<Transaction> unsyncedList() {
		return List.of();
	}
}

package com.proxidev.coin_transfer_app_api.application.service.transaction;

import com.proxidev.coin_transfer_app_api.application.port.in.transaction.CreateTransactionUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.transaction.TransactionRepository;
import com.proxidev.coin_transfer_app_api.domain.transaction.Transaction;

public class CreateTransactionService implements CreateTransactionUseCase {
	private final TransactionRepository transactionRepository;

	public CreateTransactionService(TransactionRepository transactionRepository) {
		this.transactionRepository = transactionRepository;
	}

	@Override
	public Transaction save(Transaction transaction) {
		return transactionRepository.save(transaction);
	}
}

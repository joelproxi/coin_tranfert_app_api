package com.proxidev.coin_transfer_app_api.application.port.in.transaction;

import com.proxidev.coin_transfer_app_api.domain.transaction.Transaction;

public interface CreateTransactionUseCase {
	Transaction save(Transaction transaction);
}

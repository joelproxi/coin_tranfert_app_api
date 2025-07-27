package com.proxidev.coin_transfer_app_api.domain.transaction;

import lombok.Getter;

@Getter
public enum TransactionType {
	TRANSFER("Transfer"),
	DEPOSIT("Deposit"),
	WITHDRAWAL("Withdrawal");

	private final String description;

	TransactionType(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return description;
	}
}

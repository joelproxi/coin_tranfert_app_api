package com.proxidev.coin_transfer_app_api.domain.transaction;

import lombok.Getter;

@Getter
public enum TranStatus {
	PENDING("Pending"),
	COMPLETED("Completed"),
	FAILED("Failed"),
	CANCELLED("Cancelled");

	private final String description;

	TranStatus(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return description;
	}
}
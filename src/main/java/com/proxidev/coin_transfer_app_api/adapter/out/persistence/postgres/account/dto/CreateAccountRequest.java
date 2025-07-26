package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class CreateAccountRequest {
	@NotNull(message = "User ID is required")
	private UUID userId;

	@NotNull(message = "Account number is required")
	private String accountNumber;

	@NotNull(message = "Account type is required")
	private String accountType;
}

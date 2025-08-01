package com.proxidev.coin_transfer_app_api.adapter.in.rest.transaction.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateTransactionRequest(
		String senderAccountId,
		String receiverAccountId,
		@NotNull(message = "Amount can be null") BigDecimal amount,
		@NotNull(message = "Currency can be null") String currency,
		String transactionType,
		String description,
		@NotNull Boolean offline,
		@NotNull String encryptedPayload

) {
}

package com.proxidev.coin_transfer_app_api.domain.transaction;

import com.proxidev.coin_transfer_app_api.domain.AccountIdentifier;
import com.proxidev.coin_transfer_app_api.domain.money.Money;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
	private UUID id;
	private AccountIdentifier senderAccount;
	private AccountIdentifier receiverAccount;
	private Money balance;
	private TransactionType transactionType;
	private TranStatus status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private Boolean offline;
	private String encryptedPayload;
	private String initiatorSignature;
	private String counterpartySignature;
	private String initiatorDeviceId;
	private String counterpartyDeviceId;

	public String toString() {
		return String.format("<Transaction id=%s sender=%s receiver=%s balance=%s currency=%s status=%s type=%s createdAt=%s updatedAt=%s offline=%s>",
				id,
				senderAccount != null ? senderAccount.toString() : "null",
				receiverAccount != null ? receiverAccount.toString() : "null",
				balance != null ? balance.amount().toString(): "null",
				balance != null ? balance.currency().toString() : "null",
				status != null ? status.toString() : "null",
				transactionType != null ? transactionType.getDescription() : "null",
				createdAt,
				updatedAt,
				offline);
	}
}

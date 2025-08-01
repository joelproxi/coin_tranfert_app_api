package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.transaction.entity;


import com.proxidev.coin_transfer_app_api.domain.transaction.TranStatus;
import com.proxidev.coin_transfer_app_api.domain.transaction.TransactionType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;



@Table(name = "transactions")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class TransactionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	private UUID senderAccountId;

	private UUID receiverAccountId;

	@Column(nullable = false, precision = 10, scale = 2, name = "balance_amount", length = 10)
	private BigDecimal amount;

	@Column(nullable = false, name = "balance_currency", length = 3)
	private String currency;

	@Column(nullable = false, name = "transaction_type")
	@Enumerated(EnumType.STRING)
	private TransactionType transactionType;

	@Column(nullable = false, name = "transaction_status")
	@Enumerated(EnumType.STRING)
	private TranStatus tranStatus;

	@CreationTimestamp
	private LocalDateTime createdAt;

	@UpdateTimestamp
	private LocalDateTime updatedAt;

	private Boolean offline;

	private String encryptedPayload;

	private String initiatorSignature;

	private String counterpartySignature;

	private String initiatorDeviceId;

	private String counterpartyDeviceId;
}

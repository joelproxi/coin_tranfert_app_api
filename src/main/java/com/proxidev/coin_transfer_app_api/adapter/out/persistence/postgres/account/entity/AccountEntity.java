package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.entity;

import com.proxidev.coin_transfer_app_api.domain.account.AccountType;
import com.proxidev.coin_transfer_app_api.domain.money.Money;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "accounts")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AccountEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@Embedded
	@AttributeOverrides({
		@AttributeOverride(name = "amount", column = @Column(name = "balance_amount")),
		@AttributeOverride(name = "currency", column = @Column(name = "balance_currency"))
	})
	private Money balance;

	@Column(name = "user_id", nullable = false)
	private UUID userId;

	@Column(name = "account_number", nullable = false, unique = true)
	private String accountNumber;

	@Column(name = "is_active", nullable = false)
	private boolean isActive;

	@Column(name = "is_locked", nullable = false)
	private boolean isLocked;

	@Column(name = "account_type", nullable = false)
	@Enumerated(EnumType.STRING)
	private AccountType accountType;

	@Column(name = "created_at", nullable = false, updatable = false)
	@CreationTimestamp
	private LocalDateTime createdAt;

	@Column(name = "updated_at", nullable = false)
	@UpdateTimestamp
	private LocalDateTime updatedAt;

	@Version
	@Column(name = "version", nullable = false)
	private Long version;
}

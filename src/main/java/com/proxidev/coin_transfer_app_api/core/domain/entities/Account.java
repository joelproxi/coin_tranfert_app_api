package com.proxidev.coin_transfer_app_api.core.domain.entities;

import com.proxidev.coin_transfer_app_api.core.domain.valueobjects.Money;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Account {
    private UUID id;
    private Money balance;
    private UUID userId;
    private String accountNumber;
    private boolean isActive;
    private boolean isLocked;
    private AccountType accountType = AccountType.CUSTOMER_ACCOUNT;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

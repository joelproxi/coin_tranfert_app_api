package com.proxidev.coin_transfer_app_api.adapter.in.rest.account.dto;

import com.proxidev.coin_transfer_app_api.domain.account.AccountType;
import com.proxidev.coin_transfer_app_api.domain.money.Money;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateAccountRequest {
    private UUID id;
    @NotNull(message = "User ID is required")
    private UUID userId;
    
    @NotNull(message = "Account type is required")
    private AccountType accountType;
    
    @NotNull(message = "Balance amount is required")
    private BigDecimal amount;
    
    @NotNull(message = "Currency is required")
    private String currency;
    
    private boolean isActive = true;
    private boolean isLocked = false;
    
    public Money getBalance() {
        return new Money(Currency.getInstance(currency), amount);
    }
} 
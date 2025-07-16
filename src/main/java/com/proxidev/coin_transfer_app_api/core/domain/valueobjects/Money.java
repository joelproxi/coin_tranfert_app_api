package com.proxidev.coin_transfer_app_api.core.domain.valueobjects;

import java.math.BigDecimal;

public class Money {
    private BigDecimal amount;

    public Money(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
       this.amount = amount;
    }

    public Money add(Money other) {
        return new Money(amount.add(other.amount));
    }

    public Money subtract(Money other) {
        return new Money(amount.subtract(other.amount));
    }

    public boolean lessThan(Money other) {
        return amount.compareTo(other.amount) < 0;
    }

    public boolean greaterThan(Money other) {
        return amount.compareTo(other.amount) > 0;
    }
}

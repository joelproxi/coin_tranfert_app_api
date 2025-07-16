package com.proxidev.coin_transfer_app_api.core.domain.valueobjects;

import java.math.BigDecimal;

public class Money {
    private BigDecimal amount;
    private String currency;

    public Money(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        if ((currency == null) || ( currency.length() != 3 )) {
            throw new IllegalArgumentException("Currency does not exist");
        }
       this.amount = amount;
    }

    public Money add(Money other) {
        if (currency != other.currency) {
            throw new IllegalArgumentException("Currency does not match");
        }
        return new Money(amount.add(other.amount));
    }

    public Money subtract(Money other) {
        if (currency != other.currency) {
            throw new IllegalArgumentException("Currency does not match");
        }
        if (amount.compareTo(other.amount) < 0) {
            throw new IllegalArgumentException("Amount result cannot be negative");
        }
        return new Money(amount.subtract(other.amount));
    }

    public boolean lessThan(Money other) {
        return amount.compareTo(other.amount) < 0;
    }

    public boolean greaterThan(Money other) {
        return amount.compareTo(other.amount) > 0;
    }
}

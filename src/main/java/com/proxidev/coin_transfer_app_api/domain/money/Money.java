package com.proxidev.coin_transfer_app_api.domain.money;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

public record Money(
        Currency currency,
        BigDecimal amount
){
    public Money {
        Objects.requireNonNull(currency, "Currency must not be null");
        Objects.requireNonNull(amount, "Amount must not be null");

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount must not be negative");
        }
        if (amount.scale() > currency.getDefaultFractionDigits()) {
            throw new IllegalArgumentException(("Scale of amount %s is greater " +
                    "than the number of fraction digits used with currency %s")
                    .formatted(amount, currency));
        }

    }

    public static Money of(Currency currency, int major, int minor) {
        Objects.requireNonNull(currency, "Currency must not be null");
        int scale = currency.getDefaultFractionDigits();
        return new Money(
                currency,
                BigDecimal.valueOf(major).add(BigDecimal.valueOf(minor, scale))
        );
    }

    public Money add(Money money) {
        Objects.requireNonNull(money, "Money must not be null");
        checkSameCurrency(money);

        return new Money(
                this.currency,
                this.amount.add(money.amount)
        );
    }

    public Money subtract(Money money) {
        Objects.requireNonNull(money, "Money must not be null");
        checkSameCurrency(money);

        if (this.amount.compareTo(money.amount) < 0) {
            throw new IllegalArgumentException("Cannot subtract a larger amount from a smaller one");
        }

        return new Money(
                this.currency,
                this.amount.subtract(money.amount)
        );
    }

    private void checkSameCurrency(Money money) {
        if (!this.currency.equals(money.currency)) {
            throw new IllegalArgumentException("Money must have the same currency");
        }
    }
}


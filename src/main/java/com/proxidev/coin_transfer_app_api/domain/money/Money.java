package com.proxidev.coin_transfer_app_api.domain.money;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Objects;

public record Money(
        Currency currency,
        BigDecimal amount
){
    public Money {
        Objects.requireNonNull(currency, "Currency must not be null");
        Objects.requireNonNull(amount, "Amount must not be null");
        int scale = currency.getDefaultFractionDigits();
        BigDecimal rounded = amount.setScale(scale, RoundingMode.HALF_UP);

        if (rounded.scale() > scale) {
            throw new IllegalArgumentException("Amount must not have more than %d decimal places".formatted(scale));
        }

        if (rounded.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount must not be negative");
        }
        if (rounded.scale() > currency.getDefaultFractionDigits()) {
            throw new IllegalArgumentException(("Scale of amount %s is greater " +
                    "than the number of fraction digits used with currency %s")
                    .formatted(amount, currency));
        }

    }

    public static Money of(Currency currency, Number amount) {
        Objects.requireNonNull(currency, "Currency must not be null");
        Objects.requireNonNull(amount, "Amount must not be null");
        BigDecimal decimalValue = amount instanceof BigDecimal bd
                ? bd
                : new BigDecimal(amount.toString());
        return new Money(
                currency,
                decimalValue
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

    public String format() {
        NumberFormat format = NumberFormat.getCurrencyInstance();
        format.setCurrency(this.currency);
        format.setMaximumFractionDigits(this.currency.getDefaultFractionDigits());
        format.setMinimumFractionDigits(this.currency.getDefaultFractionDigits());
        return format.format(this.amount);
    }

    @Override
    public String toString() {
        return this.format();
    }
}


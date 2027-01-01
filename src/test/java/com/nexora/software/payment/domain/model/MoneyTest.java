package com.nexora.software.payment.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {
    private static final Currency EUR = Currency.getInstance("EUR");

    @Test
    void shouldCreateMoneyWithPositiveAmount() {
        BigDecimal amount = new BigDecimal("100.00");

        Money money = new Money(amount, EUR);

        assertEquals(amount, money.amount());
        assertEquals(EUR, money.currency());
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "0.00", "-0.01", "-100"})
    void shouldRejectNonPositiveAmount(String value) {
        BigDecimal amount = new BigDecimal(value);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Money(amount, EUR)
        );

        assertEquals("Amount must be positive", exception.getMessage());
    }

    @Test
    void shouldRejectNullAmount() {
        NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new Money(null, EUR)
        );
        assertEquals("Amount is required", exception.getMessage());
    }

    @Test
    void shouldRejectNullCurrency() {
        NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new Money(BigDecimal.TEN, null)
        );
        assertEquals("Currency is required", exception.getMessage());
    }
}
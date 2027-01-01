package com.nexora.software.payment.domain.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {
    private static final AccountId ACCOUNT_ID = new AccountId("123456789");
    private static final Money MONEY = new Money(new BigDecimal("100.00"), Currency.getInstance("EUR"));
    private static final Instant CREATED_AT = Instant.parse("2026-01-15T10:30:00Z");

    @Test
    void shouldCreatePaymentSuccessfully() {
        Payment payment = Payment.create(ACCOUNT_ID, MONEY, CREATED_AT);

        assertNotNull(payment.getId());
        assertNotNull(payment.getAccountId());
        assertNotNull(payment.getMoney());
        assertEquals(PaymentStatus.INITIATED, payment.getStatus());
        assertEquals(CREATED_AT, payment.getCreatedAt());
    }

    @Test
    void shouldCreateDistinctPaymentsWithSameInput() {
        Payment payment01 = Payment.create(ACCOUNT_ID, MONEY, CREATED_AT);
        Payment payment02 = Payment.create(ACCOUNT_ID, MONEY, CREATED_AT);

        assertNotEquals(payment01.getId(), payment02.getId());
    }

    @Test
    void shouldRejectNullAccountId() {
        assertThrows(
                NullPointerException.class,
                () -> Payment.create(null, MONEY, CREATED_AT)
        );
    }

    @Test
    void shouldRejectNullMoney() {
        assertThrows(
                NullPointerException.class,
                () -> Payment.create(ACCOUNT_ID, null, CREATED_AT)
        );
    }

    @Test
    void shouldRejectNullCreatedAt() {
        assertThrows(
                NullPointerException.class,
                () -> Payment.create(ACCOUNT_ID, MONEY, null)
        );
    }
}

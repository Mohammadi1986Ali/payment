package com.nexora.software.payment.domain.model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class AccountIdTest {
    @ParameterizedTest
    @ValueSource(strings = {"123456789", "000123456", "ACC-123"})
    void shouldCreateValidAccountId(String value) {
        AccountId accountId = new AccountId(value);

        assertEquals(value, accountId.value());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\t", "\n"})
    void shouldRejectNullOrBlankAccountId(String value) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new AccountId(value)
        );
        assertEquals("Account Id is required", exception.getMessage());
    }
}
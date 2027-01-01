package com.nexora.software.payment.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentIdTest {
    @Test
    void shouldGenerateUniquePaymentIds() {
        PaymentId paymentId01 = PaymentId.generate();
        PaymentId paymentId02 = PaymentId.generate();

        assertNotNull(paymentId01.value());
        assertNotNull(paymentId02.value());
        assertNotEquals(paymentId01, paymentId02);
    }

    @Test
    void shouldRejectNullPaymentId() {
        NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new PaymentId(null)
        );
        assertEquals("Payment Id is required", exception.getMessage());
    }
}
package com.nexora.software.payment.domain.model;

import java.util.Objects;
import java.util.UUID;

public record PaymentId(UUID value) {

    public PaymentId {
        Objects.requireNonNull(value, "Payment Id is required");
    }

    public static PaymentId generate() {
        return new PaymentId(UUID.randomUUID());
    }
}

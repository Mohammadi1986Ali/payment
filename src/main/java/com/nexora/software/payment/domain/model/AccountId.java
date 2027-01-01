package com.nexora.software.payment.domain.model;

public record AccountId(String value) {
    public AccountId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Account Id is required");
        }
    }
}

package com.nexora.software.payment.domain.model;

import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public final class Payment {

    private final PaymentId id;
    private final AccountId accountId;
    private final Money money;
    private final PaymentStatus status;
    private final Instant createdAt;

    private Payment(
            PaymentId id,
            AccountId accountId,
            Money money,
            PaymentStatus status,
            Instant createdAt) {

        this.id = Objects.requireNonNull(id);
        this.accountId = Objects.requireNonNull(accountId);
        this.money = Objects.requireNonNull(money);
        this.status = Objects.requireNonNull(status);
        this.createdAt = Objects.requireNonNull(createdAt);
    }

    public static Payment create(
            AccountId accountId,
            Money money,
            Instant createdAt) {

        return new Payment(
                PaymentId.generate(),
                accountId,
                money,
                PaymentStatus.INITIATED,
                createdAt
        );
    }

}

package com.nexora.software.payment.domain.service;

import com.nexora.software.payment.domain.model.AccountId;
import com.nexora.software.payment.domain.model.Money;
import com.nexora.software.payment.domain.model.Payment;
import com.nexora.software.payment.domain.port.api.PaymentService;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.temporal.ChronoUnit;

@RequiredArgsConstructor
public class PaymentDomainService implements PaymentService {
    private final Clock clock;

    @Override
    public Payment createPayment(AccountId accountId, Money money) {
        return Payment.create(accountId,
                money,
                clock.instant().truncatedTo(ChronoUnit.MICROS));
    }
}

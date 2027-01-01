package com.nexora.software.payment.application;

import com.nexora.software.payment.domain.model.AccountId;
import com.nexora.software.payment.domain.model.Money;
import com.nexora.software.payment.domain.model.Payment;
import com.nexora.software.payment.domain.port.api.PaymentService;
import com.nexora.software.payment.domain.port.spi.PaymentRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PaymentApplicationService {
    private final PaymentService paymentService;
    private final PaymentRepository paymentRepository;

    public Payment createPayment(AccountId accountId, Money money) {
        Payment payment = paymentService.createPayment(accountId, money);
        return paymentRepository.save(payment);
    }
}

package com.nexora.software.payment.domain.port.api;

import com.nexora.software.payment.domain.model.AccountId;
import com.nexora.software.payment.domain.model.Money;
import com.nexora.software.payment.domain.model.Payment;

public interface PaymentService {

    Payment createPayment(AccountId accountId, Money money);
}
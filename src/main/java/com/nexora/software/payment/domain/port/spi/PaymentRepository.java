package com.nexora.software.payment.domain.port.spi;

import com.nexora.software.payment.domain.model.Payment;

public interface PaymentRepository {

    Payment save(Payment payment);
}
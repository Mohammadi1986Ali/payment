package com.nexora.software.payment.infrastructure.web.controller;

import com.nexora.software.payment.application.PaymentApplicationService;
import com.nexora.software.payment.infrastructure.web.api.PaymentApi;
import com.nexora.software.payment.infrastructure.web.dto.CreatePaymentRequest;
import com.nexora.software.payment.infrastructure.web.dto.CreatePaymentResponse;
import com.nexora.software.payment.infrastructure.web.mapper.PaymentApiMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PaymentController implements PaymentApi {
    private final PaymentApplicationService service;
    private final PaymentApiMapper mapper;


    @Override
    public ResponseEntity<CreatePaymentResponse> createPayment(CreatePaymentRequest createPaymentRequest) {
        return null;
    }
}

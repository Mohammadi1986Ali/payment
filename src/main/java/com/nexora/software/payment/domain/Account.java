package com.nexora.software.payment.domain;

import java.math.BigDecimal;
import java.util.UUID;

public class Account {
    private UUID id;
    private String accountNumber;
    private BigDecimal balance;
    private String currency;
    private boolean active;
}

package com.example;

import java.math.BigDecimal;

public class paymentService {
    public boolean processPayment(Payment payment) {
        if (payment == null || payment.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        payment.setStatus("APPROVED_B");
        return true;
    }
}

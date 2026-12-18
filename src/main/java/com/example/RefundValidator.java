package com.example;

import java.math.BigDecimal;

public class RefundValidator {
    public boolean isValidRefund(Payment payment, BigDecimal refundAmount) {
        if (payment == null || refundAmount == null) {
            return false;
        }
        if (!"COMPLETED".equals(payment.getStatus())) {
            return false;
        }
        return refundAmount.compareTo(BigDecimal.ZERO) > 0
                && refundAmount.compareTo(payment.getAmount()) <= 0;
    }
}

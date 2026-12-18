package com.example;



import java.math.BigDecimal;

public class Payment {
    private final String transactionId;
    private final BigDecimal amount;
    private String status;

    public Payment(String transactionId, BigDecimal amount, String status) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.status = status;
    }

    public String getTransactionId() { return transactionId; }
    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}



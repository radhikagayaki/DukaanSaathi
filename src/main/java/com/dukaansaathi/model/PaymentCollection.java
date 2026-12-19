
package com.dukaansaathi.model;

import java.time.LocalDateTime;

public class PaymentCollection {

    private double amount;
    private String paymentMethod;
    private LocalDateTime collectedAt;

    public PaymentCollection() {
    }

    public PaymentCollection(double amount, String paymentMethod,
                             LocalDateTime collectedAt) {
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.collectedAt = collectedAt;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public LocalDateTime getCollectedAt() {
        return collectedAt;
    }

    public void setCollectedAt(LocalDateTime collectedAt) {
        this.collectedAt = collectedAt;
    }
}

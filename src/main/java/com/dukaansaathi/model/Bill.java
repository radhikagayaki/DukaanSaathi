
package com.dukaansaathi.model;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "bills")
public class Bill {

    @Id
    private String id;

    private String customerName;
    private String customerPhone;

    private List<BillItem> items;

    private double total;

    // Payment breakdown
    private double cashAmount;
    private double phonePeAmount;
    private double creditAmount;
    private List<PaymentCollection> paymentCollections = new ArrayList<>();

    // PAID, PARTIALLY_PAID or UNPAID
    private String paymentStatus;

    private LocalDateTime createdAt;

    public Bill() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public List<BillItem> getItems() {
        return items;
    }

    public void setItems(List<BillItem> items) {
        this.items = items;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getCashAmount() {
        return cashAmount;
    }

    public void setCashAmount(double cashAmount) {
        this.cashAmount = cashAmount;
    }

    public double getPhonePeAmount() {
        return phonePeAmount;
    }

    public void setPhonePeAmount(double phonePeAmount) {
        this.phonePeAmount = phonePeAmount;
    }

    public double getCreditAmount() {
        return creditAmount;
    }

    public void setCreditAmount(double creditAmount) {
        this.creditAmount = creditAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public List<PaymentCollection> getPaymentCollections() {
        return paymentCollections;
    }

    public void setPaymentCollections(List<PaymentCollection> paymentCollections) {
        this.paymentCollections = paymentCollections;
    }
}

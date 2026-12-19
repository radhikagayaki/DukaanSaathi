package com.dukaansaathi.model;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "bills")
public class Bill {
    @Id private String id;
    private String customerName;
    private String customerPhone;
    private List<BillItem> items;
    private double total;
    private String paymentStatus; // PAID or UNPAID
    private LocalDateTime createdAt;
    public Bill() {}
    public String getId(){return id;} public void setId(String v){id=v;}
    public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
    public String getCustomerPhone(){return customerPhone;} public void setCustomerPhone(String v){customerPhone=v;}
    public List<BillItem> getItems(){return items;} public void setItems(List<BillItem> v){items=v;}
    public double getTotal(){return total;} public void setTotal(double v){total=v;}
    public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}

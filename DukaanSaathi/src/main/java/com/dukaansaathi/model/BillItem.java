package com.dukaansaathi.model;

public class BillItem {
    private String productId;
    private String productName;
    private double quantity;
    private double price;
    private double lineTotal;
    public BillItem() {}
    public String getProductId(){return productId;} public void setProductId(String v){productId=v;}
    public String getProductName(){return productName;} public void setProductName(String v){productName=v;}
    public double getQuantity(){return quantity;} public void setQuantity(double v){quantity=v;}
    public double getPrice(){return price;} public void setPrice(double v){price=v;}
    public double getLineTotal(){return lineTotal;} public void setLineTotal(double v){lineTotal=v;}
}

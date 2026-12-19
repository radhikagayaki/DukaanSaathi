package com.dukaansaathi.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "products")
public class Product {
    @Id private String id;
    private String name;
    private String category;
    private String unit; // piece, packet, kg, litre, etc.
    private double price;
    private double quantity;
    private double lowStockLevel;

    public Product() {}
    public Product(String name, String category, String unit, double price, double quantity, double lowStockLevel) {
        this.name=name; this.category=category; this.unit=unit; this.price=price; this.quantity=quantity; this.lowStockLevel=lowStockLevel;
    }
    public String getId(){return id;} public void setId(String id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public String getUnit(){return unit;} public void setUnit(String unit){this.unit=unit;}
    public double getPrice(){return price;} public void setPrice(double price){this.price=price;}
    public double getQuantity(){return quantity;} public void setQuantity(double quantity){this.quantity=quantity;}
    public double getLowStockLevel(){return lowStockLevel;} public void setLowStockLevel(double lowStockLevel){this.lowStockLevel=lowStockLevel;}
}

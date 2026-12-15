package com.whatchamacallitwharf.model;

public class ShopItem {
    private int id;
    private String sku;
    private String name;
    private double price;

    public ShopItem(int id, String sku, String name, double price) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.price = price;
    }
    public ShopItem(String sku, String name, double price) {
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    // Getters and setters
    public int getId() {
        return this.id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getSku() {
        return this.sku;
    }
    public void setSku(String sku) {
        this.sku = sku;
    }
    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return this.price;
    }    
    public void setPrice(double price) {
        this.price = price;
    }
}

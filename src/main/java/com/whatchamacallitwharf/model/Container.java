package com.whatchamacallitwharf.model;

public class Container extends ShopItem{
    private String material;
    private String color;
    private String pattern;
    private int capacity;

    public Container(String sku, String name, double price,  String material, String color, String pattern, int capacity) {
        super(sku, name, price);
        this.material = material;
        this.color = color;
        this.pattern = pattern;
        this.capacity = capacity;
    }   
    
    public Container(int id, String sku, String name, double price, String material, String color, String pattern, int capacity) {
        super(id, sku, name, price);
        this.material = material;
        this.color = color;
        this.pattern = pattern;
        this.capacity = capacity;
    }

    public String getMaterial() {
        return this.material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }
    public String getColor() {
        return this.color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public String getPattern() {
        return this.pattern;
    }
    public void setPattern(String pattern) {
        this.pattern = pattern;
    }
    public int getCapacity() {
        return this.capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}

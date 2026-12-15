package com.whatchamacallitwharf.model;

public class Vessel extends Container {
    private String type;
    private boolean dishwasherSafe;

    public Vessel(int id, String sku, String name, double price, String type, String material, String color, String pattern, int capacity, boolean dishwasherSafe) {
        super(id, sku, name, price,  material, color, pattern, capacity);
        this.type = type;
        this.dishwasherSafe = dishwasherSafe;
    }
    public Vessel(String sku, String name,  double price, String type, String material, String color, String pattern, int capacity, boolean dishwasherSafe) {
        super(sku, name, price, material, color, pattern, capacity);
        this.type = type;
        this.dishwasherSafe = dishwasherSafe;
    }


    // Getters, setters, constructors

    public String getType() {
        return this.type;
    }    
    public void setType(String type) {
        this.type = type;
    }

    public boolean getDishwasherSafe() {
        return this.dishwasherSafe;
    }
    public void setDishwasherSafe(boolean dishwasherSafe) {
        this.dishwasherSafe = dishwasherSafe;
    }


    @Override
    public String toString() {
        return "Vessel{name=" + super.getName() + ", sku=" + super.getSku() + ", type=" + type + ", color=" + super.getColor() + ", price=" + super.getPrice() + ", id=" + super.getId() + "}";
    }

}


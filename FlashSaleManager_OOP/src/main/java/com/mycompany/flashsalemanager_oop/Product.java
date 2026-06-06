package com.mycompany.flashsalemanager_oop;

public class Product {

    private String id;
    private String name;
    private String category;
    private String description;
    private double basePrice;
    private int stock;

    public Product(String id, String name, String category, String description, double basePrice, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.basePrice = basePrice;
        this.stock = stock;
    }

    // ===== GETTER ===== 
    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getCategory() {
        return this.category;
    }

    public String getDescription() {
        return this.description;
    }

    public double getBasePrice() {
        return this.basePrice;
    }

    public int getStock() {
        return this.stock;
    }

    // ===== SETTER ===== 
    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
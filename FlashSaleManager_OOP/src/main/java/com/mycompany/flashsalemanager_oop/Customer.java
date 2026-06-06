package com.mycompany.flashsalemanager_oop;

import java.util.ArrayList;

public class Customer {

    private String id;
    private String name;
    private String phone;
    private String email;
    private String tier;
    private ArrayList<String> purchaseHistory = new ArrayList<>();

    // ===== CONSTRUCTOR =====
    public Customer(String id, String name, String phone, String email, String tier) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.tier = tier;
    }

    // ===== GETTER =====
    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getEmail() {
        return this.email;
    }

    public String getTier() {
        return this.tier;
    }

    public ArrayList<String> getPurchaseHistory() {
        return this.purchaseHistory;
    }

    // ===== SETTER =====
    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTier(String tier) {
        this.tier = tier;
    }

    // ===== nghiệp vụ =====
    public void addPurchase(String orderInfo) {
        this.purchaseHistory.add(orderInfo);
    }
}
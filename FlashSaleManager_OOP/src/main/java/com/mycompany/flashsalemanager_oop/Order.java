package com.mycompany.flashsalemanager_oop;

import java.time.LocalDateTime;

public class Order {

    private String orderId;
    private String customerId;
    private String eventId;
    private String productId;
    private int qty;
    private double price;
    private double total;
    private LocalDateTime orderTime;

    // ===== CONSTRUCTOR =====
    public Order(String orderId, String customerId, String eventId, String productId, int qty, double price, double total) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.eventId = eventId;
        this.productId = productId;
        this.qty = qty;
        this.price = price;
        this.total = total;
    }

    // ===== GETTER =====
    public String getOrderId() {
        return this.orderId;
    }

    public String getCustomerId() {
        return this.customerId;
    }

    public String getEventId() {
        return this.eventId;
    }

    public String getProductId() {
        return this.productId;
    }

    public int getQty() {
        return this.qty;
    }

    public double getPrice() {
        return this.price;
    }

    public double getTotal() {
        return this.total;
    }

    public LocalDateTime getOrderTime() {
        return this.orderTime;
    }

    // ===== SETTER =====
    public void setOrderTime(LocalDateTime orderTime) {
        this.orderTime = orderTime;
    }
}
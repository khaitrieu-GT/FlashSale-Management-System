package com.mycompany.flashsalemanager_oop;

public class FlashSaleItem {

    private String productId;
    private double discountedPrice;
    private int limitedQty;
    private int soldQty;

    public FlashSaleItem(String productId, double discountedPrice, int limitedQty) {
        this.productId = productId;
        this.discountedPrice = discountedPrice;
        this.limitedQty = limitedQty;
        this.soldQty = 0;
    }

    // Getter
    public String getProductId() {
        return this.productId;
    }

    public double getDiscountedPrice() {
        return this.discountedPrice;
    }

    public int getLimitedQty() {
        return this.limitedQty;
    }

    public int getSoldQty() {
        return this.soldQty;
    }

    // Setter
    public void setSoldQty(int soldQty) {
        this.soldQty = soldQty;
    }
}
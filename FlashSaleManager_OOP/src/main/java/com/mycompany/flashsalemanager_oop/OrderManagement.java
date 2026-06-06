package com.mycompany.flashsalemanager_oop;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class OrderManagement {

    private ArrayList<Order> orders = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // ================= CREATE ORDER =================
    public void createOrder(CustomerManagement customerManagement, FlashSaleManagement flashSaleManagement, ProductManagement productManagement) {
        System.out.println("\n----------- PLACE ORDER -----------");

        // ===== ORDER ID =====
        System.out.print("Order ID: ");
        String orderId = this.sc.nextLine().trim();

        for (Order o : this.orders) {
            if (o.getOrderId().equalsIgnoreCase(orderId)) {
                System.out.println("Duplicate order ID!");
                return;
            }
        }

        // ===== CUSTOMER =====
        System.out.print("Customer ID: ");
        String customerId = this.sc.nextLine().trim();

        Customer customer = customerManagement.findCustomerById(customerId);

        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        int limit = customer.getTier().equalsIgnoreCase("VIP") ? 5 : Integer.MAX_VALUE;
        System.out.println("Customer: " + customer.getName() + " | Tier: " + customer.getTier());

        // ===== EVENT =====
        System.out.print("Event ID: ");
        String eventId = this.sc.nextLine().trim();

        FlashSaleEvent event = flashSaleManagement.findEventById(eventId);

        if (event == null) {
            System.out.println("Event not found!");
            return;
        }

        System.out.println("Event: " + event.getEventName() + " | Status: " + event.getStatus());

        // ===== PRODUCT =====
        System.out.print("Product ID: ");
        String productId = this.sc.nextLine().trim();

        FlashSaleItem targetItem = null;
        for (FlashSaleItem item : event.getItems()) {
            if (item.getProductId().equalsIgnoreCase(productId)) {
                targetItem = item;
                break;
            }
        }

        if (targetItem == null) {
            System.out.println("Item not found!");
            return;
        }

        String productName = this.findProductName(productId, productManagement);
        int remaining = targetItem.getLimitedQty() - targetItem.getSoldQty();

        System.out.println("Item: " + productName 
                + " | Discounted Price: " + this.money(targetItem.getDiscountedPrice()) 
                + " | Remaining: " + remaining);

        // ===== QUANTITY =====
        int qty;
        try {
            System.out.print("Quantity: ");
            qty = Integer.parseInt(this.sc.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (qty <= 0) {
            System.out.println("Quantity must be greater than 0!");
            return;
        }

        if (qty > remaining) {
            System.out.println("Not enough stock!");
            return;
        }

        if (qty > limit) {
            System.out.println("VIP limit exceeded!");
            return;
        }

        // ===== TOTAL =====
        double total = qty * targetItem.getDiscountedPrice();
        System.out.println("\n===== ORDER SUMMARY =====");
        System.out.println(productName + " x" + qty + " = " + this.money(total) + " VND");
        System.out.println("Total: " + this.money(total) + " VND");

        // ===== CONFIRM =====
        System.out.println("\n[1] Confirm [2] Cancel");
        System.out.print("Choose: ");
        String opt = this.sc.nextLine();

        if (!opt.equals("1")) {
            System.out.println("Cancelled.");
            return;
        }

        // ===== CREATE ORDER =====
        Order order = new Order(orderId, customerId, eventId, productId, qty, targetItem.getDiscountedPrice(), total);
        order.setOrderTime(LocalDateTime.now());
        this.orders.add(order);

        // ===== UPDATE SOLD =====
        targetItem.setSoldQty(targetItem.getSoldQty() + qty);

        // ===== SAVE HISTORY =====
        customer.addPurchase(orderId + " | " + productName + " x" + qty + " | " + this.money(total) + " VND");

        System.out.println("\nOrder placed successfully!");
        System.out.println("soldQty " + productId + ": " + targetItem.getSoldQty() + "/" + targetItem.getLimitedQty());
    }

    // ================= VIEW ALL ORDERS =================
    public void viewAllOrders(ProductManagement productManagement) {
        if (this.orders.isEmpty()) {
            System.out.println("No orders found!");
            return;
        }

        System.out.println("\n----------------------------- ORDER LIST -----------------------------");
        System.out.printf("%-10s %-12s %-10s %-20s %-5s %-12s %-12s%n", "OrderID", "CustomerID", "ItemID", "Product Name", "Qty", "Price", "Total");
        System.out.println("----------------------------------------------------------------------");

        for (Order o : this.orders) {
            String pName = this.findProductName(o.getProductId(), productManagement);
            System.out.printf("%-10s %-12s %-10s %-20s %-5d %-12s %-12s%n",
                    o.getOrderId(), o.getCustomerId(), o.getProductId(), pName, o.getQty(), this.money(o.getPrice()), this.money(o.getTotal()));
        }
    }

    // ================= REVENUE REPORT =================
    public void showTotalRevenue() {
        double grandTotal = 0;
        for (Order o : this.orders) {
            grandTotal += o.getTotal();
        }
        System.out.println("\n=================================");
        System.out.println(" TOTAL REVENUE: " + this.money(grandTotal) + " VND");
        System.out.println(" Total Orders : " + this.orders.size());
        System.out.println("=================================");
    }

    // ================= CANCEL ORDER =================
    public void cancelOrder(CustomerManagement customerManagement, FlashSaleManagement flashSaleManagement) {
        System.out.print("Enter Order ID to cancel: ");
        String id = this.sc.nextLine().trim();

        Order targetOrder = null;
        for (Order o : this.orders) {
            if (o.getOrderId().equalsIgnoreCase(id)) {
                targetOrder = o;
                break;
            }
        }

        if (targetOrder == null) {
            System.out.println("Order not found!");
            return;
        }

        // ===== RESTORE STOCK =====
        FlashSaleEvent event = flashSaleManagement.findEventById(targetOrder.getEventId());
        if (event != null) {
            for (FlashSaleItem item : event.getItems()) {
                if (item.getProductId().equalsIgnoreCase(targetOrder.getProductId())) {
                    item.setSoldQty(Math.max(0, item.getSoldQty() - targetOrder.getQty()));
                    break;
                }
            }
        }

        // ===== REMOVE PURCHASE HISTORY =====
        Customer customer = customerManagement.findCustomerById(targetOrder.getCustomerId());
        if (customer != null) {
            ArrayList<String> history = customer.getPurchaseHistory();
            for (int i = 0; i < history.size(); i++) {
                if (history.get(i).startsWith(targetOrder.getOrderId() + " |")) {
                    history.remove(i);
                    break;
                }
            }
        }

        // ===== REMOVE ORDER =====
        this.orders.remove(targetOrder);
        System.out.println("Order cancelled successfully!");
    }

    // ================= HELPER =================
    private String findProductName(String id, ProductManagement productManagement) {
        Product p = productManagement.findProductById(id);
        if (p != null) {
            return p.getName();
        }
        return "Unknown";
    }

    private String money(double x) {
        return String.format("%,.0f", x);
    }
}
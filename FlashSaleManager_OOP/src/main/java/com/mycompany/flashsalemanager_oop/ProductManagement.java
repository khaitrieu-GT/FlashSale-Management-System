package com.mycompany.flashsalemanager_oop;

import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    private ArrayList<Product> products = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // ===== ADD PRODUCT =====
    public void addProduct() {
        System.out.print("Enter Product ID: ");
        String id = this.sc.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("Product ID cannot be empty!");
            return;
        }

        for (Product p : this.products) {
            if (p.getId().equalsIgnoreCase(id)) {
                System.out.println("Duplicate product ID!");
                return;
            }
        }

        System.out.print("Enter Product Name: ");
        String name = this.sc.nextLine().trim();

        System.out.print("Enter Category: ");
        String category = this.sc.nextLine().trim();

        double price;
        try {
            System.out.print("Enter Base Price: ");
            price = Double.parseDouble(this.sc.nextLine().replace(",", "").trim());

            if (price < 0) {
                System.out.println("Price cannot be negative!");
                return;
            }
        } catch (Exception e) {
            System.out.println("Invalid price!");
            return;
        }

        int stock;
        try {
            System.out.print("Enter Stock Quantity: ");
            stock = Integer.parseInt(this.sc.nextLine().trim());

            if (stock < 0) {
                System.out.println("Stock cannot be negative!");
                return;
            }
        } catch (Exception e) {
            System.out.println("Invalid stock quantity!");
            return;
        }

        System.out.print("Enter Description: ");
        String desc = this.sc.nextLine();

        Product product = new Product(id, name, category, desc, price, stock);
        this.products.add(product);
        System.out.println("=> Product added successfully!");
    }

    // ===== UPDATE PRODUCT =====
    public void updateProduct() {
        System.out.print("Enter Product ID to update: ");
        String id = this.sc.nextLine().trim();

        Product p = this.findProductById(id);

        if (p == null) {
            System.out.println("=> Product not found!");
            return;
        }

        System.out.print("New Name (Enter to skip): ");
        String name = this.sc.nextLine().trim();
        if (!name.isEmpty()) {
            p.setName(name);
        }

        System.out.print("New Category (Enter to skip): ");
        String category = this.sc.nextLine().trim();
        if (!category.isEmpty()) {
            p.setCategory(category);
        }

        try {
            System.out.print("New Base Price (Enter to skip): ");
            String priceInput = this.sc.nextLine().trim();
            if (!priceInput.isEmpty()) {
                double price = Double.parseDouble(priceInput.replace(",", ""));
                if (price < 0) {
                    System.out.println("Price cannot be negative!");
                    return;
                }
                p.setBasePrice(price);
            }
        } catch (Exception e) {
            System.out.println("Invalid price!");
            return;
        }

        try {
            System.out.print("New Stock Quantity (Enter to skip): ");
            String stockInput = this.sc.nextLine().trim();
            if (!stockInput.isEmpty()) {
                int stock = Integer.parseInt(stockInput);
                if (stock < 0) {
                    System.out.println("Stock cannot be negative!");
                    return;
                }
                p.setStock(stock);
            }
        } catch (Exception e) {
            System.out.println("Invalid stock quantity!");
            return;
        }

        System.out.print("New Description (Enter to skip): ");
        String desc = this.sc.nextLine();
        if (!desc.isEmpty()) {
            p.setDescription(desc);
        }

        System.out.println("=> Product updated successfully!");
    }

    // ===== DELETE PRODUCT =====
    public void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        String id = this.sc.nextLine().trim();

        Product p = this.findProductById(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        this.products.remove(p);
        System.out.println("Product deleted successfully!");
    }

    // ===== VIEW PRODUCTS =====
    public void viewProducts() {
        if (this.products.isEmpty()) {
            System.out.println("No products in the system.");
            return;
        }

        System.out.printf("%-10s %-20s %-15s %-12s %-8s%n", "ID", "Name", "Category", "Price", "Stock");
        System.out.println("----------------------------------------------------------------------");
        for (Product p : this.products) {
            System.out.printf("%-10s %-20s %-15s %-12s %-8d%n",
                    p.getId(), p.getName(), p.getCategory(), String.format("%,.0f", p.getBasePrice()), p.getStock());
        }
    }

    // ===== SEARCH PRODUCT =====
    public void searchProduct() {
        System.out.print("Enter Name/Category keyword: ");
        String key = this.sc.nextLine().trim().toLowerCase();

        boolean found = false;
        for (Product p : this.products) {
            if (p.getName().toLowerCase().contains(key) || p.getCategory().toLowerCase().contains(key)) {
                System.out.println("\n--- Product Info ---");
                System.out.println("ID: " + p.getId());
                System.out.println("Name: " + p.getName());
                System.out.println("Category: " + p.getCategory());
                System.out.println("Price: " + String.format("%,.0f", p.getBasePrice()));
                System.out.println("Stock: " + p.getStock());
                System.out.println("Description: " + p.getDescription());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching products found!");
        }
    }

    // ===== UPDATE STOCK =====
    public void updateStock() {
        System.out.print("Enter Product ID: ");
        String id = this.sc.nextLine().trim();

        Product p = this.findProductById(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        try {
            System.out.print("New Stock Quantity: ");
            int stock = Integer.parseInt(this.sc.nextLine().trim());

            if (stock < 0) {
                System.out.println("Stock cannot be negative!");
                return;
            }

            p.setStock(stock);
            System.out.println("Stock updated successfully!");
        } catch (Exception e) {
            System.out.println("Invalid stock quantity!");
        }
    }

    // ===== FIND PRODUCT =====
    public Product findProductById(String id) {
        for (Product p : this.products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }
}
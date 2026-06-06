package com.mycompany.flashsalemanager_oop;

import java.util.ArrayList;
import java.util.Scanner;

public class CustomerManagement {

    private ArrayList<Customer> customers = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public ArrayList<Customer> getCustomers() {
        return this.customers;
    }

    // ================= ADD CUSTOMER =================
    public void addCustomer() {
        System.out.print("Customer ID: ");
        String id = this.sc.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("Customer ID cannot be empty!");
            return;
        }

        if (this.findCustomerById(id) != null) {
            System.out.println("Duplicate customer ID!");
            return;
        }

        System.out.print("Full Name: ");
        String name = this.sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Phone: ");
        String phone = this.sc.nextLine().trim();

        if (!phone.matches("\\d{9,11}")) {
            System.out.println("Invalid phone number!");
            return;
        }

        System.out.print("Email: ");
        String email = this.sc.nextLine().trim();

        if (!email.contains("@") || !email.contains(".")) {
            System.out.println("Invalid email!");
            return;
        }

        String tier;
        while (true) {
            System.out.println("Customer Tier:");
            System.out.println("1. Regular");
            System.out.println("2. VIP");
            System.out.print("Choose Tier: ");

            String choice = this.sc.nextLine().trim();

            if (choice.equals("1")) {
                tier = "Regular";
                break;
            } else if (choice.equals("2")) {
                tier = "VIP";
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        Customer customer = new Customer(id, name, phone, email, tier);
        this.customers.add(customer);
        System.out.println("Customer added successfully. (" + tier + ")");
    }

    // ================= UPDATE CUSTOMER =================
    public void updateCustomer() {
        System.out.print("Customer ID: ");
        String id = this.sc.nextLine().trim();

        Customer customer = this.findCustomerById(id);

        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        System.out.print("New Name (Enter to skip): ");
        String name = this.sc.nextLine().trim();
        if (!name.isEmpty()) {
            customer.setName(name);
        }

        System.out.print("New Phone (Enter to skip): ");
        String phone = this.sc.nextLine().trim();
        if (!phone.isEmpty()) {
            if (!phone.matches("\\d{9,11}")) {
                System.out.println("Invalid phone number!");
                return;
            }
            customer.setPhone(phone);
        }

        System.out.print("New Email (Enter to skip): ");
        String email = this.sc.nextLine().trim();
        if (!email.isEmpty()) {
            if (!email.contains("@") || !email.contains(".")) {
                System.out.println("Invalid email!");
                return;
            }
            customer.setEmail(email);
        }

        System.out.println("Note: Customer tier cannot be changed.");
        System.out.println("Customer updated successfully!");
    }

    // ================= VIEW CUSTOMERS =================
    public void viewCustomers() {
        if (this.customers.isEmpty()) {
            System.out.println("No customers.");
            return;
        }

        System.out.printf("%-10s %-20s %-15s %-30s %-10s%n", "ID", "Name", "Phone", "Email", "Tier");
        System.out.println("--------------------------------------------------------------------------------");
        for (Customer c : this.customers) {
            System.out.printf("%-10s %-20s %-15s %-30s %-10s%n", c.getId(), c.getName(), c.getPhone(), c.getEmail(), c.getTier());
        }
    }

    // ================= SEARCH CUSTOMER =================
    public void searchCustomer() {
        System.out.print("Enter Customer Name or Phone to search: ");
        String keyword = this.sc.nextLine().trim().toLowerCase();

        boolean found = false;
        for (Customer c : this.customers) {
            if (c.getName().toLowerCase().contains(keyword) || c.getPhone().contains(keyword)) {
                System.out.println("\nCustomer Found:");
                System.out.println("ID: " + c.getId());
                System.out.println("Name: " + c.getName());
                System.out.println("Phone: " + c.getPhone());
                System.out.println("Email: " + c.getEmail());
                System.out.println("Tier: " + c.getTier());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching customer found!");
        }
    }

    // ================= VIEW PURCHASE HISTORY =================
    public void viewPurchaseHistory() {
        System.out.print("Customer ID: ");
        String id = this.sc.nextLine().trim();

        Customer customer = this.findCustomerById(id);

        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        ArrayList<String> history = customer.getPurchaseHistory();

        if (history.isEmpty()) {
            System.out.println("No purchases.");
            return;
        }

        System.out.println("\nPurchase history for " + customer.getName() + ":");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

    // ================= DELETE CUSTOMER =================
    public void deleteCustomer() {
        System.out.print("Customer ID: ");
        String id = this.sc.nextLine().trim();

        Customer customer = this.findCustomerById(id);

        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        this.customers.remove(customer);
        System.out.println("Customer deleted successfully!");
    }

    // ================= FIND CUSTOMER =================
    public Customer findCustomerById(String id) {
        for (Customer c : this.customers) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    // ================= ADD PURCHASE =================
    public void addPurchase(String customerId, String orderInfo) {
        Customer customer = this.findCustomerById(customerId);
        if (customer != null) {
            customer.addPurchase(orderInfo);
        }
    }
}
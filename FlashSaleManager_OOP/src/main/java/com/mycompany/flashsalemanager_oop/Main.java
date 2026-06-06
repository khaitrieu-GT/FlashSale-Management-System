package com.mycompany.flashsalemanager_oop;

import java.util.Scanner;

public class Main {

    private Scanner sc = new Scanner(System.in);
    private ProductManagement productManagement = new ProductManagement();
    private CustomerManagement customerManagement = new CustomerManagement();
    private FlashSaleManagement flashSaleManagement = new FlashSaleManagement();
    private OrderManagement orderManagement = new OrderManagement();

    // ================= MAIN =================
    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    public void run() {
        int choice;
        do {
            System.out.println("\n======================================");
            System.out.println("   FLASH SALE MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Manage Products");
            System.out.println("2. Manage Customers");
            System.out.println("3. Manage Flash Sale Events");
            System.out.println("4. Manage Orders");
            System.out.println("5. Reports");
            System.out.println("6. Exit");
            System.out.println("--------------------------------------");
            System.out.print("Choose an option: ");

            try {
                choice = Integer.parseInt(this.sc.nextLine());
            } catch (Exception e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    this.productMenu();
                    break;
                case 2:
                    this.customerMenu();
                    break;
                case 3:
                    this.flashSaleMenu();
                    break;
                case 4:
                    this.orderMenu();
                    break;
                case 5:
                    this.reportMenu();
                    break;
                case 6:
                    System.out.println("Exit program!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // ================= PRODUCT MENU =================
    public void productMenu() {
        int choice;
        do {
            System.out.println("\n===== PRODUCT MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View Products");
            System.out.println("5. Search Product");
            System.out.println("6. Update Stock");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            try {
                choice = Integer.parseInt(this.sc.nextLine());
            } catch (Exception e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    this.productManagement.addProduct();
                    break;
                case 2:
                    this.productManagement.updateProduct();
                    break;
                case 3:
                    this.productManagement.deleteProduct();
                    break;
                case 4:
                    this.productManagement.viewProducts();
                    break;
                case 5:
                    this.productManagement.searchProduct();
                    break;
                case 6:
                    this.productManagement.updateStock();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    // ================= CUSTOMER MENU =================
    public void customerMenu() {
        int choice;
        do {
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Update Customer");
            System.out.println("3. Delete Customer");
            System.out.println("4. View Customers");
            System.out.println("5. Search Customer");
            System.out.println("6. View Purchase History");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            try {
                choice = Integer.parseInt(this.sc.nextLine());
            } catch (Exception e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    this.customerManagement.addCustomer();
                    break;
                case 2:
                    this.customerManagement.updateCustomer();
                    break;
                case 3:
                    this.customerManagement.deleteCustomer();
                    break;
                case 4:
                    this.customerManagement.viewCustomers();
                    break;
                case 5:
                    this.customerManagement.searchCustomer();
                    break;
                case 6:
                    this.customerManagement.viewPurchaseHistory();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    // ================= FLASH SALE MENU =================
    public void flashSaleMenu() {
        int choice;
        do {
            System.out.println("\n===== FLASH SALE MENU =====");
            System.out.println("1. Create Event");
            System.out.println("2. Add Product To Event");
            System.out.println("3. View Events");
            System.out.println("4. Search Items");
            System.out.println("5. Update Event Status");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            try {
                choice = Integer.parseInt(this.sc.nextLine());
            } catch (Exception e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    this.flashSaleManagement.addFlashSale(this.productManagement);
                    break;
                case 2:
                    this.flashSaleManagement.addProductToEvent(this.productManagement);
                    break;
                case 3:
                    this.flashSaleManagement.showAllEvents();
                    break;
                case 4:
                    this.flashSaleManagement.searchItems();
                    break;
                case 5:
                    this.flashSaleManagement.updateStatus();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    // ================= ORDER MENU =================
    public void orderMenu() {
        int choice;
        do {
            System.out.println("\n===== ORDER MENU =====");
            System.out.println("1. Place Order");
            System.out.println("2. Cancel Order");
            System.out.println("3. View Orders");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            try {
                choice = Integer.parseInt(this.sc.nextLine());
            } catch (Exception e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    this.orderManagement.createOrder(this.customerManagement, this.flashSaleManagement, this.productManagement);
                    break;
                case 2:
                    this.orderManagement.cancelOrder(this.customerManagement, this.flashSaleManagement);
                    break;
                case 3:
                    this.orderManagement.viewAllOrders(this.productManagement);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    // ================= REPORT MENU =================
    public void reportMenu() {
        int choice;
        do {
            System.out.println("\n===== REPORT MENU =====");
            System.out.println("1. Total Revenue");
            System.out.println("2. Top Selling Products");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            try {
                choice = Integer.parseInt(this.sc.nextLine());
            } catch (Exception e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    this.orderManagement.showTotalRevenue();
                    break;
                case 2:
                    this.showTopSellingProducts();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    // ================= TOP SELLING REPORT =================
    public void showTopSellingProducts() {
        int totalItems = 0;
        for (FlashSaleEvent e : this.flashSaleManagement.getEvents()) {
            totalItems += e.getItems().size();
        }

        if (totalItems == 0) {
            System.out.println("No items sold.");
            return;
        }

        FlashSaleItem[] items = new FlashSaleItem[totalItems];
        int idx = 0;
        for (FlashSaleEvent e : this.flashSaleManagement.getEvents()) {
            for (FlashSaleItem item : e.getItems()) {
                items[idx++] = item;
            }
        }

        int n = items.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                double revenueI = items[i].getSoldQty() * items[i].getDiscountedPrice();
                double revenueJ = items[j].getSoldQty() * items[j].getDiscountedPrice();

                if (revenueJ > revenueI) {
                    FlashSaleItem temp = items[i];
                    items[i] = items[j];
                    items[j] = temp;
                }
            }
        }

        System.out.printf("%-5s %-10s %-20s %-10s %-12s %-15s%n", "Rank", "ItemID", "Name", "SoldQty", "LimitQty", "Revenue");
        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            FlashSaleItem item = items[i];
            Product p = this.productManagement.findProductById(item.getProductId());
            String productName = (p != null) ? p.getName() : "Unknown";
            double revenue = item.getSoldQty() * item.getDiscountedPrice();

            System.out.printf("%-5d %-10s %-20s %-10d %-12d %-15.0f%n", (i + 1), item.getProductId(), productName, item.getSoldQty(), item.getLimitedQty(), revenue);
        }
    }
}
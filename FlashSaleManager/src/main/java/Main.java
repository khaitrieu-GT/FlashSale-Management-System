// Toàn bộ hệ thống quản lý Flash Sale gộp trong 1 Class duy nhất
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n======================================");
            System.out.println("  FLASH SALE MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Manage Products");
            System.out.println("2. Manage Customers");
            System.out.println("3. Manage Flash Sale Events");
            System.out.println("4. Manage Orders");
            System.out.println("5. Reports");
            System.out.println("6. Exit");
            System.out.println("--------------------------------------");
            System.out.print("Choose an option: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    productMenu();
                    break;
                case 2:
                    customerMenu();
                    break;
                case 3:
                    flashSaleMenu();
                    break;
                case 4:
                    orderMenu();
                    break;
                case 5:
                    reportMenu();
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
    public static void productMenu() {
        int choice;
        do {
            System.out.println("\n===== PRODUCT MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View Products");
            System.out.println("5. Update Stock");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    ProductManagement.addProduct();
                    break;
                case 2:
                    ProductManagement.updateProduct();
                    break;
                case 3:
                    ProductManagement.deleteProduct();
                    break;
                case 4:
                    ProductManagement.viewProducts();
                    break;
                case 5:
                    try {
                        ProductManagement.updateStock();
                    } catch (Exception e) {
                        System.out.println("updateStock() not implemented yet!");
                    }
                    break;
            }
        } while (choice != 0);
    }

    // ================= CUSTOMER MENU =================
    public static void customerMenu() {
        int choice;
        do {
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. Add Customer (F1)");
            System.out.println("2. Update Customer");
            System.out.println("3. Delete Customer");
            System.out.println("4. View Customers");
            System.out.println("5. Search Customer");
            System.out.println("6. View Purchase History");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    customerF1();
                    break;
                case 2:
                    CustomerManagement.updateCustomer();
                    break;
                case 3:
                    CustomerManagement.deleteCustomer();
                    break;
                case 4:
                    CustomerManagement.viewCustomers();
                    break;
                case 5:
                    CustomerManagement.searchCustomer();
                    break;
                case 6:
                    CustomerManagement.viewPurchaseHistory();
                    break;
            }
        } while (choice != 0);
    }

    public static void customerF1() {
        System.out.println("\n----------- ADD CUSTOMER -----------");
        CustomerManagement.addCustomer();

        System.out.println("[1] Submit  [2] Cancel");
        System.out.print("Choose an option: ");
        String opt = sc.nextLine();

        if (opt.equals("1")) {
            System.out.println("Customer added successfully.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    // ================= FLASH SALE MENU =================
    public static void flashSaleMenu() {
        int choice;
        do {
            System.out.println("\n===== FLASH SALE MENU =====");
            System.out.println("1. Create Event");
            System.out.println("2. Add Item to Event (F2)");
            System.out.println("3. View Events");
            System.out.println("4. Search Items");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    FlashSaleManagement.addFlashSale();
                    break;
                case 2:
                    flashSaleF2();
                    break;
                case 3:
                    FlashSaleManagement.showAllEvents();
                    break;
                case 4:
                    FlashSaleManagement.searchItems();
                    break;
            }
        } while (choice != 0);
    }

    public static void flashSaleF2() {
        System.out.println("\n----------- ADD ITEM TO EVENT -----------");
        System.out.print("Event ID: ");
        String eventId = sc.nextLine().trim();

        int eventIndex = FlashSaleManagement.eventIds.indexOf(eventId);

        if (eventIndex == -1) {
            System.out.println("Event ID: " + eventId + " (NOT FOUND)");
            System.out.println("[1] Submit  [2] Cancel");
            System.out.print("Choose an option: ");
            String opt = sc.nextLine();
            if (opt.equals("2")) {
                System.out.println("Cancelled.");
            }
            return;
        }

        System.out.println("Event ID: " + eventId + " ("
                + FlashSaleManagement.eventNames.get(eventIndex)
                + " | "
                + FlashSaleManagement.eventStatus.get(eventIndex)
                + ")");

        System.out.print("Product ID: ");
        String productId = sc.nextLine().trim();
        boolean productFound = false;

        for (int i = 0; i < ProductManagement.p_Count; i++) {
            if (ProductManagement.p_Ids[i].equalsIgnoreCase(productId)) {
                productFound = true;
                break;
            }
        }

        if (!productFound) {
            System.out.println("Product not found!");
            return;
        }

        String productName = Main.findProductName(productId);
        double basePrice = Main.findProductPrice(productId);

        System.out.println("Product ID: " + productId + " ("
                + productName + " | Base Price: " + String.format("%,.0f", basePrice) + ")");

        System.out.print("Discounted Price: ");
        double discounted = Double.parseDouble(sc.nextLine().replace(",", "").trim());

        System.out.print("Limited Quantity: ");
        int limit = Integer.parseInt(sc.nextLine().trim());

        System.out.println("[1] Submit  [2] Cancel");
        System.out.print("Choose an option: ");
        String opt = sc.nextLine();

        if (!opt.equals("1")) {
            System.out.println("Cancelled.");
            return;
        }

        FlashSaleManagement.FlashSaleItem item = new FlashSaleManagement.FlashSaleItem();
        item.productId = productId;
        item.discountedPrice = discounted;
        item.limitedQty = limit;
        item.soldQty = 0;

        FlashSaleManagement.eventItems.get(eventIndex).add(item);
        System.out.println("Output: Flash sale item added. soldQty: 0 / limitedQty: " + limit);
    }

    // ================= ORDER MENU =================
    public static void orderMenu() {
        int choice;
        do {
            System.out.println("\n===== ORDER MENU =====");
            System.out.println("1. Place Order (F3)");
            System.out.println("2. View Orders");
            System.out.println("3. Cancel Order");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    OrderManagement.createOrder();
                    break;
                case 2:
                    OrderManagement.viewOrders();
                    break;
                case 3:
                    OrderManagement.cancelOrder();
                    break;
            }
        } while (choice != 0);
    }

    // ================= REPORT MENU =================
    public static void reportMenu() {
        int choice;
        do {
            System.out.println("\n===== REPORT MENU =====");
            System.out.println("1. Best Selling Items (F4)");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    reportF4();
                    break;
            }
        } while (choice != 0);
    }

    public static void reportF4() {
        System.out.println("\n----------- BEST-SELLING ITEMS -----------");
        System.out.print("Event ID: ");
        String eventId = sc.nextLine().trim();

        int eventIndex = FlashSaleManagement.eventIds.indexOf(eventId);

        if (eventIndex == -1) {
            System.out.println("Event not found!");
            return;
        }

        System.out.printf("%-5s %-10s %-20s %-10s %-12s %-15s%n",
                "Rank", "ItemID", "Name", "SoldQty", "LimitedQty", "Revenue");
        System.out.println("--------------------------------------------------------------");

        ArrayList<FlashSaleManagement.FlashSaleItem> items = FlashSaleManagement.eventItems.get(eventIndex);

        if (items.isEmpty()) {
            System.out.println("No items.");
            return;
        }

        int n = items.size();
        String[] ids = new String[n];
        String[] names = new String[n];
        int[] sold = new int[n];
        int[] limit = new int[n];
        double[] revenue = new double[n];

        for (int i = 0; i < n; i++) {
            FlashSaleManagement.FlashSaleItem it = items.get(i);
            ids[i] = it.productId;
            names[i] = Main.findProductName(it.productId);
            sold[i] = it.soldQty;
            limit[i] = it.limitedQty;
            revenue[i] = it.soldQty * it.discountedPrice;
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (revenue[j] > revenue[i]) {
                    double tmpR = revenue[i]; revenue[i] = revenue[j]; revenue[j] = tmpR;
                    int tmpS = sold[i]; sold[i] = sold[j]; sold[j] = tmpS;
                    int tmpL = limit[i]; limit[i] = limit[j]; limit[j] = tmpL;
                    String tmpId = ids[i]; ids[i] = ids[j]; ids[j] = tmpId;
                    String tmpName = names[i]; names[i] = names[j]; names[j] = tmpName;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.printf("%-5d %-10s %-20s %-10d %-12d %-15.0f%n",
                    (i + 1), ids[i], names[i], sold[i], limit[i], revenue[i]);
        }

        System.out.println("--------------------------------------------------------------");
        System.out.print("Press ENTER...");
        sc.nextLine();
    }

    private static String findProductName(String id) {
        for (int i = 0; i < ProductManagement.p_Count; i++) {
            if (ProductManagement.p_Ids[i].equalsIgnoreCase(id)) {
                return ProductManagement.p_Names[i];
            }
        }
        return "Unknown";
    }

    private static double findProductPrice(String id) {
        for (int i = 0; i < ProductManagement.p_Count; i++) {
            if (ProductManagement.p_Ids[i].equalsIgnoreCase(id)) {
                return ProductManagement.p_BasePrices[i];
            }
        }
        return 0;
    }

    // =========================================================================
    // MEMBER 1: TRAN MINH - PRODUCT MANAGEMENT
    // =========================================================================
    public static class ProductManagement {
        public static String[] p_Ids = new String[100];
        public static String[] p_Names = new String[100];
        public static String[] p_Categories = new String[100];
        public static String[] p_Descriptions = new String[100];
        public static double[] p_BasePrices = new double[100];
        public static int[] p_Stocks = new int[100];
        public static int p_Count = 0;

        static Scanner sc = new Scanner(System.in);

        public static void addProduct() {
            if (p_Count >= 100) {
                System.out.println("Product storage is full!");
                return;
            }
            System.out.print("Enter Product ID: ");
            String id = sc.nextLine().trim();

            if (id.isEmpty()) {
                System.out.println("Product ID cannot be empty!");
                return;
            }
            for (int i = 0; i < p_Count; i++) {
                if (p_Ids[i].equalsIgnoreCase(id)) {
                    System.out.println("Duplicate product ID!");
                    return;
                }
            }
            System.out.print("Enter Product Name: ");
            String name = sc.nextLine().trim();
            System.out.print("Enter Category: ");
            String category = sc.nextLine().trim();

            double price;
            try {
                System.out.print("Enter Base Price: ");
                String priceInput = sc.nextLine().replace(",", "").trim();
                price = Double.parseDouble(priceInput);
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
                stock = Integer.parseInt(sc.nextLine().trim());
                if (stock < 0) {
                    System.out.println("Stock cannot be negative!");
                    return;
                }
            } catch (Exception e) {
                System.out.println("Invalid stock quantity!");
                return;
            }

            System.out.print("Enter Description: ");
            String desc = sc.nextLine();

            p_Ids[p_Count] = id;
            p_Names[p_Count] = name;
            p_Categories[p_Count] = category;
            p_BasePrices[p_Count] = price;
            p_Stocks[p_Count] = stock;
            p_Descriptions[p_Count] = desc;
            p_Count++;

            System.out.println("=> Product added successfully!");
        }

        public static void updateProduct() {
            System.out.print("Enter Product ID to update: ");
            String id = sc.nextLine().trim();

            for (int i = 0; i < p_Count; i++) {
                if (p_Ids[i].equalsIgnoreCase(id)) {
                    System.out.print("New Name: ");
                    String name = sc.nextLine().trim();
                    if (!name.isEmpty()) p_Names[i] = name;

                    System.out.print("New Category: ");
                    String category = sc.nextLine().trim();
                    if (!category.isEmpty()) p_Categories[i] = category;

                    try {
                        System.out.print("New Base Price: ");
                        String priceInput = sc.nextLine().replace(",", "").trim();
                        if (!priceInput.isEmpty()) {
                            double price = Double.parseDouble(priceInput);
                            if (price < 0) {
                                System.out.println("Price cannot be negative!");
                                return;
                            }
                            p_BasePrices[i] = price;
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid price!");
                        return;
                    }

                    try {
                        System.out.print("New Stock Quantity: ");
                        String stockInput = sc.nextLine().trim();
                        if (!stockInput.isEmpty()) {
                            int stock = Integer.parseInt(stockInput);
                            if (stock < 0) {
                                System.out.println("Stock cannot be negative!");
                                return;
                            }
                            p_Stocks[i] = stock;
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid stock quantity!");
                        return;
                    }

                    System.out.print("New Description: ");
                    String desc = sc.nextLine();
                    if (!desc.isEmpty()) p_Descriptions[i] = desc;

                    System.out.println("=> Product updated successfully!");
                    return;
                }
            }
            System.out.println("=> Product not found!");
        }

        public static void deleteProduct() {
            System.out.print("Enter Product ID to delete: ");
            String id = sc.nextLine();
            int productIndex = -1;

            for (int i = 0; i < p_Count; i++) {
                if (p_Ids[i].equalsIgnoreCase(id)) {
                    productIndex = i;
                    break;
                }
            }

            if (productIndex == -1) {
                System.out.println("=> Product not found!");
                return;
            }

            for (int i = 0; i < FlashSaleManagement.eventIds.size(); i++) {
                if (FlashSaleManagement.eventStatus.get(i) == FlashSaleManagement.Status.ACTIVE) {
                    for (int j = 0; j < FlashSaleManagement.eventItems.get(i).size(); j++) {
                        if (FlashSaleManagement.eventItems.get(i).get(j).productId.equalsIgnoreCase(id)) {
                            System.out.println("Cannot delete product. It is in ACTIVE flash sale!");
                            return;
                        }
                    }
                }
            }

            for (int j = productIndex; j < p_Count - 1; j++) {
                p_Ids[j] = p_Ids[j + 1];
                p_Names[j] = p_Names[j + 1];
                p_Categories[j] = p_Categories[j + 1];
                p_Descriptions[j] = p_Descriptions[j + 1];
                p_BasePrices[j] = p_BasePrices[j + 1];
                p_Stocks[j] = p_Stocks[j + 1];
            }
            p_Count--;
            System.out.println("=> Product deleted successfully!");
        }

        public static void viewProducts() {
            if (p_Count == 0) {
                System.out.println("No products available.");
                return;
            }
            System.out.printf("%-8s %-15s %-12s %-15s %-8s %-20s\n",
                    "ID", "Name", "Category", "Price", "Stock", "Description");
            for (int i = 0; i < p_Count; i++) {
                System.out.printf("%-8s %-15s %-12s %-15s %-8d %-20s\n",
                        p_Ids[i], p_Names[i], p_Categories[i],
                        String.format("%,.0f", p_BasePrices[i]), p_Stocks[i], p_Descriptions[i]);
            }
        }

        public static void updateStock() {
            System.out.print("Enter Product ID: ");
            String id = sc.nextLine().trim();

            for (int i = 0; i < p_Count; i++) {
                if (p_Ids[i].equalsIgnoreCase(id)) {
                    try {
                        System.out.print("New Stock Quantity: ");
                        int stock = Integer.parseInt(sc.nextLine().trim());
                        if (stock < 0) {
                            System.out.println("Stock cannot be negative!");
                            return;
                        }
                        p_Stocks[i] = stock;
                        System.out.println("Stock updated successfully!");
                        return;
                    } catch (Exception e) {
                        System.out.println("Invalid stock quantity!");
                        return;
                    }
                }
            }
            System.out.println("Product not found!");
        }
    }

    // =========================================================================
    // MEMBER 2: KHAI TRIEU - FLASH SALE MANAGEMENT
    // =========================================================================
    public static class FlashSaleManagement {
        public enum Status { UPCOMING, ACTIVE, ENDED }

        public static class FlashSaleItem {
            String productId;
            double discountedPrice;
            int limitedQty;
            int soldQty = 0;
        }

        static ArrayList<String> eventIds = new ArrayList<>();
        static ArrayList<String> eventNames = new ArrayList<>();
        static ArrayList<LocalDateTime> startTimes = new ArrayList<>();
        static ArrayList<LocalDateTime> endTimes = new ArrayList<>();
        static ArrayList<Status> eventStatus = new ArrayList<>();
        static ArrayList<ArrayList<FlashSaleItem>> eventItems = new ArrayList<>();

        static Scanner sc = new Scanner(System.in);
        static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        public static LocalDateTime inputDateTime(String title) {
            while (true) {
                try {
                    System.out.println("\n" + title);
                    System.out.print("Date (DD/MM/YYYY): ");
                    String date = sc.nextLine();
                    System.out.print("Time (HH:MM): ");
                    String time = sc.nextLine();
                    return LocalDateTime.parse(date + " " + time, formatter);
                } catch (Exception e) {
                    System.out.println("Invalid format!");
                }
            }
        }

        public static void addFlashSale() {
            System.out.print("Event ID: ");
            String id = sc.nextLine().trim();

            if (id.isEmpty()) {
                System.out.println("Event ID cannot be empty!");
                return;
            }
            for (String existingId : eventIds) {
                if (existingId.equalsIgnoreCase(id)) {
                    System.out.println("Duplicate Event ID!");
                    return;
                }
            }
            System.out.print("Event Name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Event name cannot be empty!");
                return;
            }

            LocalDateTime start = inputDateTime("Start Time");
            LocalDateTime end = inputDateTime("End Time");

            if (!end.isAfter(start)) {
                System.out.println("End time must be after start time!");
                return;
            }

            eventIds.add(id);
            eventNames.add(name);
            startTimes.add(start);
            endTimes.add(end);

            LocalDateTime now = LocalDateTime.now();
            Status status = now.isBefore(start) ? Status.UPCOMING : (now.isAfter(end) ? Status.ENDED : Status.ACTIVE);

            eventStatus.add(status);
            eventItems.add(new ArrayList<FlashSaleItem>());
            System.out.println("Flash sale event created successfully!");
        }

        public static void showAllEvents() {
            if (eventIds.isEmpty()) {
                System.out.println("No events.");
                return;
            }
            for (int i = 0; i < eventIds.size(); i++) {
                System.out.println("\n================================================");
                System.out.println("Event ID : " + eventIds.get(i));
                System.out.println("Name     : " + eventNames.get(i));
                System.out.println("Status   : " + eventStatus.get(i));
                System.out.println("Start    : " + startTimes.get(i).format(formatter));
                System.out.println("End      : " + endTimes.get(i).format(formatter));
                System.out.println("\nItems:");

                if (eventItems.get(i).isEmpty()) {
                    System.out.println("No items.");
                    continue;
                }

                for (FlashSaleItem item : eventItems.get(i)) {
                    String productName = "Unknown";
                    String category = "Unknown";
                    for (int k = 0; k < ProductManagement.p_Count; k++) {
                        if (ProductManagement.p_Ids[k].equalsIgnoreCase(item.productId)) {
                            productName = ProductManagement.p_Names[k];
                            category = ProductManagement.p_Categories[k];
                            break;
                        }
                    }
                    System.out.println("- " + item.productId + " (" + productName + " | " + category + ")"
                            + " | price: " + String.format("%,.0f", item.discountedPrice)
                            + " | limit: " + item.limitedQty + " | sold: " + item.soldQty);
                }
            }
        }

        public static void searchItems() {
            System.out.print("Keyword (name/category): ");
            String key = sc.nextLine().trim().toLowerCase();
            boolean found = false;

            for (int i = 0; i < eventIds.size(); i++) {
                for (FlashSaleItem item : eventItems.get(i)) {
                    String name = "Unknown", category = "Unknown";
                    for (int k = 0; k < ProductManagement.p_Count; k++) {
                        if (ProductManagement.p_Ids[k].equalsIgnoreCase(item.productId)) {
                            name = ProductManagement.p_Names[k];
                            category = ProductManagement.p_Categories[k];
                            break;
                        }
                    }
                    if (name.toLowerCase().contains(key) || category.toLowerCase().contains(key)) {
                        System.out.println("Event: " + eventNames.get(i) + " | Product: " + name
                                + " | Category: " + category + " | Price: " + String.format("%,.0f", item.discountedPrice));
                        found = true;
                    }
                }
            }
            if (!found) System.out.println("No matching items found!");
        }

        public static void updateStatus() {
            System.out.print("Event ID: ");
            String id = sc.nextLine().trim();
            int idx = -1;

            for (int i = 0; i < eventIds.size(); i++) {
                if (eventIds.get(i).equalsIgnoreCase(id)) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) {
                System.out.println("Event not found!");
                return;
            }

            Status current = eventStatus.get(idx);
            System.out.println("Current: " + current);
            System.out.println("1. UPCOMING\n2. ACTIVE\n3. ENDED");

            int choice = Integer.parseInt(sc.nextLine().trim());
            Status next = (choice == 1) ? Status.UPCOMING : ((choice == 2) ? Status.ACTIVE : Status.ENDED);

            if ((current == Status.UPCOMING && next == Status.ENDED)
                    || (current == Status.ACTIVE && next == Status.UPCOMING)
                    || (current == Status.ENDED && next != Status.ENDED)) {
                System.out.println("Invalid status transition!");
                return;
            }
            eventStatus.set(idx, next);
            System.out.println("Event status updated!");
        }
    }

    // =========================================================================
    // MEMBER 3: THU PHUONG - ORDER MANAGEMENT
    // =========================================================================
    public static class OrderManagement {
        static ArrayList<String> orderIds = new ArrayList<>();
        static ArrayList<String> orderCustomerIds = new ArrayList<>();
        static ArrayList<String> orderEventIds = new ArrayList<>();
        static ArrayList<String> orderProductIds = new ArrayList<>();
        static ArrayList<Integer> orderQtys = new ArrayList<>();
        static ArrayList<Double> orderPrices = new ArrayList<>();
        static ArrayList<Double> orderTotals = new ArrayList<>();
        static ArrayList<LocalDateTime> orderTimes = new ArrayList<>();

        static Scanner sc = new Scanner(System.in);

        public static void createOrder() {
            System.out.println("----------- PLACE ORDER -----------");
            java.text.DecimalFormat df = new java.text.DecimalFormat("#,###");

            System.out.print("Order ID: ");
            String orderId = sc.nextLine().trim();
            if (orderIds.contains(orderId)) {
                System.out.println("Duplicate Order ID!");
                return;
            }

            System.out.print("Customer ID: ");
            String customerId = sc.nextLine().trim();
            int customerIndex = CustomerManagement.customerIds.indexOf(customerId);
            if (customerIndex == -1) {
                System.out.println("Customer not found!");
                return;
            }

            String customerName = CustomerManagement.customerNames.get(customerIndex);
            String tier = CustomerManagement.customerTiers.get(customerIndex);
            int limit = tier.equalsIgnoreCase("VIP") ? 5 : Integer.MAX_VALUE;

            System.out.println("Customer ID: " + customerId + " (" + customerName + " | " + tier + " | limit: " + limit + " units/item)");

            System.out.print("Event ID: ");
            String eventId = sc.nextLine().trim();
            int eventIndex = FlashSaleManagement.eventIds.indexOf(eventId);
            if (eventIndex == -1) {
                System.out.println("Event not found!");
                return;
            }

            System.out.print("\nItem ID: ");
            String productId = sc.nextLine().trim();
            FlashSaleManagement.FlashSaleItem item = null;

            for (FlashSaleManagement.FlashSaleItem it : FlashSaleManagement.eventItems.get(eventIndex)) {
                if (it.productId.equalsIgnoreCase(productId)) {
                    item = it;
                    break;
                }
            }
            if (item == null) {
                System.out.println("Item not found!");
                return;
            }

            String productName = Main.findProductName(productId);
            int remaining = item.limitedQty - item.soldQty;
            System.out.println("Item: " + productId + " (" + productName + ") | Discounted: " + df.format(item.discountedPrice) + " | Remaining: " + remaining);

            System.out.print("Quantity: ");
            int qty = Integer.parseInt(sc.nextLine().trim());
            if (qty <= 0 || qty > remaining || qty > limit) {
                System.out.println("Invalid quantity!");
                return;
            }

            double total = item.discountedPrice * qty;
            System.out.println("\nOrder Summary:\n  " + productName + " x" + qty + " = " + df.format(total) + " VND\n  Total: " + df.format(total) + " VND");

            System.out.println("\n[1] Confirm  [2] Cancel\nChoose an option: ");
            if (!sc.nextLine().equals("1")) {
                System.out.println("Cancelled.");
                return;
            }

            orderIds.add(orderId);
            orderCustomerIds.add(customerId);
            orderEventIds.add(eventId);
            orderProductIds.add(productId);
            orderQtys.add(qty);
            orderPrices.add(item.discountedPrice);
            orderTotals.add(total);
            orderTimes.add(LocalDateTime.now());

            item.soldQty += qty;
            CustomerManagement.addPurchase(customerId, orderId + " | " + productName + " x" + qty + " | " + df.format(total) + " VND");
            System.out.println("\nOutput: Order placed successfully. soldQty " + productId + " in " + eventId + ": " + item.soldQty + "/" + item.limitedQty);
        }

        public static void viewOrders() {
            if (orderIds.isEmpty()) {
                System.out.println("Empty!");
                return;
            }
            for (int i = 0; i < orderIds.size(); i++) {
                int cIndex = CustomerManagement.customerIds.indexOf(orderCustomerIds.get(i));
                String customerName = (cIndex != -1) ? CustomerManagement.customerNames.get(cIndex) : "Unknown";
                int eIndex = FlashSaleManagement.eventIds.indexOf(orderEventIds.get(i));
                String eventName = (eIndex != -1) ? FlashSaleManagement.eventNames.get(eIndex) : "Unknown";

                System.out.println("\n======================");
                System.out.println("Order: " + orderIds.get(i));
                System.out.println("Customer: " + customerName + " (" + orderCustomerIds.get(i) + ")");
                System.out.println("Event: " + eventName + " (" + orderEventIds.get(i) + ")");
                System.out.println("Product: " + Main.findProductName(orderProductIds.get(i)) + " (" + orderProductIds.get(i) + ")");
                System.out.println("Qty: " + orderQtys.get(i) + "\nPrice: " + String.format("%,.0f", orderPrices.get(i)) + "\nTotal: " + String.format("%,.0f", orderTotals.get(i)));
            }
        }

        public static void cancelOrder() {
            System.out.print("Order ID: ");
            String id = sc.nextLine().trim();
            int index = orderIds.indexOf(id);

            if (index == -1) {
                System.out.println("Order not found!");
                return;
            }

            String customerId = orderCustomerIds.get(index);
            String eventId = orderEventIds.get(index);
            String productId = orderProductIds.get(index);
            int qty = orderQtys.get(index);

            int eIndex = FlashSaleManagement.eventIds.indexOf(eventId);
            if (eIndex == -1 || FlashSaleManagement.eventStatus.get(eIndex) != FlashSaleManagement.Status.ACTIVE) {
                System.out.println("Cannot cancel (event not ACTIVE or found)");
                return;
            }

            for (FlashSaleManagement.FlashSaleItem item : FlashSaleManagement.eventItems.get(eIndex)) {
                if (item.productId.equalsIgnoreCase(productId)) {
                    item.soldQty = Math.max(0, item.soldQty - qty);
                    break;
                }
            }

            int customerIndex = CustomerManagement.customerIds.indexOf(customerId);
            if (customerIndex != -1) {
                ArrayList<String> history = CustomerManagement.purchaseHistories.get(customerIndex);
                for (int i = 0; i < history.size(); i++) {
                    if (history.get(i).startsWith(id + " |")) {
                        history.remove(i);
                        break;
                    }
                }
            }

            orderIds.remove(index);
            orderCustomerIds.remove(index);
            orderEventIds.remove(index);
            orderProductIds.remove(index);
            orderQtys.remove(index);
            orderPrices.remove(index);
            orderTotals.remove(index);
            orderTimes.remove(index);

            System.out.println("Order cancelled successfully!");
        }
    }

    // =========================================================================
    // MEMBER 4: QUOC HUY - CUSTOMER MANAGEMENT
    // =========================================================================
    public static class CustomerManagement {
        static ArrayList<String> customerIds = new ArrayList<>();
        static ArrayList<String> customerNames = new ArrayList<>();
        static ArrayList<String> customerPhones = new ArrayList<>();
        static ArrayList<String> customerEmails = new ArrayList<>();
        static ArrayList<String> customerTiers = new ArrayList<>();
        static ArrayList<ArrayList<String>> purchaseHistories = new ArrayList<>();

        static Scanner sc = new Scanner(System.in);

        public static void addCustomer() {
            System.out.print("Customer ID: ");
            String id = sc.nextLine().trim();

            if (id.isEmpty()) {
                System.out.println("Customer ID cannot be empty!");
                return;
            }
            for (String existingId : customerIds) {
                if (existingId.equalsIgnoreCase(id)) {
                    System.out.println("Duplicate customer ID!");
                    return;
                }
            }

            System.out.print("Full Name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty!");
                return;
            }

            System.out.print("Phone: ");
            String phone = sc.nextLine().trim();
            if (!phone.matches("\\d{9,11}")) {
                System.out.println("Invalid phone number!");
                return;
            }

            System.out.print("Email: ");
            String email = sc.nextLine().trim();
            if (!email.contains("@") || !email.contains(".")) {
                System.out.println("Invalid email!");
                return;
            }

            String tier;
            while (true) {
                System.out.println("Customer Tier:\n1. Regular\n2. VIP\nChoose Tier: ");
                String choice = sc.nextLine().trim();
                if (choice.equals("1")) { tier = "Regular"; break; }
                else if (choice.equals("2")) { tier = "VIP"; break; }
                else System.out.println("Invalid choice!");
            }

            customerIds.add(id);
            customerNames.add(name);
            customerPhones.add(phone);
            customerEmails.add(email);
            customerTiers.add(tier);
            purchaseHistories.add(new ArrayList<String>());

            System.out.println("Customer added successfully. (" + tier + ")");
        }

        public static void updateCustomer() {
            System.out.print("Customer ID: ");
            String id = sc.nextLine().trim();
            int index = -1;

            for (int i = 0; i < customerIds.size(); i++) {
                if (customerIds.get(i).equalsIgnoreCase(id)) { index = i; break; }
            }
            if (index == -1) { System.out.println("Customer not found!"); return; }

            System.out.print("New Name (Enter to skip): ");
            String name = sc.nextLine().trim();
            if (!name.isEmpty()) customerNames.set(index, name);

            System.out.print("New Phone (Enter to skip): ");
            String phone = sc.nextLine().trim();
            if (!phone.isEmpty()) {
                if (!phone.matches("\\d{9,11}")) { System.out.println("Invalid phone number!"); return; }
                customerPhones.set(index, phone);
            }

            System.out.print("New Email (Enter to skip): ");
            String email = sc.nextLine().trim();
            if (!email.isEmpty()) {
                if (!email.contains("@") || !email.contains(".")) { System.out.println("Invalid email!"); return; }
                customerEmails.set(index, email);
            }
            System.out.println("Note: Customer tier cannot be changed.\nCustomer updated successfully!");
        }

        public static void viewCustomers() {
            if (customerIds.isEmpty()) { System.out.println("No customers."); return; }
            System.out.printf("%-10s %-20s %-15s %-30s %-10s\n", "ID", "Name", "Phone", "Email", "Tier");
            System.out.println("---------------------------------------------------------------------------------------------");
            for (int i = 0; i < customerIds.size(); i++) {
                System.out.printf("%-10s %-20s %-15s %-30s %-10s\n",
                        customerIds.get(i), customerNames.get(i), customerPhones.get(i), customerEmails.get(i), customerTiers.get(i));
            }
        }

        public static void searchCustomer() {
            System.out.print("Search name keyword (Enter to skip): ");
            String key = sc.nextLine().trim().toLowerCase();
            System.out.print("Tier filter (Regular/VIP/Enter): ");
            String tier = sc.nextLine().trim().toLowerCase();

            if (!tier.isEmpty() && !tier.equals("regular") && !tier.equals("vip")) {
                System.out.println("Invalid tier filter!");
                return;
            }

            boolean found = false;
            for (int i = 0; i < customerIds.size(); i++) {
                boolean matchName = key.isEmpty() || customerNames.get(i).toLowerCase().contains(key);
                boolean matchTier = tier.isEmpty() || customerTiers.get(i).toLowerCase().equals(tier);

                if (matchName && matchTier) {
                    System.out.println(customerIds.get(i) + " | " + customerNames.get(i) + " | " + customerPhones.get(i) + " | " + customerTiers.get(i));
                    found = true;
                }
            }
            if (!found) System.out.println("No matching customers found!");
        }

        public static void viewPurchaseHistory() {
            System.out.print("Customer ID: ");
            String id = sc.nextLine().trim();
            int index = -1;

            for (int i = 0; i < customerIds.size(); i++) {
                if (customerIds.get(i).equalsIgnoreCase(id)) { index = i; break; }
            }
            if (index == -1) { System.out.println("Customer not found!"); return; }

            ArrayList<String> history = purchaseHistories.get(index);
            if (history.isEmpty()) { System.out.println("No purchases."); return; }

            System.out.println("\nPurchase history for " + customerNames.get(index) + ":");
            for (int i = 0; i < history.size(); i++) {
                System.out.println((i + 1) + ". " + history.get(i));
            }
        }

        public static void deleteCustomer() {
            System.out.print("Customer ID: ");
            String id = sc.nextLine().trim();
            int index = -1;

            for (int i = 0; i < customerIds.size(); i++) {
                if (customerIds.get(i).equalsIgnoreCase(id)) { index = i; break; }
            }
            if (index == -1) { System.out.println("Customer not found!"); return; }

            customerIds.remove(index);
            customerNames.remove(index);
            customerPhones.remove(index);
            customerEmails.remove(index);
            customerTiers.remove(index);
            purchaseHistories.remove(index);
            System.out.println("Customer deleted successfully!");
        }

        public static void addPurchase(String customerId, String orderInfo) {
            int index = customerIds.indexOf(customerId);
            if (index != -1) {
                purchaseHistories.get(index).add(orderInfo);
            }
        }
    }
}